Ingegneria del Software e Qualità del Software
a.a. 2026-2027

Accesso ai dati con JPA in Spring Web MVC

Prof. Luca Mainetti

Università del Salento

Accedere a un database con JPA

! JPA (Java Persistence API) è una libreria che consente di creare

Repository di accesso ai dati per applicazioni Spring

! È un’alternativa a JDBC per costruire strati di accesso ai dati più

strutturati, astratti e semplici

! JPA è parte del progetto più ampio Spring Data che predispone

molte risorse per l’accesso a dati gestiti con tecnologie
relazionali, non relazionali, schemi “map-reduce” e servizi di
storage su cloud

! JPA sfrutta alcuni concetti e pattern tipici del Domain-Driven

Design (DDD) quali: Entity, Value Object, Aggregate, Repository,
Service

! Nel DDD lo sviluppo è governato da un artefatto principale che è
il modello di dominio (il modello dei dati) in costante evoluzione

Accesso ai dati con JPA in Spring MVC

2

Luca Mainetti

Alcune definizioni

! Entity: rappresenta un’entità di dominio che si vuole rendere

persistente (esempio: Ordine)

! Value Object: rappresenta uno o più attributi che non hanno

esistenza propria ma aggiungono informazioni a entità (esempio:
Linea d’ordine)

! Aggregate: rappresenta un gruppo di oggetti di dominio (entità e

oggetti valore) correlati e che vanno considerati come unità
d’accesso (esempio: un Ordine con le sue Linee d’ordine)

! Repository: collezione di tutti gli oggetti di un certo tipo con le

relative operazioni CRUD (esempio: OrderRepository)

! Service: rappresenta un’attività, un’operazione, un task di un

processo che modifica i dati di un repository eseguendo un caso
d’uso che può coinvolgere più operazioni di accesso ai dati in lettura
e/o in scrittura

Accesso ai dati con JPA in Spring MVC

3

Luca Mainetti

Aggiungere la dipendenza per usare JPA

! Per usare Spring Data JPA dobbiamo aggiungere la dipendenza

spring-boot-starter-data-jpa nel pom.xml

! Se non specifichiamo diversamente, sarà automaticamente usato

Hibernate come provider JPA

! Ricordiamoci di inserire separatamente una dipendenza per il

driver per il database (se già non presente)

! Aggiorniamo il progetto con click destro sulla root e selezioniamo

Maven → Sync project

<dependency>

    <groupId>org.springframework.boot</groupId>

    <artifactId>spring-boot-starter-data-jpa</artifactId>

</dependency>

Accesso ai dati con JPA in Spring MVC

4

Luca Mainetti

Modificare application.properties

! Dobbiamo aggiungere alcune definizioni al file di

configurazione application.properties come nel
seguito riportato

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

spring.jpa.properties.hibernate.temp.use_jdbc_metadata_defaults

=false

spring.jpa.generate-ddl=true

spring.jpa.hibernate.ddl-auto=none

spring.sql.init.mode=never

Accesso ai dati con JPA in Spring MVC

5

Luca Mainetti

Annotiamo la classe Contact come entità

! Tramite l’annotazione @Entity definiamo la classe

Contact come entità

! Tramite l’annotazione @Id delfiniamo la chiave primaria e
con l’annotazione @GeneratedValue la strategia di
generazione dei valori

@Entity

public class Contact {

    @Id

    @GeneratedValue(strategy = GenerationType.AUTO)

    private long id;

    private String firstName;

    private String lastName;

    private String phone;

