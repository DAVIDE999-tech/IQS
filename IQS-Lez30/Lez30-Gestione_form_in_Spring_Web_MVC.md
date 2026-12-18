Ingegneria del Software e Qualità del Software
a.a. 2026-2027

Gestione delle form in Spring Web MVC

Prof. Luca Mainetti

Università del Salento

Inviare dati tramite form e validare form

! Costruiamo un’applicazione che raccolga dati dall’utente e li

invii al sistema

! Sviluppiamo alcuni casi d’uso nel contesto di una rubrica

telefonica

! Apprendiamo, per prima cosa, come costruire form HTML,
raccogliere e inviare dati in esse contenuti, validare dati

! Innanzitutto creiamo un nuovo progetto tramite Spring

Initializr (https://start.spring.io)
– Group ID: it.unisalento.ingsoftware

– Artifact ID: rubrica-telefonica

– Aggiungere Spring Boot DevTools, Spring Web, Thymeleaf

Gestione form Spring MVC

2

Luca Mainetti

Invio dati tramite form (submission)

! Immaginiamo di voler realizzare una form che ci consenta di

aggiungere nuovi contatti alla rubrica telefonica

! Per inviare dati tramite form possiamo implementare un

controller che mappiamo su /contacts

! Definiamo allora la classe ContactsController che si

occupa di gestire le richieste relative ai contatti

! Implementiamo il metodo newContactForm() che mostra
la pagina contenente la form HTML per l’inserimento dei
contatti

! Gestiamo i dati della form tramite una classe Model che

denominiamo ContactForm

Gestione form Spring MVC

3

Luca Mainetti

Classe ContactsController

@Controller

@RequestMapping("/contacts")

public class ContactsController {

  @GetMapping("/new")

  public ModelAndView newContactForm() {

    return new ModelAndView("contact-form")

      .addObject(new ContactForm());

  }

  @PostMapping("/new")

  public ModelAndView handleNewContactSubmission(@ModelAttribute

    ContactForm contactForm) {

    return new ModelAndView("contact-details")

      .addObject("contact", contactForm);

  }

}

Gestione form Spring MVC

4

Luca Mainetti

Classe ContactForm

public class ContactForm {

  private String firstName;

  private String lastName;

  private String phone;

  public String getFirstName() {

      return firstName;

  }

  public void setFirstName(String firstName) {

      this.firstName = firstName;

  }

  … //altri getter e setter

}

Gestione form Spring MVC

5

Luca Mainetti

Invio dati tramite form (2)

! Implementiamo il metodo handleNewContactForm per

intercettare la POST con il contenuto della form, recuperando i
dati inviati e visualizzandoli in una pagina di riepilogo

! Questo metodo sfrutta l’annotazione @ModelAttribute che

abbiamo già incontrato, ma questa volta è applicata al parametro
contactForm

! Permette di associare il parametro di un metodo o il valore di
ritorno di un metodo a un attributo del model. Questo attributo
deve essere già presente nel model

! Durante la sottomissione della form, l’oggetto contactForm è

popolato con i valori dei campi di input presenti nella form stessa.
Tramite @ModelAttribute andiamo quindi a recuperare
proprio questi valori

Gestione form Spring MVC

6

Luca Mainetti

Template HTML per visualizzare la form

! Definiamo il template contact-form.html per visualizzare la

form HTML usando alcuni attributi Thymeleaf
– th:action permette di definire l’URL a cui verranno inviati i dati
della form. In Thymeleaf le URL possono essere dichiarate tramite
l’operatore @{...}, che consente di risolvere dinamicamente i path

– th:object indica quale oggetto presente nel model è associato
alla form. Si sfrutta il data binding per valorizzare i campi di input
con i valori dei corrispondenti campi del model per recuperare i
nuovi valori immessi. L’oggetto è aggiunto (vuoto) al model nel
metodo newContactForm() del Controller e recuperato tramite
l’annotazione @ModelAttribute nel metodo
handleNewContactSubmission()

– Il mapping dei campi dell’oggetto contactForm con gli input

presenti nella form avviene tramite l’attributo th:field. Il nome del
campo deve essere specificato utilizzando l’operatore *{...}

Gestione form Spring MVC

7

Luca Mainetti

Template contact-form.html (1)

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml"

      xmlns:th="http://www.thymeleaf.org">

<head>

    <meta charset="utf-8"/>

    <title>Nuovo contatto</title>

    <link rel="stylesheet"

      href="https://cdn.jsdelivr.net/npm/bulma@0.9.1/css/bulma.min.css">

    <link rel="stylesheet" href="/main.css">

</head>

<body>

<form id="new-contact-form" method="post" class="content"

      th:action="@{/contacts/new}" th:object="${contactForm}">

    <h2>Nuovo contatto</h2>

    <div>

        <label>Nome</label>

        <input th:field="*{firstName}" type="text"/>

    </div>

Gestione form Spring MVC

8

Luca Mainetti

Template contact-form.html (2)

<div>

        <label>Cognome</label>

        <input th:field="*{lastName}" type="text"/>

    </div>

    <div>

        <label>Telefono</label>

        <input th:field="*{phone}" type="text"/>

    </div>

    <div>

        <input type="submit" value="Invia"/>

    </div>

</form>

</body>

</html>

Gestione form Spring MVC

9

Luca Mainetti

Eseguiamo l’applicazione per mostrare la form

! La business logic non è completa, tuttavia proviamo ad

eseguire l’applicazione per visualizzare la form

! Immettiamo nel browser o in Postman la url che segue

http://localhost:8080/contacts/new

! Viene visualizzata la form vuota con i tre campi definiti nel

model

! È visualizzato anche il pulsante di sottomissione della form

! Poiché non abbiamo ancora implementato il template HTML
associato allo handler di POST, se premiamo Invio ci viene
visualizzata una TemplateInputException con
messaggio Error resolving template [contact-
details]

Gestione form Spring MVC

10

Luca Mainetti

Template contact-details.html

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml"
      xmlns:th="http://www.thymeleaf.org">

<head>
  <meta charset="utf-8"/>

  <title th:text="${'Contatto - ' + contact.firstName + ' ' +
    contact.lastName}"></title>

  <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bulma@0.9.1/css/bulma.min.css">
  <link rel="stylesheet" href="/main.css">
