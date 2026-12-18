Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Accesso ai dati con JDBC in Spring Web MVC
Prof. Luca Mainetti
Università del Salento

Accedere a un database con JDBC
! Vogliamo apprendere come interagire con uno strato di
persistenza dei dati tramite JDBC
! Estendiamo il caso d’uso in cui tramite una form inseriamo i
dati dei contatti, aggiungendoli questa volta a un database
! Cioè vogliamo che a ogni nuovo invio della form sia creato
almeno un nuovo record nel database
! Questo comportamento è pericoloso in un’applicazione web
poiché tenterebbe di creare duplicazioni (“page reload”)
! Per evitare che ciò accada, sfruttiamo la tecnica di “redirect”
a una nuova pagina che mostri i risultati della “submission”
della form: il “refresh” di questa pagina non implica nuovi
POST, quindi nuovi tentativi di inserimento di record
Accesso ai dati con JDBC in Spring MVC 2 Luca Mainetti

Forward e redirect
! Possiamo sfruttare due meccanismi che il web ci mette a
disposizione: forward e redirect
! Il “forward” è un’operazione che avviene totalmente lato
server e, quindi, è del tutto trasparente al browser
! La richiesta originaria è inoltrata a un’altra URL, ma il nuovo
indirizzo non è visibile nella barra del browser
! Si tratta di un’azione di delega da un Controller a un altro
! Il “redirect” coinvolge invece sia il server sia il client
! Ricevendo la richiesta all’indirizzo originario, il server indica
al client una seconda URL verso cui ripetere la medesima
richiesta
Accesso ai dati con JDBC in Spring MVC 3 Luca Mainetti

Pattern PRG (Post/Redirect/Get)
! Modifichiamo il codice del Controller implementando il
pattern PRG in modo che, invece di mostrare direttamente
la pagina di avvenuta submission come risultato della
POST, effettui un redirect alla stessa pagina
! Introduciamo quindi il nuovo handler contactsDetails()
al quale deleghiamo la responsabilità di mostrare i dettagli
di un contatto precedentemente creato
! Aggiorniamo lo handler handleNewContactSubmission()
inserendo la logica, per ora fittizia, di salvataggio del
contatto e nel ModelAndView() non specifichiamo un
template HTML ma il redirect a un indirizzo definito subito
dopo il prefisso (in questo caso /contacts)
Accesso ai dati con JDBC in Spring MVC 4 Luca Mainetti

Classi che simulano la presistenza
! Introduciamo la classe di Model Contact che definisce i
dati che caratterizzano un contatto in rubrica
! A questa classe aggiungiamo anche un ID per ogni contatto
in modo da predisporci all’inserimento nel database
! Introduciamo la classe ContactsService alla quale
deleghiamo la logica di business per il salvataggio e il
recupero dei contatti
! In questa prima implementazione non usiamo uno strato di
persistenza ma ci limitiamo a memorizzare i contatti in una
mappa Java
! Aggiorniamo anche il ContactsController introducendo
la dipendenza da ContactsService
Accesso ai dati con JDBC in Spring MVC 5 Luca Mainetti

Classe ContactsController aggiornata
@PostMapping("/new")
public ModelAndView handleNewContactSubmission(
@ModelAttribute @Valid ContactForm contactForm, Errors errors) {
if (errors.hasErrors()) {
return new ModelAndView("contact-form");
}
Contact contact = contactsService.saveContact(contactForm);
return new ModelAndView("redirect:/contacts?id=" + contact.getId());
}
@GetMapping
public ModelAndView contactDetails(@RequestParam("id") UUID contactId){
return contactsService.getContact(contactId)
.map(c -> new ModelAndView("contact-details")
.addObject("contact", c))
.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
}
Accesso ai dati con JDBC in Spring MVC 6 Luca Mainetti

Passaggio attributi con redirect
! Poiché nel forward tutta la logica di delega risiede lato
server, non si presentano problemi di passaggio di attributi
tra un Controller e il delegato (l’istanza del Model è
disponibile a entrambi)
! Con il redirect invece va gestito esplicitamente il passaggio
di attributi da una richiesta all’altra
! Si utilizza l’interfaccia RedirectAttributes che è una
specializzazione del Model da utilizzare con la redirect
! Questa interfaccia consente di utilizzare i “flash attribute”,
cioè attributi che sono memorizzati in sessione durante il
solo periodo di vita della richiesta, dopodiché sono rimossi
! Aggiorniamo handleNewContactSubmission()
Accesso ai dati con JDBC in Spring MVC 7 Luca Mainetti

