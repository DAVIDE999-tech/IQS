Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Design pattern per architetture a microservizi (parte 2)
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Introdurre altri importanti design pattern per le architetture a
microservizi
! Apprendere il messaging tramite RabbitMQ
Design pattern microservizi (parte 2) 2 Luca Mainetti

Microservice architecture: pattern correlati
| Design pattern microservizi (parte 2) | 3   | Luca Mainetti |
| ------------------------------------- | --- | ------------- |

Il pattern Messaging
! Contesto
– Si è deciso di realizzare un’architettura a microservizi
– I servizi devono ricevere richieste da applicazioni client
! Condizioni
– I servizi devono spesso comunicare tra di loro per fornire le funzioni
ai client
– La comunicazione sincrona crea accoppiamento forte, i servizi
devono risultare disponibili anche durante l’attesa delle risposte
! Soluzione: usare comunicazione asincrona tra i servizi, la
comunicazione si deve basare su scambio di messaggi
Design pattern microservizi (parte 2) 4 Luca Mainetti

Il pattern Messaging: RabbitMQ
| Coda semplice | Coda di lavoro |     | Publish/subscribe |
| ------------- | -------------- | --- | ----------------- |
Instradamento selettivo Ricezione per topic
Remore Procedure Call
| Design pattern microservizi (parte 2) |     | 5   | Luca Mainetti |
| ------------------------------------- | --- | --- | ------------- |

RabbitMQ: risorse da scaricare e configurare
! Scaricare e installare RabbitMQ (l’ultima versione
disponibile è la 4.4.0)
! Usare un package manager per gestire l’avvio e lo stop di
RabbitMQ (in MacOS uso Homebrew)
! Scaricare da Maven (com.rabbitmq) il client Java per
RabbitMQ (amqp-client-5.37.1.jar)
! Scaricare e installare le librerie SLF4J API (slf4j-api-
1.7.36.jar) and SLF4J Simple (slf4j-simple-1.7.36.jar)
[Se si usa Maven, sono già incluse nell’amqp-client]
! Aggiungere le librerie al progetto IntelliJ IDEA nel quale
scriviamo il codice di esempio
Design pattern microservizi (parte 2) 6 Luca Mainetti

Esempio di notifica su coda semplice RabbitMQ
Architettura
Invio messaggio
Ricezione messaggio
| Design pattern microservizi (parte 2) | 7   | Luca Mainetti |
| ------------------------------------- | --- | ------------- |

Esempio di messaggi su coda publish/subscribe
RabbitMQ
Architettura con exchange
Binding con le code
Sottoscrizione alle code
Design pattern microservizi (parte 2) 8 Luca Mainetti

Esempio di messaggi su coda Topic RabbitMQ
L’exchange è governato da topic
La sottoscrizione può specificare topic
| Design pattern microservizi (parte 2) | 9   | Luca Mainetti |
| ------------------------------------- | --- | ------------- |

Il pattern Server-side Page Composition
! Contesto
– Si è deciso di realizzare un’architettura a microservizi
– Alcune UI devono mostrare dati che provengono da più servizi
! Condizioni
– È possibile circoscrivere a uno specifico servizio ogni informazione
atomica da mostrare all’utente
! Soluzione: ogni team separato di sviluppatori dedito a uno
specifico servizio genera il proprio frammento HTML.
Un team UI è responsabile di creare i template e di
aggregare i frammenti lato server
Design pattern microservizi (parte 2) 10 Luca Mainetti

Il pattern Server-side Page Composition (cont.)
| Design pattern microservizi (parte 2) | 11  | Luca Mainetti |
| ------------------------------------- | --- | ------------- |

Il pattern Server-side Page Composition (cont.)
| Design pattern microservizi (parte 2) | 12  | Luca Mainetti |
| ------------------------------------- | --- | ------------- |

Il pattern Client-side Page Composition
! Contesto
– Si è deciso di realizzare un’architettura a microservizi
– Alcune UI devono mostrare dati che provengono da più servizi
! Condizioni
– È possibile circoscrivere a uno specifico servizio ogni informazione
atomica da mostrare all’utente
! Soluzione: ogni team separato di sviluppatori dedito a uno
specifico servizio sviluppa il proprio componente di UI lato
client.
Un team UI è responsabile di creare lo scheletro della UI
che aggrega i componenti lato client
Design pattern microservizi (parte 2) 13 Luca Mainetti

Il pattern Client-side Page Composition (cont.)
| Design pattern microservizi (parte 2) | 14  | Luca Mainetti |
| ------------------------------------- | --- | ------------- |

Il pattern Client-side Page Composition (cont.)
| <html> |         |                   |     | <my-fragment> </my-fragment>                 |     |
| ------ | ------- | ----------------- | --- | -------------------------------------------- | --- |
|        | <head>  |                   |     |                                              |     |
|        |         | <Title />         |     |                                              |     |
|        |         | <Static-Assets /> |     | class MyFragment extends HTMLElement {       |     |
|        |         | <Meta-Tags />     |     |   connectedCallback() {                      |     |
|        | </head> |                   |     |     this.innerHTML = `<h1>Hello world</h1>`; |     |
|        | <body>  |                   |     |   }                                          |     |
|        |         | <Team_A />        |     | }                                            |     |
|        |         | <Tram_B />        |     |                                              |     |
    <Team_C /> customElements.define('my-fragment', MyFragment);
|     | </body> |     |     |     |     |
| --- | ------- | --- | --- | --- | --- |
</html>
<html>
|     | <head>  |                                     |     |                                       |     |
| --- | ------- | ----------------------------------- | --- | ------------------------------------- | --- |
|     |         | <fragment src="./title.html" />     |     |                                       |     |
|     |         | <fragment src="./assets.html" />    |     |                                       |     |
|     |         | <fragment src="./meta-tags.html" /> |     |                                       |     |
|     | </head> |                                     |     | Esempi statici e dinamici di utilizzo |     |
|     | <body>  |                                     |     |                                       |     |
di frammenti in HTML
|     |         | <fragment src="./team_a.html" /> |     |     |     |
| --- | ------- | -------------------------------- | --- | --- | --- |
|     |         | <fragment src="./team_b.html" /> |     |     |     |
|     |         | <fragment src=»./team_c.html" /> |     |     |     |
|     | </body> |                                  |     |     |     |
</html>
| Design pattern microservizi (parte 2) |     |     | 15  |     | Luca Mainetti |
| ------------------------------------- | --- | --- | --- | --- | ------------- |

Riferimenti
! microservices.io/patterns/microservices.html
! https://www.rabbitmq.com
| Design pattern microservizi (parte 2) | 16  | Luca Mainetti |
| ------------------------------------- | --- | ------------- |