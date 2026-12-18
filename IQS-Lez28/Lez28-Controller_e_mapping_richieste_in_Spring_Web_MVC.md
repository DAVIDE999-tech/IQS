Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Controller e mapping richieste in Spring Web MVC
Prof. Luca Mainetti
Università del Salento

Spring Web MVC
| Controller e mapping richieste | Spring MVC | 2   | Luca Mainetti |
| ------------------------------ | ---------- | --- | ------------- |

Workflow di elaborazione delle richieste
| Controller e mapping richieste | Spring MVC | 3   | Luca Mainetti |
| ------------------------------ | ---------- | --- | ------------- |

In dettaglio
! L’architettura MVC separa le responsabilità di controllo dei casi d’uso da
quella di gestione dei dati e di presentazione dei medesimi a un utente
fisico oppure a generici client
! Si basa su tre componenti fondamentali
– Model: rappresenta il dominio dell’applicazione, le entità che lo compongono
e la logica operante su di esse
– View: ha il compito di presentare i dati all’utente o a generici client e
consente l’interazione con l’applicazione;
– Controller: gestisce l’interazione con l’utente intercettando le richieste e
modificando lo stato del Model se necessario, fornendo le risposte all’utente
o ai client tramite componenti View
! Spring MVC implementa solamente i componenti View e Controller,
delegando l’implementazione del Model alle classi di servizio (Service)
e ai Repository per l’accesso ai dati
Controller e mapping richieste Spring MVC 4 Luca Mainetti

Trasformiamo ciao mondo in applicazione web
! Creiamo una classe Controller che avrà il compito di dare lo
stato dell’applicazione tramite un Model a un componente
View
! Per definire un Controller è sufficiente creare una nuova
classe e annotarla come @Controller
! L’annotazione @Controller è una specializzazione di
@Component, dunque il ciclo di vita di un Controller
all’interno dell’applicazione è gestito dallo IoC container
! Non ci sono particolari prescrizioni sui nomi delle classi e
sulla struttura in package delle applicazioni Spring Boot, ma
solo convenzioni. Ad esempio vedete questo documento
Controller e mapping richieste Spring MVC 5 Luca Mainetti

Il nostro primo Controller
package it.unisalento.ingsoftware.ciao_mondo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class GreetingsController {
@RequestMapping("/")
public String greetings() {
return "hello-world";
}
}
Controller e mapping richieste Spring MVC 6 Luca Mainetti

Mapping della richiesta
! L’annotazione @RequestMapping è utilizzata per indicare
i/il metodi/o addetti/o alla gestione delle richieste HTTP
! Nel nostro esempio l’annotazione registra nel contesto
applicativo un handler per le richieste dirette verso l’URL /
! La stringa "hello-world" identifica il template HTML utilizzato
dallo handler per costruire la pagina (il componente View)
da restituire come risposta della richiesta intercettata
! Spring Boot supporta diverse tecnologie per template HTML
! Negli esempi che faremo durante le lezioni utilizzeremo
Thymeleaf, vista la sua semplicità e ricchezza di
componenti
Controller e mapping richieste Spring MVC 7 Luca Mainetti

Operazioni necessarie per il template HTML
! Aggiungere quindi la corrispondente dipendenza nel
pom.xml del progetto
! Includendo lo starter spring-boot-starter-
thymeleaf alle dipendenze del progetto, sarà automa-
ticamente configurato un “view resolver” che funge da
interprete per i template Thymeleaf
! Per default, i template HTML sono caricati dalla directory
/resources/templates
! Poiché nel Controller abbiamo specificato il template "hello-
world", il framework cercherà di recuperare il file
/resources/templates/hello-world.html
Controller e mapping richieste Spring MVC 8 Luca Mainetti

Dipendenza nel pom.xml e template HTML
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
Click destro su spring-boot-starter-thymeleaf → Maven → Sync project
<!DOCTYPE html>
<html>
<head>
<title>Pagina dei saluti</title>
</head>
<body>
<h1>Ciao Mondo!</h1>
</body>
</html>
Controller e mapping richieste Spring MVC 9 Luca Mainetti

Gestire più in dettaglio il mapping delle richieste
| Controller e mapping richieste | Spring MVC | 10  | Luca Mainetti |
| ------------------------------ | ---------- | --- | ------------- |

Struttura della richiesta HTTP
! Method: es: GET, POST;
! URL : file che vogliamo scaricare
! Version: versione di HTTP (es: HTTP/1.1)
! User-Agent: client utilizzato per collegarsi
! Accept: formato dei contenuti del client
! Accept-Charset: formato caratteri del client
! Accept-Encoding: codifica del client
! Accept-Language: linguaggio del client
! Authorization: credenziali possedute dal client
! Host: indirizzo dello host e numero della porta
! Date: data e ora del messaggio
! Upgrade: protocollo di comunicazione preferito
! Cookie: comunica il cookie al server
! If-Modified-Since: scarica la pagina solo se è
più recente della data specificata come
parametro
Controller e mapping richieste Spring MVC 11 Luca Mainetti

Un esempio di risposta HTTP
| Controller e mapping richieste | Spring MVC | 12  | Luca Mainetti |
| ------------------------------ | ---------- | --- | ------------- |