handleNewContactSubmission() aggiornato
@PostMapping("/new")
public ModelAndView handleNewContactSubmission(
@ModelAttribute @Valid ContactForm contactForm,
Errors errors,
RedirectAttributes attributes) {
if (errors.hasErrors()) {
return new ModelAndView("contact-form");
}
Contact contact = contactsService.saveContact(contactForm);
attributes.addFlashAttribute("newContact", true);
return new ModelAndView("redirect:/contacts?id=" + contact.getId());
}
Accesso ai dati con JDBC in Spring MVC 8 Luca Mainetti

Aggiorniamo contact-details.html
! Il parametro newContact per ora segnala semplicemente la
creazione di un nuovo contatto in rubrica
! Aggiorniamo anche il template contact-details.html per dare
riscontro all’utente della creazione del nuovo contatto
! La notifica di creazione del nuovo contatto è visualizzata
nella pagina di riepilogo solamente subito dopo un submit
! Se si ricarica la pagina il contatto non è nuovamente creato
<div id="contact-details" class="content">
<span th:if="${newContact != null}" class="notification is-success">
Contatto creato correttamente!
</span>
…
</div>
Accesso ai dati con JDBC in Spring MVC 9 Luca Mainetti

Accesso ai dati con JDBC
! Apprendiamo ora come affrontare il tema della persistenza
dei dati e dell’accesso agli stessi utilizzando l’API JDBC e la
classe JdbcTemplate di Spring
! Dobbiamo aggiungere la dipendenza allo specifico starter
denominato spring-boot-starter-jdbc nel pom.xml
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-jdbc</artifactId>
</dependency>
Accesso ai dati con JDBC in Spring MVC 10 Luca Mainetti

Vantaggi dello starter JDBC
! Supporto per diversi database embedded (ad es. H2, HSQL
o Derby), con autoconfigurazione delle connessioni
! Registrazione nell’application context di un oggetto di tipo
JdbcTemplate utile per eseguire operazioni sul database
! Possibilità di gestire transazioni in forma dichiarativa,
tramite annotazioni Java, o programmatica
! Inizializzazione dello schema del database e popolamento
iniziale del database tramite i file schema.sql e data.sql, se
presenti
! Questi vantaggi sono disponibili anche per l’accesso ai dati
tramite Spring Data JPA (Java Persistence API)
Accesso ai dati con JDBC in Spring MVC 11 Luca Mainetti

Scelta DBMS e aggiunta del driver
! Scegliamo di utilizzare MySQL come DBMS per la
persistenza dei dati, ma considerazioni analoghe
varrebbero anche se utilizzassimo altri strumenti
! Aggiungiamo la dipendenza al driver dello specifico DBMS
nel pom.xml
! Aggiorniamo il progetto con click destro sulla root e
selezioniamo Maven → Sync project
<dependency>
<groupId>mysql</groupId>
<artifactId>mysql-connector-java</artifactId>
<version>8.0.33</version>
<scope>runtime</scope>
</dependency>
Accesso ai dati con JDBC in Spring MVC 12 Luca Mainetti

Creazione dello schema della rubrica
! Avviamo il DBMS MySQL e tramite MySQL Workbench
creiamo lo schema del database che consente di rendere
persistenti i contatti della rubrica telefonica. Inseriamo nel
file schema.sql in src/main/resources
CREATE DATABASE Rubrica_telefonica;
CREATE TABLE IF NOT EXISTS Rubrica_telefonica.Contacts (
id VARCHAR(36) NOT NULL,
firstName VARCHAR(50) NOT NULL,
lastName VARCHAR(100) NOT NULL,
phone VARCHAR(20) NOT NULL,
email VARCHAR(100) NULL,
PRIMARY KEY (id));
Accesso ai dati con JDBC in Spring MVC 13 Luca Mainetti

Creazione della connessione allo schema
! Per creare la connessione allo schema del database
dobbiamo aggiungere nel file application.properties
le proprietà sotto riportate
! L’inizializzazione dello schema del database all’avvio
dell’applicazione è attiva di default per i database
embedded. Se utilizziamo un database esterno è
necessario impostare il valore always per la proprietà
spring.sql.init.mode
spring.application.name=rubrica-telefonica
spring.datasource.url=jdbc:mysql://localhost:3306/Rubrica_telefonica
spring.datasource.username=root
spring.datasource.password=********
spring.sql.init.mode=always
spring.session.jdbc.initialize-schema=always
Accesso ai dati con JDBC in Spring MVC 14 Luca Mainetti

Creare il Repository con JdbcTemplate
! Per realizzare lo strato di accesso ai dati nell’architettura
Spring utilizziamo il Repository
! Un DAO è usato per astrarre la logica e la tecnologia usate
per la persistenza dei dati ed è un oggetto legato a una
singola tabella o entità del database
! Un Repository è un oggetto, simile a una collezione, che dà
la possibilità di interagire con uno o più oggetti di dominio
legati tra loro (più tabelle del database)
! Di fatto, poiché la rubrica telefonica è costituita da una sola
tabella, nel nostro caso DAO e Repository coincidono
! Ripartiamo dalla classe di Model che abbiamo denominato
Contact e implementiamone il Repository
Accesso ai dati con JDBC in Spring MVC 15 Luca Mainetti

