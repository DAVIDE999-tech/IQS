Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Design pattern per architetture a microservizi (parte 1)
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Dare una brevissima introduzione al modello MVC del
framework J2EE
! Comprendere come i design pattern della GoF hanno
influenzato le architetture monolitiche
! Analizzare alcuni design pattern del framework J2EE e
delle architetture monolitiche
! Introdurre alcuni importanti design pattern per le architetture
a microservizi
Design pattern microservizi (parte 1) 2 Luca Mainetti

JSP model 1
| Design pattern microservizi | (parte 1) | 3   | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

La pipeline di generazione della pagina html
| Design pattern microservizi | (parte 1) | 4   | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Problemi
! Troppe responsabilità alla pagina JSP
! Presentation e controllo sono gestiti dallo stesso modulo
! I dettagli di questi due aspetti (molto differenti) sono esposti
agli stessi sviluppatori
! Limiti nell’evoluzione indipendente di presentation e
controllo
Design pattern microservizi (parte 1) 5 Luca Mainetti

JSP model 2
| Design pattern microservizi | (parte 1) | 6   | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Front Controller pattern
| Design pattern microservizi | (parte 1) | 7   | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Composite View pattern
| Design pattern microservizi | (parte 1) | 8   | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Componenti coinvolti
| Design pattern microservizi | (parte 1) | 9   | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Core J2EE pattern map
| Design pattern microservizi | (parte 1) | 10  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Core J2EE pattern map: presentation tier
| Design pattern microservizi | (parte 1) | 11  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Core J2EE pattern map: business and data tier
| Design pattern microservizi | (parte 1) | 12  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Monolithic architecture
! Contesto
– Bisogna sviluppare un’applicazione server-side costituita da più
moduli
– Deve supportare differenti client
– Deve esporre API
! Condizioni
– Esiste un team dedicato all’applicazione
– Nuovi sviluppatori devono diventare produttivi rapidamente
– Si vogliono eseguire più esemplari dell’applicazione su differenti
macchine per motivi di scalabilità
! Soluzione: creare un’applicazione con architettura
monolitica, ad esempio un singolo Java WAR
Design pattern microservizi (parte 1) 13 Luca Mainetti

Monolithic architecture (cont.)
| Design pattern microservizi | (parte 1) | 14  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Microservice architecture
! Contesto
– Bisogna sviluppare un’applicazione server-side costituita da più
moduli
– Deve supportare differenti client
– Deve esporre API
! Condizioni
– Esiste un team dedicato all’applicazione
– Nuovi sviluppatori devono diventare produttivi rapidamente
– Si vogliono eseguire più esemplari dei singoli moduli anche
indipendentemente su differenti macchine per motivi di scalabilità
! Soluzione: creare un’applicazione costituita da un insieme
di servizi fortemente disaccoppiati
Design pattern microservizi (parte 1) 15 Luca Mainetti

Microservice architecture (cont.)
| Design pattern microservizi | (parte 1) | 16  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Microservice architecture: pattern correlati
| Design pattern microservizi | (parte 1) | 17  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Il pattern Inversion of Control (IoC)
! Problema: dipendenze rigide tra classi
! L’applicazione di design pattern porta a costruire sistemi
con molte classi a granularità fine
! Come conseguenza, spesso singole classi hanno
dipendenze da decine di altre classi, quindi
– E’ complicato modificare una classe perché tale cambiamento
coinvolge altre classi (Rigidità̀)
– Effettuando una modifica ad una classe, un’altra parte del sistema
smette di funzionare (Fragilità)
– E’ complicato riutilizzare moduli di un’applicazione perché prima
devono essere “sganciati” dal resto del codice (Immobilità̀)
Design pattern microservizi (parte 1) 18 Luca Mainetti

Il pattern IoC (cont.)
! Soluzione
– I moduli di alto livello non devono dipendere da quelli di
basso livello: entrambi dovrebbero dipendere solo da
astrazioni (interfacce)
– Le astrazioni non dovrebbero dipendere dai moduli di
basso livello, questi ultimi dovrebbero dipendere dalle
astrazioni
Design pattern microservizi (parte 1) 19 Luca Mainetti

Il pattern IoC: esempio astratto
| public class A {          |     | public class A {                    |     |
| ------------------------- | --- | ----------------------------------- | --- |
|     private B b;          |     |     private B b;                    |     |
|     public A()     {      |     |     public A() {                    |     |
|         b = new B();      |     |         b = Factory.getObjectOfB(); |     |
|     }                     |     |     }                               |     |
|     public void Task1() { |     |     public void Task1() {           |     |
        // do something here..         // do something here..
|         b.someMethod(); |     |         b.someMethod(); |     |
| ----------------------- | --- | ----------------------- | --- |
        // do something here..         // do something here..
|     }            |     |     }                  |     |
| ---------------- | --- | ---------------------- | --- |
| }                |     | }                      |     |
| public class B { |     | public class Factory { |     |
    public void someMethod() {      public static B getObjectOfB() {
|         //doing something.. |           |         return new B(); |               |
| --------------------------- | --------- | ----------------------- | ------------- |
|     }                       |           |     }                   |               |
| }                           |           | }                       |               |
| Design pattern microservizi | (parte 1) | 20                      | Luca Mainetti |

Esempio concreto di Java IoC
| Design pattern microservizi | (parte 1) | 21  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Il pattern API Gateway
! Contesto
– Bisogna sviluppare un’applicazione server-side costituita da più moduli con
architettura a microservizi
– Deve supportare differenti client differenti (Html5/JavaScript, Android, iOS)
– Deve esporre API
! Condizioni
– La granularità dei servizi di back-end è differente da quello che si
aspetterebbero i client
– Client diversi richiedono informazioni differenti per le medesime operazioni
– Il numero di servizi di back-end cambia dinamicamente
– La granularità dei servizi di back-end cambia dinamicamente
! Soluzione: implementare un API gateway che fornisce un entry point
unico per tutti i client
Design pattern microservizi (parte 1) 22 Luca Mainetti

Il pattern API Gateway (cont.)
| Design pattern microservizi | (parte 1) | 23  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Esempio concreto di Java API Gateway
| Design pattern microservizi | (parte 1) | 24  | Luca Mainetti |
| --------------------------- | --------- | --- | ------------- |

Riferimenti
! Deepak Alur, Dan Malks e John Crupi, “Core J2EE
Patterns: Best Practices and Design Strategies”, Prentice
Hall, 2nd edition edizione (4 dicembre 2013)
! www.corej2eepatterns.com/Patterns/
! microservices.io/patterns/microservices.html
Design pattern microservizi (parte 1) 25 Luca Mainetti