    private String email;

Accesso ai dati con JPA in Spring MVC

6

Luca Mainetti

Avviamo l’applicazione e verifichiamo il database

! Da MySQL Workbench eliminiamo la tabella Contacts

! Da IntelliJ avviamo l’applicazione

! Torniamo su MySQL Workbench e facciamo un Refresh All

nello spazio degli schemi per verificare se la tabella
Contacts è stata (ri)creata

! Analizziamo nel dettaglio la tabella creata automaticamente

da Hibernate
– Ha lo stesso nome dell’entità

– I campi sono mappati sugli attributi dell’entità

– Per gestire la generazione automatica degli identificatori, Hibernate

fino alla versione 5 aggiunge la tabella “_seq”

Accesso ai dati con JPA in Spring MVC

7

Luca Mainetti

Creiamo il Repository

! Il repository per un’entità è definito come interfaccia Java

che estende CrudRepository<Entity, Id>

! Questa interfaccia definisce metodi come save(), delete(),

findAll() e findById(), cui è possibile aggiungere altri metodi
usando uno schema convenzionale per i nomi

! L’implementazione di questa interfaccia è fornita da Spring

Data come repository dinamico

! Lo sviluppatore deve semplicemente concentrarsi sull’uso
corretto dell’annotazione @Repository e sulla definizione
dell’interfaccia

! Possiamo rimuovere l’implementazione da noi realizzata

ContactsRepository.java

Accesso ai dati con JPA in Spring MVC

8

Luca Mainetti

Interfaccia ContactRepository

package it.unisalento.ingsoftware.rubrica_telefonica.contacts;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface ContactRepository extends

  JpaRepository<Contact, Long> {

    Optional<Contact> findById(long id);

    Contact save(Contact contact);

}

Accesso ai dati con JPA in Spring MVC

9

Luca Mainetti

Implementiamo il Servizio

! Partiamo dalla classe ContactsService e facciamo

un’azione di refactoring per utilizzare JPA

! Manteniamo l’annotazione @Service che già conosciamo

! Aggiungiamo l’annotazione @Transactional per indicare

che la gestione dei contatti è transazionale

! Usiamo la dependency injection sulla dichiarazione del

Repository che il Servizio deve utilizzare per l’accesso ai
dati

! Utilizziamo il nuovo Repository che abbiamo definito con

l’interfaccia ContactRepository

! Modifichiamo saveContact() e getContact()

Accesso ai dati con JPA in Spring MVC

10

Luca Mainetti

Classe ContactsService modificata

@Autowired

private ContactRepository contactRepository;

public ContactsService(ContactRepository contactRepository) {

    this.contactRepository = contactRepository;

}

public Contact saveContact(ContactForm contactForm) {

    Contact contact = new Contact();

    contact.setFirstName(contactForm.getFirstName());

    contact.setLastName(contactForm.getLastName());

    contact.setPhone(contactForm.getPhone());

    contact.setEmail(contactForm.getEmail());

    return contactRepository.save(contact);

}

public Optional<Contact> getContact(long id) {

    return contactRepository.findById(id);

}

Accesso ai dati con JPA in Spring MVC

11

Luca Mainetti

Implementiamo il Controller

! Partiamo dalla classe ContactsController e facciamo

un’azione di refactoring per utilizzare JPA

! Manteniamo l’annotazioni @Controller così come

@RequestMapping che già conosciamo

! Usiamo la dependency injection sulla dichiarazione del

Servizio che il Controller deve utilizzare in modo da usare il
servizio ContactsService che abbiamo modificato

! All’interno del metodo handler contactDetails()
modifichiamo il tipo dell’id (non più UUID ma long)

! Sostituire tutte le occorrenze di UUID con long

! Modificare le query SQL per renderle coerenti allo schema

Accesso ai dati con JPA in Spring MVC

12

Luca Mainetti

Classe ContactsController modificata (1)

@Autowired

private ContactsService contactsService;

public ContactsController(ContactsService contactsService) {

    this.contactsService = contactsService;

}

@GetMapping("/new")

public ModelAndView newContactForm() {

    return new ModelAndView("contact-form")

            .addObject("contact", new ContactForm());

}

Accesso ai dati con JPA in Spring MVC

13

Luca Mainetti

Classe ContactsController modificata (2)

@PostMapping("/new")

public ModelAndView handleNewContactSubmission(

        @ModelAttribute("contact") @Valid ContactForm contactForm,

        Errors errors,

        RedirectAttributes attributes) {

    if (errors.hasErrors()) {

        return new ModelAndView("contact-form")

.addObject("contact", contactForm);

    }

    Contact contact = contactsService.saveContact(contactForm);

    attributes.addFlashAttribute("newContact", true);

    return new ModelAndView("redirect:/contacts?id=" +

      contact.getId());

}

Accesso ai dati con JPA in Spring MVC

14

Luca Mainetti

Classe ContactsController modificata (3)

@GetMapping

public ModelAndView contactDetails(@RequestParam("id") long id) {

    return contactsService.getContact(id)

        .map(c -> new ModelAndView("contact-details")

        .addObject("contact", c))

        .orElseThrow(() -> new ResponseStatusException(

            HttpStatus.NOT_FOUND)

        );

}

Accesso ai dati con JPA in Spring MVC

15

Luca Mainetti

Versione estesa handler contactDetails()

@GetMapping

public ModelAndView contactDetails(@RequestParam("id") long id) {

    Optional<Contact> optionalContact =

        contactsService.getContact(id);

    if (optionalContact.isPresent()) {

        Contact c = optionalContact.get();

        ModelAndView modelAndView =

            new ModelAndView("contact-details");

        modelAndView.addObject("contact", c);

        return modelAndView;

    } else {

        throw new ResponseStatusException(HttpStatus.NOT_FOUND);

    }

}

Accesso ai dati con JPA in Spring MVC

16

Luca Mainetti

Visualizzare tutti i contatti in rubrica

! Per esercizio realizziamo una pagina che mostri tutti i

contatti presenti in rubrica

! Modifichiamo l’interfaccia ContactRepository inserendo

il metodo findAll()

! Modifichiamo la classe ContactsService introducendo il

metodo getAllContacts()

! Modifichiamo la classe ContactsController inserendo
l’annotazione @GetMapping("/all") che definisce la
URL alla quale trovare l’elenco di tutti i contatti

! Implementiamo il template HTML all-contacts.html

Accesso ai dati con JPA in Spring MVC

17

Luca Mainetti

Interfaccia ContactRepository modificata

package it.unisalento.ingsoftware.rubrica_telefonica.contacts;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface ContactRepository extends

