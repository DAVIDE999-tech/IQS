Ingegneria del Software e Qualità del Software
a.a. 2026-2027

Contenuti dinamici in Spring Web MVC

Prof. Luca Mainetti

Università del Salento

View con contenuti dinamici

! Finora ora abbiamo sviluppato View statiche

! In un’applicazione Spring MVC le View hanno il compito di
presentare i dati e di offrire il punto di accesso ai servizi
proponendo contenuti che cambiano dinamicamente

! Analizziamo allora i meccanismi che possiamo utilizzare per

passare attributi da un Controller a una View

! Vediamo anche come sfruttare l’integrazione tra Spring

MVC e il motore di template HTML Thymeleaf per costruire
pagine con contenuto dinamico

! Più avanti impareremo anche a recuperare le informazioni

dalle richieste HTTP

Contenuti dinamici Spring MVC

2

Luca Mainetti

Interfaccia Model

@Controller

@RequestMapping("/")

public class GreetingsController {

  @GetMapping

  public String greetings(Model model) {

    String greetingsMessage = getGreetingsByTime(LocalTime.now()) +

      " Mondo!";

    model.addAttribute("message", greetingsMessage);

    return "hello-world";

  }

  …

  …

}

Contenuti dinamici Spring MVC

3

Luca Mainetti

Interfaccia Model (2)

public static String getGreetingsByTime(LocalTime time) {

    String greetings;

    if (time.isBefore(LocalTime.NOON)) {

      greetings = "Buongiorno";

    } else if (time.isBefore(LocalTime.of(18, 0))) {

      greetings = "Buon pomeriggio";

    } else {

      greetings = "Buonasera";

    }

    DateTimeFormatter myFormatObj = DateTimeFormatter.

      ofPattern("HH:mm:ss");

    greetings = "Sono le ore " + time.format(myFormatObj) +

      " " + greetings;

    return greetings;

    }

Contenuti dinamici Spring MVC

4

Luca Mainetti

Interfaccia Model (3)

! Abbiamo modificato la classe GreetingsController

concentrandoci sullo handler greetings

! In particolare, abbiamo aggiungo al metodo greetings un

parametro di tipo Model

! Model è un’interfaccia che rappresenta un contenitore di

oggetti, anche detti “attributi”

! Gli attributi sono accessibili sia dal Controller sia dalla View

! Possiamo utilizzare Model come oggetto Java di tipo Map,

aggiungendo o recuperando valori associati a chiavi
identificative

! Abbiamo anche aggiunto il metodo getGreetingsByTime

Contenuti dinamici Spring MVC

5

Luca Mainetti

Interfaccia Model (4)

! In sintesi, il metodo greetings ora restituisce dei saluti

che cambiano in base all’orario della richiesta

! Questo comportamento è ottenuto aggiungendo al Model il
risultato del metodo greetingsByTime tramite l’attributo
con chiave "message"

! In questo modo il messaggio può essere utilizzato nel
template "hello-world" e visualizzato nella pagina
HTML (più avanti vediamo come)

! Come ci possiamo aspettare, il meccanismo di passaggio

del parametro model al metodo è in carico allo IoC
container che inietta la dipendenza richiesta

Contenuti dinamici Spring MVC

6

Luca Mainetti

Classe ModelAndView

! Esiste anche un modo alternativo per trasferire informazioni

dal Controller alla View

! Possiamo infatti usare un oggetto di tipo ModelAndView

come valore di ritorno del nostro handler

! Come s’intuisce dal nome, la classe ModelAndView

permette di definire in un solo passaggio il template da
utilizzare e gli attributi da esporre al View

! Utilizzando la classe ModelAndView, il codice dello

handler greetings può essere aggiornato come riportato
nella slide successiva

! In questo caso non è necessario utilizzare il parametro di

tipo Model nel metodo greetings

Contenuti dinamici Spring MVC

7

Luca Mainetti

Classe ModelAndView (2)

@Controller

@RequestMapping("/")

public class GreetingsController {

  @GetMapping

  public ModelAndView greetings(){

    String greetingsMessage = getGreetingsByTime(LocalTime.now()) +

      " Mondo!";

    return new ModelAndView("hello-world")

      .addObject("message", greetingsMessage);

  }

