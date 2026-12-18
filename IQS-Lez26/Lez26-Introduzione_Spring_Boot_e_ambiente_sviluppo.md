Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Introduzione a Spring Boot e all’ambiente di sviluppo
Prof. Luca Mainetti
Università del Salento

Cos’è Spring
! Framework (cioè insieme di librerie) open source per lo
sviluppo di applicazioni Java
! Proposto nel 2002, ad opera di Rod Johnson, con l’obiettivo
di offrire un’alternativa “leggera” e flessibile a EJB, cioè
componenti software che implementano lato server la logica
di business di applicazioni web all'interno dell'architettura
Java EE
! Il cuore del framework è un «Inversion of Control container»
che gestisce il ciclo di vita degli oggetti che compongono
l’applicazione (configurazione, reperimento dipendenze,
creazione istanze) tramite Dependency Injection
Introduzione a Spring Boot 2 Luca Mainetti

Caratteristiche di Spring
! Non più un singolo framework ma un insieme di framework
(Spring Security, Spring Data, Spring Cloud ecc.)
! Flessibilità e modularità: Spring lascia ampia libertà allo
sviluppatore riguardo al percorso da seguire per arrivare al
risultato desiderato
! Elevata testabilità: grazie alla Dependency Injection,
paradigma che permette di eliminare dal nostro codice
dipendenze dirette tra le classi, si ottiene un’elevata
testabilità dei singoli componenti dell’applicazione
! Community numerosa: gli sviluppatori Spring sono
moltissimi, vari contribuiscono al framework con nuove
funzionalità, testing e bug-fixing
Introduzione a Spring Boot 3 Luca Mainetti

Architettura di Spring
| Introduzione | a Spring Boot | 4   | Luca Mainetti |
| ------------ | ------------- | --- | ------------- |

Elementi principali dell’architettura di Spring (1)
! Core Package (Core Container)
– È un runtime molto leggero e adatto alla
creazione di micro-servizi, ovvero un
container che si occupa dell’Inversion of
Control, che è implementata tramite la
tecnica denominata Dependency Injection
– L’elemento fondamentale e ̀ il
BeanFactory, che fornisce una
implementazione estesa del pattern
factory ed elimina la necessita ̀ di gestione
di singleton a livello di programmazione,
permettendo di disaccoppiare
configurazione e dipendenze dalla logica
applicativa
! MVC Package (Web)
– Ampio supporto a progettazione e
sviluppo secondo architettura Model-
View-Controller (MVC) per applicazioni
Web
Introduzione a Spring Boot 5 Luca Mainetti

Elementi principali dell’architettura di Spring (2)
! DAO Package (Data Access/Integration)
| –   | Livello di astrazione che non rende più  |     |     |
| --- | ---------------------------------------- | --- | --- |
necessario codice ripetitivo per JDBC, ne ́
parsing di codici di errore che dipendono
dal DBMS
| –   | Gestione delle transazioni sia da codice si  |     |     |
| --- | -------------------------------------------- | --- | --- |
in modo dichiarativo, non solo per classi
che implementano interfacce speciali
(possibilità aperta a tutti oggetti Java)
! ORM Package (Data Access/Integration)
| –   | Livello di integrazione con soluzioni  |     |     |
| --- | -------------------------------------- | --- | --- |
diffuse per Object-Relational Mapping,
come JPA, JDO, Hibernate, iBatis ecc.
| –   | Le varie soluzioni ORM suddette possono  |     |     |
| --- | ---------------------------------------- | --- | --- |
essere usate in combinazione con le altre
funzionalità di Spring, come la gestione
dichiarativa delle transazioni, proponendo
Spring anche come tecnologia di
integrazione
| Introduzione | a Spring Boot | 6   | Luca Mainetti |
| ------------ | ------------- | --- | ------------- |