DispatcherServlet
! La DispatcherServlet è il componente di Spring che funge
da front controller e implementa i meccanismi di routing
delle richieste HTTP
! Spring si basa su una singola servlet che ha il compito di
intercettare le richieste dirette verso l’applicazione per poi
smistarle ai Controller di competenza
! Sono i Controller a farsi carico della gestione vera e propria
delle richieste, le quali sono recapitate in base alle URL di
destinazione
! La dipendenza spring-boot-starter-web configura la
DispatcherServlet per intercettare tutte le richieste (cioè le
URL corrispondenti al pattern /*)
Controller e mapping richieste Spring MVC 13 Luca Mainetti

Annotazione @RequestMapping
! Abbiamo detto che l’annotazione @RequestMapping è
utilizzata per indicare i/il metodi/o addetti/o alla gestione
delle richieste HTTP
! Il suo scopo è di definire un mapping tra un handler e una o
più URL identificate da un pattern
! L’elemento path dell’annotazione serve a specificare quali
URL saranno associate e gestite dal metodo
! Se non specifichiamo alcun metodo, HTTP li intercetta tutti
(GET, HEAD, POST, PUT)
@RequestMapping(path="/", method=RequestMethod.GET)
Controller e mapping richieste Spring MVC 14 Luca Mainetti

Affinare il mapping delle richieste HTTP
! È importante comprendere come rendere esplicito e
capillare il mapping delle richieste HTTP
! Infatti, in fase di sviluppo di un’applicazione Spring può
capitare di scoprire che qualcuno dei Controller presenta un
mapping ambiguo
! In tal caso il framework genera un’eccezione all’avvio
! A volte, specificare un pattern per le URL può non essere
sufficiente a identificare in modo preciso quali sono le
richieste che dovranno attivare l’invocazione di un certo
metodo handler
! È possibile specificare vincoli sui parametri dell’annotazione
@RequestMapping
Controller e mapping richieste Spring MVC 15 Luca Mainetti

Vincoli sui parametri della richiesta
! Valorizzando l’elemento params sarà possibile precisare
quali parametri devono essere presenti nella richiesta
affinché essa sia mappata correttamente sul metodo
annotato
! Con la sintassi seguente, il campo params consente
d’inserire un vincolo di presenza per il parametro req-
param
params = "req-param"
params = "req-param = paramValue"
Controller e mapping richieste Spring MVC 16 Luca Mainetti

Vincoli sugli header della richiesta
! L’elemento headers, permette di specificare quali header
sono supportati dal metodo annotato e quali valori sono
ammessi per gli stessi
! Caratteristica di questo elemento è il fatto di supportare
l’utilizzo di “wildcards” per i media type.
! È dunque possibile definire un vincolo sull’header content-
type della richiesta
headers = "req-header = value"
headers = "Content-Type = text/*"
Controller e mapping richieste Spring MVC 17 Luca Mainetti

Vincoli sui media type
! L’elemento consumes specifica quali sono i media type
accettati dal metodo handler
! L’elemento produces, in modo analogo, specifica il media
type atteso dal client (e “prodotto” dal server)
! Ad esempio, è possibile identificare le sole richieste HTTP
che accettano risposte in formato json con codifica UTF-8
consumes = {"text/plain","application/*"}
produces = "application/json; charset=UTF-8"
Controller e mapping richieste Spring MVC 18 Luca Mainetti

Mapping a livello di classe e a livello di metodi
! Finora abbiamo considerato il comportamento
dell’annotazione @RequestMapping quando applicata ai
singoli metodi di una classe Controller
! A volte può essere utile applicare determinati criteri di
mapping all’intero Controller, ovvero a tutti i suoi metodi
! L’annotazione @RequestMapping può essere applicata
anche a livello di classe evitando così inutili e pericolose
duplicazioni
! In questo modo si definiscono regole globali di mapping
che, se necessario, possono essere ridefinite o affinate a
livello di metodo tramite l’annotazione @GetMapping per il
metodo GET
Controller e mapping richieste Spring MVC 19 Luca Mainetti

Mettiamo tutto insieme con un esempio
! Spostiamo l’elemento path a livello di classe in modo che
sia una URL comune a tutti i metodi
! Introduciamo due nuovi template HTML per testare il
vincolo sui parametri e il vincolo sugli header
! Inserendo nel browser la richiesta localhost:8080
continueremo ad ottenere la pagina di saluto che già
conosciamo
! Se inseriamo nel browser la richiesta di
localhost:8080/?req-param, otterremo la nuova pagina di
test del vincolo sui parametri
! Per testare il vincolo sugli header dobbiamo usare Postman
Controller e mapping richieste Spring MVC 20 Luca Mainetti

Il controller GreetingsController modificato
@Controller
@RequestMapping("/")
public class GreetingsController {
@GetMapping
public String greetings() {
return "hello-world";
}
@GetMapping(params = "req-param")
public String greetingsWithParam() {
return "hello-world-params";
}
@GetMapping(headers = "req-header=hValue")
public String greetingsWithHeader() {
return "hello-world-headers";
}
}
Controller e mapping richieste Spring MVC 21 Luca Mainetti

Il template hello-world-params.html
<!DOCTYPE html>
<html>
<head>
<title>Pagina dei saluti: 'params' </title>
</head>
<body>
<h1>Ciao Mondo! (con "req-param")</h1>
</body>
</html>
Controller e mapping richieste Spring MVC 22 Luca Mainetti

Il template hello-world-headers.html
<!DOCTYPE html>
<html>
<head>
<title>Pagina dei saluti: 'headers'</title>
</head>
<body>
<h1>Ciao Mondo! (con "req-header=hValue")</h1>
</body>
</html>
Controller e mapping richieste Spring MVC 23 Luca Mainetti