  …

  …

}

Contenuti dinamici Spring MVC

8

Luca Mainetti

Utilizzare gli attributi nella pagina HTML

! Una volta specificati quali attributi devono essere inviati nella View,
possiamo recuperarli e utilizzarli all’interno di una pagina HTML

! Dobbiamo quindi coerentemente modificare il template hello-

world.html

! Il namespace xmlns:th="http://www.thymeleaf.org", definito

nel tag html, permette di utilizzare i tag di Thymeleaf

! Nel tag h1 è usato l’attributo th:text che consente di ottenere un

valore testuale da un’espressione e di visualizzarla come corpo di un
tag HTML

! In Thymeleaf, la sintassi ${...} permette di ottenere il risultato di

un’espressione. Nel nostro caso, dunque, tramite th:text, andiamo a
valorizzare il corpo della pagina HTML con il messaggio ottenuto
dall’espressione ${message}, la quale restituisce il valore dell’attributo
precedentemente aggiunto al Model nella forma <chiave, valore>

Contenuti dinamici Spring MVC

9

Luca Mainetti

Template hello-world.html modificato

<!DOCTYPE html>

<html xmlns:th="http://www.thymeleaf.org">

<head>

  <title>Pagina dei saluti</title>

</head>

<body>

  <h1 th:text="${message}"></h1>

</body>

</html>

Contenuti dinamici Spring MVC

10

Luca Mainetti

Annotazione @ModelAttribute

! Grazie all’annotazione @ModelAttribute è possibile

utilizzare un modo alternativo per aggiungere attributi al
Model, così da poterli utilizzare nei template HTML

! Andiamo ad introdurre un nuovo metodo al Controller

annotato con @ModelAttribute

! Tale metodo, in sostanza, è un getter che ha il compito di
aggiungere al Model un attribuito e il corrispondete valore
ogni volta che viene invocato da un handler del Controller

! È molto utile per aggiungere al Model attributi comuni a tutti

gli handler definiti in un Controller

! I metodi annotati con @ModelAttribute sono invocati subito
prima dell’handler per ogni richiesta gestita dallo stesso

Contenuti dinamici Spring MVC

11

Luca Mainetti

Controller con ModelAndWiew modificato

@Controller

@RequestMapping("/")

public class GreetingsController {

  @GetMapping

  public ModelAndView greetings(){

    String greetingsMessage = getGreetingsByTime(LocalTime.now()) +

      " Mondo!";

    return new ModelAndView("hello-world")

      .addObject("message", greetingsMessage);

  }

  @ModelAttribute("from")

  public String name() {

    return "Luca";

  }

}

Contenuti dinamici Spring MVC

12

Luca Mainetti

Template hello-world.html modificato

<!DOCTYPE html>

<html xmlns:th="http://www.thymeleaf.org">

<head>

  <title>Pagina dei saluti</title>

</head>

<body>

  <h1 th:text="${message}"></h1>

  <h2>Saluti da <span style="color:red", th:text="${from}">

                </span>!</h2>

</body>

</html>

Contenuti dinamici Spring MVC

13

Luca Mainetti

Prelevare informazioni dalle richieste HTTP

! Abbiamo visto come sia possibile, tramite l’annotazione

@RequestMapping, definire delle regole d’instradamento
di una richiesta HTTP in base ai parametri e agli header
inviati con la stessa

! Sarebbe utile poter prelevare questi valori in modo tale da
poterli utilizzare all’interno dei Controller per fornire una
risposta elaborata in modo dinamico

! Per ottenere questo comportamento possiamo usare

l’annotazione @RequestParam

! In particolare @RequestParam permette di associare un
parametro della richiesta HTTP a un corrispondente
parametro del metodo handler da essa annotato

Contenuti dinamici Spring MVC

14

Luca Mainetti

Annotazione @RequestParam

@GetMapping(params = "to")

  public ModelAndView userGreetings(@RequestParam("to")String toUser){

    String greetingsMessage = String.format(

      "%s %s!",

      getGreetingsByTime(LocalTime.now()),

      toUser

    );

    return new ModelAndView("hello-user")

      .addObject("message", greetingsMessage);

  }

Contenuti dinamici Spring MVC

15

Luca Mainetti