Spring e Spring Boot (1)
! L’elevata flessibilità di Spring ne rende anche molto
complessa la configurazione e poco favorevole la curva di
apprendimento
! Nel 2013 viene rilasciato Spring Boot con l’intento di
semplificare alcuni aspetti del framework, soprattutto per
quanto riguarda la fase di bootstrap di nuovi progetti
! Spring Boot non è un nuovo framework per la creazione di
applicazioni, bensì una sorta di “sovrastruttura” che
permette di sfruttare le caratteristiche di Spring con uno
sforzo minore da parte dello sviluppatore grazie a un
insieme di configurazioni di default
Introduzione a Spring Boot 7 Luca Mainetti

Spring e Spring Boot (2)
! Le applicazioni Spring Boot sono «stand alone», eseguibili
via main(). La build genera un pacchetto eseguibile, che
include una versione embedded del web container (Tomcat)
Spring Spring Boot
Introduzione a Spring Boot 8 Luca Mainetti

Caratteristiche di Spring Boot
! Semplifica la creazione di progetti pronti all’esecuzione
– Spring Initializr (ora accessibile via API da IntelliJ IDEA)
– Spring starters (per la gestione semplificata delle dipendenze)
! Semplifica la configurazione dei progetti
– Auto-configurazione nella maggior parte dei casi
– Elimina la necessità di definire tutto in XML (cosa ancora possibile in
casi specifici e per configurazioni particolari)
! Lo sviluppo è supportato dalle annotazioni
! Genera un JAR stand alone
– Incorpora un web server nel JAR (Tomcat)
– È comunque possibile generare un WAR per il deploy su web server
Introduzione a Spring Boot 9 Luca Mainetti

Ambiente di sviluppo
! JDK
– Spring Boot 2.x è compatibile con tutte le versioni di java a partire
dalla 8. Io sto utilizzando la 23
! JRE
– Per l’esecuzione delle applicazioni
! Maven o Gradle
– Per la gestione delle dipendenze e la creazione di artefatti eseguibili
! IDE
– Spring Tools basato su Eclipse è l’IDE ufficiale di Spring Boot,
IntelliJ IDEA, NetBenas
! Git, Docker, Postman
Introduzione a Spring Boot 10 Luca Mainetti

