Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Creare e consumare servizi REST in Spring Boot
Prof. Luca Mainetti
Università del Salento

Sevizi REST in Spring Boot
! Abbiamo già avuto modo di descrivere nel dettaglio REST e
JSON, che spesso sono utilizzati insieme per realizzare
punti di accesso a servizi web
! Questi punto di accesso sono chiamati “endpoint”
! Mettono a disposizione API invocabili da altre applicazioni
(anche un browser web o un’app mobile) tramite URI
! Vi sono alcune convenzioni stilistiche per la definizione
delle API REST alle quale è bene attenersi
! Procediamo ora al refactoring dell’applicazione “rubrica
telefonica” per adattarla pienamente allo stile REST
! Eseguiamo poi prove di consumo delle API con Postman
Servizi REST in Spring Boot 2 Luca Mainetti

Alcune importanti convenzioni per API REST (1)
! Accettare richieste e rispondere in JSON
– Molti framework server side impostano per default JSON nello
header della risposta
– Alcuni client ricercano espressamente il Content-Type nello header
– Un’eccezione a questa regola è ammessa quando si trasmettono file
! Utilizzare nomi invece che verbi nel path dell’endpoint
– I verbi mappano le operazioni CRUD (GET, POST, PUT, DELETE)
– I nomi mappano le entità che si vogliono manipolare
– GET /contacts per ricevere tutti i contatti
– POST /contact per aggiungere un contatto
– DELETE /contacts/id per cancellare il contatto con ID = id
Servizi REST in Spring Boot 3 Luca Mainetti

Alcune importanti convenzioni per API REST (2)
! Usare nomi al plurale per le collezioni di dati
! Usare innestamento logico per i path di oggetti gerarchici
– GET /contacts/contactId/comments per ottenere tutti i
commenti al contatto di ID = contactId
– GET /contacts/contactId/comments/commentId/author
per ottenere l’autore di un particolare commento
! Utilizzare coerentemente i codici standard di errore
– 400 Bad Request (la richiesta non ha un formato valido)
– 401 Unauthorized (il client non è autenticato)
– 403 Forbidden (il client è autenticato ma non è autorizzato all’accesso)
– 404 Not Found (la risorsa non è trovata)
– 500 Internal server error (errore generico lato server)
– 502 Bad Gateway (risposta non valida da un server nel percorso)
– 503 Service Unavailable (il server non risponde ad esempio perché è sovraccarico)
Servizi REST in Spring Boot 4 Luca Mainetti

Alcune importanti convenzioni per API REST (3)
! Gestire esplicitamente filtraggio, ordinamento e paginazione
– GET /contacts?lastName=Smith&age=30 filtra per cognome
ed età
– GET /contacts?sort=+lastName,-phone ordina per cognome
in forma crescente e per numero di telefono in forma decrescente
! Gestire la sicurezza delle comunicazioni (SSL/TLS)
! Utilizzare “caching” per migliorare le prestazioni
! Gestire esplicitamente le versioni delle API aggiungendo il
numero di versione nel path
– GET /contacts/v1 per ricevere tutti i contatti con la versione 1 del
servizio
– GET /contacts/v2 per ricevere tutti i contatti con la versione 2
Servizi REST in Spring Boot 5 Luca Mainetti

Versione REST della rubrica telefonica
! Abbiamo già il progetto configurato con i vari starter e le
dipendenze necessarie a usare JPA e MySQL
! Manteniamo invariata la struttura dell’Entità Contact
! Possiamo eliminare la classe ContactForm e i template
HTML all-contacts.html, contact-details.html e
contact-form.html poiché interagiremo solo tramite
Postman e JSON
! Completiamo l’interfaccia ContactRepository con tutti i
metodi necessari all’interazione REST, benché la cosa non
sia necessaria
! Infatti è sufficiente la semplice definizione dell’interfaccia
vuota
Servizi REST in Spring Boot 6 Luca Mainetti

Entità Contact completamente annotata
@Entity
@Table(name = "Contacts")
public class Contact {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
@Column(name = "id")
private long id;
@Column(name = "first_name", nullable = false, length = 50)
private String firstName;
@Column(name = "last_name", nullable = false, length = 100)
private String lastName;
@Column(name = "phone", nullable = false, length = 20)
private String phone;
@Column(name = "email", length = 100)
private String email;
// setter e getter
}
Servizi REST in Spring Boot 7 Luca Mainetti

Interfaccia ContactRepository modificata
package it.unisalento.ingsoftware.rubrica_telefonica.contacts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface ContactRepository extends
JpaRepository<Contact, Long> {
List<Contact> findAll();
Optional<Contact> findById(long id);
Contact save(Contact contact);
void deleteById(long id);
}
Servizi REST in Spring Boot 8 Luca Mainetti

Classe ContactsService modificata (1)
@Service
@Transactional
public class ContactsService {
@Autowired
private final ContactRepository contactRepository;
public ContactsService(ContactRepository contactRepository) {
this.contactRepository = contactRepository;
}
public Contact saveContact(Contact contact) {
return contactRepository.save(contact);
}
public List<Contact> getAllContacts() {
return contactRepository.findAll();
}
public Optional<Contact> getContactById(long id) {
return contactRepository.findById(id);
}
Servizi REST in Spring Boot 9 Luca Mainetti

Classe ContactsService modificata (2)
public Contact updateContact(long id, Contact updatedContact) {
Optional<Contact> existingContact =
contactRepository.findById(id);
if (existingContact.isPresent()) {
Contact contact = existingContact.get();
contact.setFirstName(updatedContact.getFirstName());
contact.setLastName(updatedContact.getLastName());
contact.setPhone(updatedContact.getPhone());
contact.setEmail(updatedContact.getEmail());
return contactRepository.save(contact);
} else {
throw new RuntimeException("Contatto non trovato");
}
}
Servizi REST in Spring Boot 10 Luca Mainetti

Classe ContactsService modificata (3)
public void deleteContact(long id) {
Optional<Contact> existingContact =
contactRepository.findById(id);
if (existingContact.isPresent()) {
contactRepository.deleteById(id);
} else {
throw new RuntimeException("Contatto non trovato");
}
}
}
Servizi REST in Spring Boot 11 Luca Mainetti