</head>

<body>
<div id="contact-details" class="content">
  <h2 th:text="${contact.firstName + ' ' + contact.lastName}"></h2>

  <div>
    <strong>Telefono: </strong> <span th:text="${contact.phone}"></span>

  </div>
</div>

</body>
</html>

Gestione form Spring MVC

11

Luca Mainetti

Validazione delle form

! Quando i dati sono inseriti nella form, è importante che

vengano validati prima del loro utilizzo

! In un’applicazione web ci sono due momenti di validazione
– Lato front-end, i dati sono validati all’interno del browser o nell’app

mobile, prima che siano inviati al back-end

– Lato back-end, i dati sono validati prima che siano utilizzati,

tipicamente, ad esempio, immessi in un database

! Valori con formato non ammesso o che non rientrano nei

range accettati potrebbero infatti compromettere il corretto
funzionamento dell’applicazione o creare problemi di
sicurezza

Gestione form Spring MVC

12

Luca Mainetti

Annotazione @Valid

! Spring permette di utilizzare l’annotazione @Valid per
identificare quali oggetti di input devono essere validati

! È importante notare che la validazione per i parametri

annotati con @Valid sarà abilitata solo se nel classpath del
progetto è presente un validation provider

! A partire dalla versione 2.3 di Spring Boot, il supporto per la
validazione è stata spostata in un apposito starter package
denominato spring-boot-starter-validation

! Se invece si utilizza una versione precedente del

framework, il validation provider è già incluso in spring-
boot-starter-web

Gestione form Spring MVC

13

Luca Mainetti

Aggiungiamo la dipendenza dal validatore

! Aggiungiamo la dipendenza denominata spring-boot-

starter-validation nel pom.xml

! Aggiorniamo il progetto con click destro sulla root e

selezioniamo Maven → Sync project

<dependency>

    <groupId>org.springframework.boot</groupId>

    <artifactId>spring-boot-starter-validation</artifactId>

</dependency>

Gestione form Spring MVC

14

Luca Mainetti

Aggiorniamo il Controller con la validazione

! Implementiamo la validazione dell’oggetto contactForm nel

metodo handleNewContactSubmission

! Usiamo l’annotazione @Valid per definire contactForm come

oggetto da validare

! Aggiungiamo un secondo argomento al metodo, di tipo Errors,
che rappresenta l’esito della validazione. L’oggetto errors
conterrà la lista degli eventuali errori di validazione riscontrati nei
campi di contactForm

! Verifichiamo l’esito della validazione invocando il metodo

hasErrors. Se la validazione non va buon fine, lo handler
rimanda alla pagina di partenza contact-form.html

! Bisogna dichiarare sempre il parametro di tipo Errors subito

dopo l’oggetto da validare

Gestione form Spring MVC

15

Luca Mainetti

Classe ContactsController aggiornata

@Controller

@RequestMapping("/contacts")

public class ContactsController {

  @GetMapping("/new")

  public ModelAndView newContactForm() {

    return new ModelAndView("contact-form")

      .addObject(new ContactForm());

  }

  @PostMapping("/new")