Annotazione @RequestParam (2)

! Il nuovo metodo userGreetings ha un parametro di tipo

String preceduto dall’annotazione @RequestParam

! Poiché userGreetings è configurato per gestire richieste
GET, il parametro to è recuperato dai valori presenti nella
query string della richiesta

! L’annotazione @RequestParam ha tre elementi

– name definisce il nome del parametro da prelevare tra quelli presenti

nella richiesta HTTP

– required è un booleano che specifica se il parametro è

obbligatorio (situazione di default)

– defaultValue permette d’impostare un valore di default per il

parametro annotato

Contenuti dinamici Spring MVC

16

Luca Mainetti

Template hello-user.html

<!DOCTYPE html>

<html xmlns:th="http://www.thymeleaf.org">

<head>

  <title>Pagina dei saluti</title>

</head>

<body style="width: 1200px">

 <h1 th:text="${message}"></h1>

 <h2>Saluti da <span style="color:red", th:text="${from}">

 </span>!</h2>

</body>

</html>

Contenuti dinamici Spring MVC

17

Luca Mainetti

Annotazione @RequestHeader

! Così com’è possibile associare un parametro di un hanlder
a un corrispondente parametro della richiesta HTTP, è
possibile associare un parametro di un header  con un
parametro del metodo

! Per ottenere questo comportamento possiamo utilizzare

l’annotazione @RequestHeader

! L’annotazione @RequestHeader espone gli stessi elementi

definiti in @RequestParam, così da poter specificare
header obbigatori ed eventuali valori di default

! Come visto per @RequestParam, i parametri annotati con

@RequestHeader sono obbligatori per default

Contenuti dinamici Spring MVC

18

Luca Mainetti

Annotazione @RequestHeader (2)

@GetMapping(params = "to")

  public ModelAndView userGreetings(

    @RequestParam(name = "to", defaultValue = "noname")String toUser,

    @RequestHeader("User-Agent") String userAgent){

    String greetingsMessage = String.format(

      "%s %s!",

      getGreetingsByTime(LocalTime.now()),

      toUser

    );

    return new ModelAndView("hello-user")

      .addObject("message", greetingsMessage)

      .addObject("userAgent", userAgent);

  }

Contenuti dinamici Spring MVC

19

Luca Mainetti

Template hello-user.html modificato

<!DOCTYPE html>

<html xmlns:th="http://www.thymeleaf.org">

<head>

  <title>Pagina dei saluti</title>

</head>

<body style="width: 1200px">

 <h1 th:text="${message}"></h1>

 <h2>Saluti da <span style="color:red", th:text="${from}">

 </span>!</h2>

 <p th:if="${userAgent != null}">Vedo che stai utilizzando questo

   client: <strong th:text="${userAgent}"></strong></p>

</body>

</html>

Contenuti dinamici Spring MVC

20

Luca Mainetti

Annotazione @PathVariable

! È possibile anche prelevare valori contenuti nella URL di

richiesta che possono essere utili per elaborare una
risposta dinamica

! Un esempio classico d’informazione reperibile nell’URL di
una risorsa è il suo ID, che potrebbe essere specificato
tramite il path invece di utilizzare un apposito parametro da
inviare nella richiesta

! Per ottenere questo comportamento possiamo utilizzare

l’annotazione @PathVariable

! Nell’esempio che segue, il nuovo handler greetingsById
gestisce le richieste GET dirette a URL del tipo /{userId}

Contenuti dinamici Spring MVC

21

Luca Mainetti

Annotazione @PathVariable (2)

@GetMapping("{userId}")

  public ModelAndView greetingsById(@PathVariable int userId) {

    String greetingsMessage = String.format(

      "%s %s!",

      getGreetingsByTime(LocalTime.now()),

      getUserById(userId)

    );

    return new ModelAndView("hello-user")

      .addObject("message", greetingsMessage);

  }

Contenuti dinamici Spring MVC

22

Luca Mainetti

Annotazione @PathVariable (3)

private static String getUserById(int id) {

        String[] users = {"Mario", "Roberta", "Carlo"};

        try {

            return users[id - 1];

        } catch (Exception e) {

            return "utente sconosciuto";

        }

  }

Contenuti dinamici Spring MVC

23

Luca Mainetti