Annotazione @Repository
! Facciamo uso dell’annotazione @Repository per
descrivere che si tratta di un oggetto di accesso ai dati
! Usiamo la classe di libreria JdbcTemplate per
semplificare l’uso delle interfacce JDBC
! Implementiamo il metodo findById() utilizzando il
metodo queryForObject() di JdbcTemplate che
consente di costruire una query che ritorna un solo record
! Il parametro di tipo RowMapper permette di mappare il
risultato della query su un oggetto da noi definito
! La classe BeanPropertyRowMapper sfrutta la reflection
per effettuare il mapping tra i campi di una classe e quelli di
una tabella corrispondente
Accesso ai dati con JDBC in Spring MVC 16 Luca Mainetti

Stralcio classe ContactsRepository
@Repository
public class ContactsRepository {
@Autowired
private static JdbcTemplate jdbcTemplate;
public ContactsRepository(JdbcTemplate jdbcTemplate) {
this.jdbcTemplate = jdbcTemplate;
}
//metodi findById() e save()
static class ContactRowMapper extends BeanPropertyRowMapper<Contact> {
public ContactRowMapper() {
super(Contact.class);
}
}
}
Accesso ai dati con JDBC in Spring MVC 17 Luca Mainetti

Metodo findById()
public Optional<Contact> findById(UUID id) {
String sql = "select * from contacts where id = ?";
try {
return Optional.ofNullable(
jdbcTemplate.queryForObject(
sql,
new ContactRowMapper(),
id.toString()) //Attenzione va esplicitamente
//convertito da UUID a String
);
} catch (IncorrectResultSizeDataAccessException ex) {
return Optional.empty();
}
}
Accesso ai dati con JDBC in Spring MVC 18 Luca Mainetti

Metodo save()
public Contact save(Contact contact) {
String sql = "insert into contacts (id, firstName, lastName,
phone, email) values (?, ?, ?, ?, ?)";
jdbcTemplate.update(sql,
contact.getId().toString(),
contact.getFirstName(),
contact.getLastName(),
contact.getPhone(),
contact.getEmail());
return contact;
}
Accesso ai dati con JDBC in Spring MVC 19 Luca Mainetti

Classe ContactService aggiornata
class ContactsService {
private static Contact contact;
private static ContactsRepository contactRepository;
@Autowired
public ContactsService(Contact contact,
ContactsRepository contactRepository) {
this.contact = contact;
this.contactRepository = contactRepository;
}
public Contact saveContact(ContactForm contactForm) {
Contact contact = new Contact();
contact.setId(UUID.randomUUID());
contact.setFirstName(contactForm.getFirstName());
contact.setLastName(contactForm.getLastName());
contact.setPhone(contactForm.getPhone());
contact.setEmail(contactForm.getEmail());
return contactRepository.save(contact);
}
public Optional<Contact> getContact(UUID contactId) {
return contactRepository.findById(contactId);
}
}
Accesso ai dati con JDBC in Spring MVC 20 Luca Mainetti

Esercizio di unit testing
! MockMvc è il framework definito da Spring per eseguire test
di integrazione e test di unità di applicazioni Web
! Gestisce l’intero ciclo di vita delle richieste senza eseguire
Tomcat ma tramite oggetti “mock” request e response
! In particolare, la classe MockMvc può essere usata sia per
inviare richieste sia per verificare risposte
! MockMvc può anche essere usata come server dalla classe
WebTestClient che è un client HTTP progettato per
consentire di scrivere test a livello di astrazione più alto
WebTestClient client = MockMvcWebTestClient.bindToController(
new TestController()).build();
Accesso ai dati con JDBC in Spring MVC 21 Luca Mainetti

Classe RubricaTelefonicaApplicationTests
@SpringBootTest
@AutoConfigureMockMvc
class RubricaTelefonicaApplicationTests {
|     | @Autowired                                |                                            |     |     |
| --- | ----------------------------------------- | ------------------------------------------ | --- | --- |
|     | private MockMvc mockMvc;                  |                                            |     |     |
|     | @Test                                     |                                            |     |     |
|     | void httpRequestIsOk() throws Exception { |                                            |     |     |
|     |                                           | this.mockMvc.perform(get("/contacts/new")) |     |     |
|     |                                           | .andExpect(status().isOk());               |     |     |
|     | }                                         |                                            |     |     |
}
| Accesso ai dati | con JDBC in Spring MVC |     | 22  | Luca Mainetti |
| --------------- | ---------------------- | --- | --- | ------------- |