  public ModelAndView handleNewContactSubmission(

    @ModelAttribute @Valid ContactForm contactForm, Errors errors) {

    if (errors.hasErrors()) {

      return new ModelAndView("contact-form");

    }

    return new ModelAndView("contact-details")

      .addObject("contact", contactForm);

  }

}

Gestione form Spring MVC

16

Luca Mainetti

Definire regole di validazione

! Per ora abbiamo indicato semplicemente a Spring qual è

l’oggetto di input che dovrà essere validato

! Adesso dobbiamo definire la logica di validazione

! Tale logica è espressa sotto forma di regole (vincoli) per i

singoli campi della form HTML, cioè dell’oggetto
contactForm, per determinare se i valori immessi sono
corretti oppure no

! Possiamo procedere nuovamente in maniera dichiarativa,
impiegando alcune annotazioni Java che sono definite nel
package javax.validation.constraints

! Come esercizio, aggiungiamo alla form anche il campo

email

Gestione form Spring MVC

17

Luca Mainetti

Classe ContactForm aggiornata

public class ContactForm {

  @NotEmpty

  @Size(max = 50)

  private String firstName;

  @NotEmpty

  @Size(max = 100)

  private String lastName;

  @NotEmpty

  @Size(max = 20)

  private String phone;

  @Email

  @Size(max = 100)

  private String email;

  … //getter e setter

}

Gestione form Spring MVC

18

Luca Mainetti

Visualizzare gli errori di validazione

! Visualizziamo gli errori di validazione nella medesima

pagina HTML che contiene la form

! Modifichiamo quindi il template contact-form.html e

aggiungiamo qualche elemento che nel seguito mostriamo
solo per i campi firstName e lastName

! In particolare, proprio sotto l’input aggiungiamo un blocco

div che contiene gli errori di validazione riscontrati

! Utilizziamo l’attributo th:if di Thymeleaf insieme con

l’espressione #fields.hasErrors(...), in modo da
visualizzare questo blocco solo nel caso in cui il campo
specificato dovesse effettivamente presentare degli errori

Gestione form Spring MVC

19

Luca Mainetti

Stralcio contact-form.html aggiornata

<form id="new-contact-form" method="post" class="content"

      th:action="@{/contacts/new}" th:object="${contactForm}">

    <h2>Nuovo contatto</h2>

    <div>

        <label>Nome</label>

        <input th:field="*{firstName}" type="text"/>

        <div th:if="${#fields.hasErrors('firstName')}">

            <span class="field-error" th:errors="*{firstName}"></span>

        </div>

    </div>

    <div>

        <label>Cognome</label>

        <input th:field="*{lastName}" type="text"/>

        <div th:if="${#fields.hasErrors('lastName')}">

            <span class="field-error" th:errors="*{lastName}"></span>

        </div>

    </div>

Gestione form Spring MVC

20

Luca Mainetti

Personalizzare i messaggi d’errore

! Se proviamo la pagina http://localhost:8080/contacts/new
commettendo volutamente errori sui dati, ad esempio
lasciando vuoti i campi e premendo Invio, visualizzeremo i
messaggi d’errore standard

! Questi messaggi sono definiti all’interno del file denominato
ValidationMessages.properties presente nel jar
associato alla dipendenza hibernate-validator

! Possiamo personalizzare i messaggi creando nella cartella
/resources della nostra applicazione il file denominato
ValidationMessages_it.properties, andando quindi
a specificare le chiavi che vogliamo sovrascrivere, ovvero
ridefinire

Gestione form Spring MVC

21

Luca Mainetti

File ValidationMessages_it.properties

jakarta.validation.constraints.NotEmpty.message=Campo
obbligatorio

jakarta.validation.constraints.Email.message=Inserire un
indirizzo email corretto

jakarta.validation.constraints.Size.message=Lunghezza
massima: {max} caratteri

Gestione form Spring MVC

22

Luca Mainetti

Template contact-details.html con email

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml"

      xmlns:th="http://www.thymeleaf.org">

<head>

  <meta charset="utf-8"/>

  <title th:text="${'Contatto - ' + contact.firstName + ' ' + contact.lastName}"></title>

  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bulma@0.9.1/css/bulma.min.css">

  <link rel="stylesheet" href="/main.css">

</head>

<body>

<div id="contact-details" class="content">

  <h2 th:text="${contact.firstName + ' ' + contact.lastName}"></h2>

  <div>

    <strong>Telefono: </strong> <span th:text="${contact.phone}"></span>

  </div>

  <div>

    <strong>Email: </strong> <span th:text="${contact.email}"></span>

  </div>

</div>

</body>

</html>

Gestione form Spring MVC

23

Luca Mainetti