Classe ContactsController modificata (1)
@RestController //***** ATTENZIONE VA ANNOTATA CON @RestController *****
@RequestMapping("/phonebook/v1")
public class ContactsController {
@Autowired
private final ContactsService contactsService;
public ContactsController(ContactsService contactsService) {
this.contactsService = contactsService;
}
@PostMapping("/contact")
public ResponseEntity<Contact> saveContact(@RequestBody Contact contact) {
Contact newContact = contactsService.saveContact(contact);
return ResponseEntity.ok(newContact);
}
@GetMapping("/contacts")
public List<Contact> getAllContacts() {
return contactsService.getAllContacts();
}
Servizi REST in Spring Boot 12 Luca Mainetti

Classe ContactsController modificata (2)
@GetMapping("/contacts/{id}")
public ResponseEntity<Contact> getContactById(@PathVariable long id) {
Optional<Contact> contact = contactsService.getContactById(id);
return contact.map(ResponseEntity::ok).orElseGet(() ->
ResponseEntity.notFound().build());
}
@PutMapping("/contacts/{id}")
public ResponseEntity<Contact> updateContact(@PathVariable long id,
@RequestBody Contact contact) {
Contact updatedContact = contactsService.updateContact(id, contact);
return ResponseEntity.ok(updatedContact);
}
@DeleteMapping("/contacts/{id}")
public ResponseEntity<String> deleteContact(@PathVariable long id) {
contactsService.deleteContact(id);
return ResponseEntity.ok("Contatto eliminato con successo");
}
}
Servizi REST in Spring Boot 13 Luca Mainetti

ResponseEntity<T> e @RequestBody
! La classe ResponseEntity rappresenta una risposta
HTTP completa, cioè strutturata nelle tre sezioni codice di
stato, header e body della risposta
! L’annotazione @RequestBody mappa il body di una
richiesta HTTP su un oggetto di dominio (entità) o di
trasferimento dati (transfer object), eseguendo anche la
deserializzazione automatica del body della richiesta nel
corrispondente oggetto Java
! Analogamente, esiste l’annotazione @ResponseBody che
esegue la serializzazione automatica in JSON dell’oggetto
annotato, che poi è passato alla risposta HTTP
Servizi REST in Spring Boot 14 Luca Mainetti

Pulizia del progetto
! Eliminiamo le classi non più utilizzate
– ContactForm
! Eliminiamo i template non più utilizzati
– all-contacts.html
– contact-details.html
– contact-form.html
! Eliminiamo le dipendenze non più utilizzate
– spring-boot-starter-thymeleaf
– spring-boot-starter-validation
! Ripristiniamo la classe di test
– RubricaTelefonicaApplicationTests
Servizi REST in Spring Boot 15 Luca Mainetti

Facciamo alcuni test tramite Postman
! GET http://localhost:8080/phonebook/v1/contacts
! GET http://localhost:8080/phonebook/v1/contacts/1
– Forniamo l’id di un contatto esistente
! POST http://localhost:8080/phonebook/v1/contact
– Forniamo un nuovo contatto nel body della POST selezionando da
Postman la modalità row
! PUT http://localhost:8080/phonebook/v1/contacts/1
– Forniamo un contatto modificato ad esclusione dell’id nel body della
PUT selezionando da Postman la modalità row
! DELETE http://localhost:8080/phonebook/v1/contacts/1
– Forniamo l’id di un contatto esistente
Servizi REST in Spring Boot 16 Luca Mainetti

Struttura standard delle directory del progetto
! Config
! Controllers
! Enums
! Models
! Dto
! Repositories
! Security
! Services
! ServiceImpls
! Utils
Servizi REST in Spring Boot 17 Luca Mainetti

Refactoring della struttura del progetto
| Servizi REST in Spring Boot | 18  | Luca Mainetti |
| --------------------------- | --- | ------------- |

Creazione dell’interfaccia IContactsService
@Service
@Transactional
public interface IContactsService {
Contact saveContact(Contact contact);
List<Contact> getAllContacts();
Optional<Contact> getContactById(long id);
Contact updateContact(long id, Contact updatedContact);
void deleteContact(long id);
}
Servizi REST in Spring Boot 19 Luca Mainetti

Implementazione interfaccia IContactsService
@Service
@Transactional
public class ContactsService implements IContactsService {
@Autowired
private final ContactRepository contactRepository;
public ContactsService(ContactRepository contactRepository) {
this.contactRepository = contactRepository;
}
public Contact saveContact(Contact contact) {
return contactRepository.save(contact);
}
//Il resto dell’implementazione è invariata
Servizi REST in Spring Boot 20 Luca Mainetti

Modifica del Controller
! Coerentemente con l’introduzione dell’interfaccia per il
Service, deve essere modificato il Controller in modo che
dipenda dall’interfaccia stessa e non dalla sua
implementazione
@RestController
@RequestMapping("/phonebook/v1")
public class ContactsController {
@Autowired
private final IContactsService contactsService;
public ContactsController(IContactsService contactsService) {
this.contactsService = contactsService;
}
Servizi REST in Spring Boot 21 Luca Mainetti