  JpaRepository<Contact, Long> {

    Optional<Contact> findById(long id);

    Contact save(Contact contact);

    List<Contact> findAll();

}

Accesso ai dati con JPA in Spring MVC

18

Luca Mainetti

Classe ContactsService modificata

@Autowired

private ContactRepository contactRepository;

public ContactsService(ContactRepository contactRepository) {

    this.contactRepository = contactRepository;

}

public Contact saveContact(ContactForm contactForm) {

    //Omettiamo l’implementazione che resta invariata

}

public Optional<Contact> getContact(long id) {

    return contactRepository.findById(id);

}

public List<Contact> getAllContacts() {

        List<Contact> contacts = contactRepository.findAll();

        return contacts;

}

Accesso ai dati con JPA in Spring MVC

19

Luca Mainetti

Classe ContactsController modificata

@Autowired

private ContactsService contactsService;

public ContactsController(ContactsService contactsService) {

    this.contactsService = contactsService;

}

@GetMapping("/all")

public String getContacts(Model model) {

    List<Contact> contacts =

            contactsService.getAllContacts();

    model.addAttribute("all", contacts);

    return "all-contacts";

}

Accesso ai dati con JPA in Spring MVC

20

Luca Mainetti

Template all-contacts.html (1)

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml"

      xmlns:th="http://www.thymeleaf.org">

<head>

    <meta charset="utf-8"/>

    <title>Tutti i contatti presenti in rubrica</title>

    <link rel="stylesheet»

        href="https://cdn.jsdelivr.net/npm/bulma@0.9.1/css/bulma.min.css">

    <link rel="stylesheet" href="/main.css">

    <style>

        table, th, td {

          border: 1px solid blue; border-collapse: collapse;

        }

        th, td {

          padding: 15px;

        }

    </style>

</head>

Accesso ai dati con JPA in Spring MVC

21

Luca Mainetti

Template all-contacts.html (2)

<body>

<table>

    <thead>

    <tr>

        <th>Id</th>

        <th>Nome</th>

        <th>Cognome</th>

        <th>Telefono</th>

        <th>Email</th>

    </tr>

    </thead>

Accesso ai dati con JPA in Spring MVC

22

Luca Mainetti

Template all-contacts.html (3)

<tbody>

        <tr th:each="contact : ${all}">

            <td th:text="${contact.id}">Id</td>

            <td th:text="${contact.firstName}">Nome</td>

            <td th:text="${contact.lastName}">Cognome</td>

            <td th:text="${contact.phone}">Telefono</td>

            <td th:text="${contact.email}">Email</td>

        </tr>

    </tbody>

</table>

</body>

</html>

Accesso ai dati con JPA in Spring MVC

23

Luca Mainetti