Creare un progetto Spring Boot
! New Project à Generators à Spring Boot
|     |     | … oppure … |     |     |
| --- | --- | ---------- | --- | --- |
! Aprire Spring Initializr (https://start.spring.io)
Project: gestione build con Maven o Gradle
!
! Language: Java, Kotlin e Groovy
! Spring Boot: scegliere l’ultima versione stabile (4.2.0)
! Project Metadata: inserire i metadati essenziali per Maven
| –   | Group ID: it.unisalento.ingsoftware |     |     |     |
| --- | ----------------------------------- | --- | --- | --- |
–
Artifact ID: ciao-mondo
| –   | Packaging: Jar           |     |     |     |
| --- | ------------------------ | --- | --- | --- |
| –   | Configuration: Properies |     |     |     |
Dependencies: “Add dependencies...”, aggiungere Spring Boot
!
DevTools e Spring Web e selezionare “Generate”
| Introduzione | a Spring Boot |     | 11  | Luca Mainetti |
| ------------ | ------------- | --- | --- | ------------- |

Struttura del progetto (1)
! La cartella src con il codice sorgente del progetto
– Due directory principali: main contiene l’applicazione principale e
test contiene i test automatici
! File pom.xml, in cui è possibile aggiungere le dipendenze
del progetto — alcune delle quali già definite tramite Spring
Initializr — e le configurazioni relative alla build
dell’applicazione
! File mvnv, mvnv.cmd e la directory .mvn costituiscono il
“Maven Wrapper”, un tool per compilare ed eseguire il
progetto senza bisogno di un’installazione di Maven
! File .gitignore, per gestire il versioning del progetto con Git
Introduzione a Spring Boot 12 Luca Mainetti

Struttura del progetto (1)
| Introduzione | a Spring Boot | 13  | Luca Mainetti |
| ------------ | ------------- | --- | ------------- |

Project Object Model e gestione delle dipendenze
| Introduzione | a Spring Boot | 14  | Luca Mainetti |
| ------------ | ------------- | --- | ------------- |

Elementi principali del POM generato
! Il file pom.xml (Project Object Model) permette di
configurare tutti gli aspetti legati alla generazione di una
build, cioè un file jar nel nostro caso
! Nelle prime righe del file ritroviamo i parametri prima
impostati in Spring Initializr, in particolare groupId e
artifactId
! La sezione dependencies include la lista dei pacchetti (cioè
le dipendenze) necessari alla compilazione
dell’applicazione. Anche in questo caso è possibile
riconoscere le opzioni selezionate in precedenza con
Spring Initializr
Introduzione a Spring Boot 15 Luca Mainetti

Configurazioni generali
! Un elemento fondamentale di un progetto Spring Boot è il
file “application.properties”, presente nella directory
“src/main/resources”
! Questo file permette di definire in modo rapido le principali
configurazioni di un progetto senza ricorrere a classi di
configurazione o a XML (https://docs.spring.io/spring-
boot/docs/2.4.x/reference/html/appendix-application-
properties.html)
! Inizialmente il file risulta vuoto, solo default
! In altri termini, il file contiene solo il nome dell’applicazione
“spring.application.name=ciao-mondo” e tutto il resto è
lasciato alle configurazioni di default
Introduzione a Spring Boot 16 Luca Mainetti

Le classi principali (1)
! it.unisalento.ingsoftware.ciao_mondo.CiaoMondoApplication
è l’entry point dell’applicazione
! Si tratta di una classe eseguibile, infatti contiene il metodo
main
! Come vale per la maggior parte dei framework moderni per
lo sviluppo di applicazioni web, i progetti Spring Boot non
richiedono necessariamente il deployment dell’applicazione
in un web container “esterno” per essere eseguiti
! L’applicazione è quindi totalmente autosufficiente e può
essere eseguita come una qualsiasi console
Introduzione a Spring Boot 17 Luca Mainetti

Le classi principali (2)
! L’annotazione @SpringBootApplication include le
funzionalità di tre annotazioni del framework Spring 5.0
! @EnableAutoConfiguration abilita le auto-
configurazioni definite nei pacchetti starter inclusi nel
progetto
! @Configuration abilita la definizione di configurazioni
all’interno della stessa classe CiaoMondoApplication, nel
caso non volessimo utilizzare ulteriori classi di
configurazione
! @ComponentScan abilita la registrazione delle classi
annotate come @Component presenti all’interno del
package it.unisalento.ingsoftware.ciao_mondo
Introduzione a Spring Boot 18 Luca Mainetti

Le classi principali (3)
! Nel metodo main si importa la classe SpringApplication che
è utilizzata per lanciare l’applicazione dopo aver caricato le
configurazioni
! Le configurazioni possono essere definite nel file
application.properties, nella stessa classe
CiaoMondoApplication o in altre classi di configurazione
presenti all’interno del progetto
! it.unisalento.ingsoftware.ciao_mondo.CiaoMondoApplicationTests
è la classe utilizzata per definire test case dell’applicazione
! La classe SpringRunner è un test runner che usa IoC
! L’annotazione @SpringBootTest crea un ambiente di
test in base alle configurazioni definite per l’applicazione
Introduzione a Spring Boot 19 Luca Mainetti

Facciamo alcune prove
! Caricare il progetto in IntelliJ IDEA
! Osservare come procedono le fasi del caricamento
! Verificare la struttura del progetto all’interno dell’ambiente di
sviluppo
! Eseguire il progetto
! Interagire con la classe CiaoMondoApplication via web
browser (http://localhost:8080)
! Scaricare Postman e inviare Get a http://localhost:8080
! Eseguire la classe CiaoMondoApplicationTests
Introduzione a Spring Boot 20 Luca Mainetti