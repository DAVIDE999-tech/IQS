Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Dependency Injection e Inversion of Control in Spring
Prof. Luca Mainetti
Università del Salento

Inversion of Control (IoC) in Spring
! L’IoC in Spring è esattamente il design pattern che abbiamo
analizzato nel dettaglio
! Nel contesto di Spring e di ogni altro framework di sviluppo
lo possiamo “rileggere” in questo modo: «non è il codice
applicativo a richiamare le classi di una libreria, ma è
piuttosto il “core” della libreria a richiamare le classi
applicative»
! La libreria (il framework, cioè Spring, nel nostro caso)
implementa le componenti comuni a ogni applicazione,
consentendo allo sviluppatore di concentrarsi sulla logica di
business specifica del suo progetto
DI e IoC in Spring 2 Luca Mainetti

IoC in Spring (2)
Architettura senza IoC Architettura con IoC
| DI e IoC in Spring | 3   | Luca Mainetti |
| ------------------ | --- | ------------- |

Dependency Injection (DI) in Spring
! La DI è il nome che si dà a una delle differenti
implementazioni dell’IoC [Martin Fowler, 2004]
! In Spring l’IoC è implementato tramite la DI
! In sostanza, la DI prevede che un oggetto debba ricevere
dall’esterno tutte le sue dipendenze, cioè le altre istanze
(ovvero gli altri oggetti) di cui ha bisogno per svolgere il suo
compito
! L’“iniezione” di questi oggetti ausiliari alla logica di business
può avvenire in fase di creazione, tramite costruttori, oppure
utilizzando metodi setter
! Sono due approcci stilistici differenti
DI e IoC in Spring 4 Luca Mainetti

DI a livello di costruttore o di metodi setter
DI a livello di costruttore
public class ConstructorInjection {
      private Dependency dep;
      public ConstructorInjection(Dependency dep) {
|     |     | this.dep = dep; } |     |     |
| --- | --- | ----------------- | --- | --- |
}
DI a livello di metodi setter
public class SetterInjection {
|        | private Dependency dep;                       |                      |     |     |
| ------ | --------------------------------------------- | -------------------- | --- | --- |
|        | public void setMyDependency(Dependency dep) { |                      |     |     |
|        |                                               | this.dep = dep;    } |     |     |
}
| DI e IoC in Spring |     |     | 5   | Luca Mainetti |
| ------------------ | --- | --- | --- | ------------- |

Spring IoC container
! In generale, disaccoppiare la creazione di un oggetto da
quella delle sue dipendenze è una buona pratica di codifica
che andrebbe applicata quanto più è possibile, a
prescindere dall’uso di uno specifico framework di sviluppo
! Spring facilita la vita degli sviluppatori, occupandosi
direttamente della creazione degli oggetti necessari
all’esecuzione di un’applicazione, iniettando, dove
necessario, le dipendenze di ciascuna istanza di classe
! Questa funzione è ottenuta tramite l’IoC container
! L’IoC container gestisce il ciclo di vita di tutti gli oggetti
dell’applicazione, sia componenti interni del framework sia
classi di business logic (“bean”)
DI e IoC in Spring 6 Luca Mainetti

Bean
! Un bean è una classe Java che può implementare logica di
business (Plain Old Java Object – POJO)
! La sua codifica deve seguire alcuni semplici regole stilistiche che
ne favoriscono la standardizzazione e, quindi, ne rendono più
rapido e intuitivo il riuso
! La classe bean deve avere un costruttore senza argomenti
! Le proprietà devono essere accessibili usando get, set, is (per i
booleani al posto di get) e altri metodi accessori seguendo una
convenzione standard per i nomi
! La classe bean dovrebbe essere serializzabile, cioè capace di
salvare e ripristinare il suo stato in modo persistente
! La classe bean non dovrebbe contenere alcun metodo richiesto
per la gestione degli eventi, che invece sono gestiti con Observer
DI e IoC in Spring 7 Luca Mainetti

Dichiarare componenti bean
! La dichiarazione dei bean, come in generale la
configurazione di un’applicazione Spring, può avvenire in
tre modi differenti
– Tramite file XML
– Tramite codice scrivendo una classe di configurazione
– Tramite annotazione Java
! L’uso anche combinato di annotazioni e classi di
configurazione è chiaramente più comodo, rapido e intuitivo
rispetto allo XML
! Tuttavia l’uso di XML rappresenta un approccio dichiarativo
che ha i suoi vantaggi nelle situazioni di maggiore
complessità
DI e IoC in Spring 8 Luca Mainetti

Annotazione @Component
! Abbiamo già visto come l’annotazione denominata
@SpringBootApplication, applicata al main del progetto
ciao-mondo, abiliti una serie di funzionalità e configurazioni di
default
! Tra le funzioni principali c’è il “component scan”, ovvero la
scansione dei package del progetto alla ricerca di tutte le classi
marcate come componenti
! Il componenti, cioè classi riusabili, sono definiti tramite
l’annotazione @Component
! All’avvio dell’applicazione, Spring esegue la scansione dei
componenti. Tutte le classi annotate con @Component sono
istanziate come singleton e registrate nell’application context. Le
istanze create sono disponibili per essere iniettate in altri bean
DI e IoC in Spring 9 Luca Mainetti

Le tipologie di componenti Spring
! Un’applicazione Web basata su Spring prevede tre
categorie di componenti: Controller, Service e Repository
! Controller: si occupa di gestire le interazioni tra utenti e
logica di business.
Annotazione @Controller
! Service: codifica la logica di business ed ha la funzione di
elaborare i dati e di fornirli ai Controller per essere esposti
verso il client.
Annotazione @Service
! Repository: recupera i dati da una generica sorgente
(database, file, API REST e così via).
Annotazione @Repository
DI e IoC in Spring 10 Luca Mainetti

Architettura di un’applicazione web in Spring
| DI e IoC in Spring | 11  | Luca Mainetti |
| ------------------ | --- | ------------- |

Annotazione @Bean
! Quando non possiamo avvalerci del component scan,
possiamo dichiarare componenti tramite l’annotazione
@Bean
|                    | @Configuration                   |                                         |                                | //La classe è sorgente di bean |               |
| ------------------ | -------------------------------- | --------------------------------------- | ------------------------------ | ------------------------------ | ------------- |
|                    | public class ExampleBeanConfig { |                                         |                                |                                |               |
|                    |                                  | @Bean                                   |                                |                                |               |
|                    |                                  | public ExampleComponent myComponent() { |                                |                                |               |
|                    |                                  |                                         | return new ExampleComponent(); |                                |               |
|                    |                                  | }                                       |                                |                                |               |
|                    | // ...                           |                                         |                                |                                |               |
|                    | }                                |                                         |                                |                                |               |
| DI e IoC in Spring |                                  |                                         |                                | 12                             | Luca Mainetti |

Annotazione @Bean (2)
! L’annotazione @Bean può essere utilizzata all’interno di
una classe di configurazione per annotare un metodo che
funge da factory per il bean
! L’oggetto restituito dal metodo è quindi preso in carico dallo
IoC container
! Per default, tutti gli oggetti istanziati dallo IoC container
sono disponibili come singleton
! All’interno del progetto avremo quindi una sola istanza di
ogni bean
! Questo comportamento, tuttavia, può essere configurato
diversamente in base alle esigenze del sistema
DI e IoC in Spring 13 Luca Mainetti

Annotazione @Autowired
! Per indicare a Spring che una certa dipendenza dev’essere recuperata
dallo IoC container e deve essere assegnata a uno specifico oggetto si
utilizza l’annotazione @Autowired
! L’annotazione @Autowired può essere applicata a diversi elementi
della nostra classe
– A un campo (una proprietà)
– A un metodo
– A un costruttore
! In tutti e tre i casi, il compito dell’annotazione @Autowired è di
indicare a Spring quali sono le dipendenze richieste da un determinato
oggetto
! Tali dipendenze sono ricercate tra le istanze presenti nello IoC
container e, se presenti, sono iniettate mediante il costruttore o il
metodo annotato
DI e IoC in Spring 14 Luca Mainetti

Esempio di @Autowired
@Component
public class MyClass {
|     | private MyDependency myDependency;          |     |                                   |     |     |
| --- | ------------------------------------------- | --- | --------------------------------- | --- | --- |
|     | @Autowired                                  |     |                                   |     |     |
|     | public MyClass(MyDependency myDependency) { |     |                                   |     |     |
|     |                                             |     | this.myDependency = myDependency; |     |     |
|     | }                                           |     |                                   |     |     |
|     | // ...                                      |     |                                   |     |     |
}
| DI e IoC in Spring |     |     |     | 15  | Luca Mainetti |
| ------------------ | --- | --- | --- | --- | ------------- |

Esempio di @Autowired (2)
! La classe MyClass necessita di un oggetto di tipo
MyDependency per essere istanziata; tale dipendenza sarà
iniettata tramite il costruttore
! A sua volta anche l’istanza di MyClass, quando creata, sarà
disponibile per soddisfare ulteriori dipendenze
! L’autowiring delle dipendenze funziona solamente per i
componenti istanziati dallo IoC container
! Cioè, se creiamo un oggetto tramite new, anche se la sua
classe è annotata come @Component, l’autowiring non
sarà eseguito e le sue dipendenze non saranno popolate
! Se ci si dimentica di dichiarare una dipendenza per una
classe di business, l’applicazione va in crash all’avvio
DI e IoC in Spring 16 Luca Mainetti

Evitare ambiguità tra dipendenze
@Controller
public class MyController {
|     | public MyController(MyDependency myDependency) { |        |     |     |
| --- | ------------------------------------------------ | ------ | --- | --- |
|     |                                                  | // ... |     |     |
|     | }                                                |        |     |     |
}
@Bean
public MyDependency myDependency1 {
|     | return new MyDependency(“Prima dipendenza”); |     |     |     |
| --- | -------------------------------------------- | --- | --- | --- |
}
@Bean
public MyDependency myDependency2 {
|     | return new MyDependency(“Seconda dipendenza”); |     |     |     |
| --- | ---------------------------------------------- | --- | --- | --- |
}
| DI e IoC in Spring |     |     | 17  | Luca Mainetti |
| ------------------ | --- | --- | --- | ------------- |

Risoluzione delle dipendenze
! Spring risolve le dipendenze da iniettare nei campi annotati
con @Autowired in base al loro tipo
! Può però capitare, come nel caso che abbiamo presentato
in precedenza, che nel container siano presenti più istanze
di una stessa classe
! In tal caso il framework non è in grado di determinare quale
sia il giusto bean da iniettare e lancia un’eccezione di tipo
org.springframework.beans.factory.Unsatisfie
dDependencyException
! L’applicazione viene bloccata all’avvio dal framework che,
tuttavia, nel messaggio d’errore suggerisce come risolvere
le dipendenze ambigue
DI e IoC in Spring 18 Luca Mainetti

Annotazione @Qualifier
@Controller
public class MyController {
|     | public MyController(@Qualifier("dependency2") |        |     |                              |     |
| --- | --------------------------------------------- | ------ | --- | ---------------------------- | --- |
|     |                                               |        |     | MyDependency myDependency) { |     |
|     |                                               | // ... |     |                              |     |
|     | }                                             |        |     |                              |     |
}
@Bean(name = “dependency1”)
public MyDependency myDependency1 {
|     | return new MyDependency(“Prima dipendenza”); |     |     |     |     |
| --- | -------------------------------------------- | --- | --- | --- | --- |
}
@Bean(name = “dependency2”)
public MyDependency myDependency2 {
|     | return new MyDependency(“Seconda dipendenza”); |     |     |     |     |
| --- | ---------------------------------------------- | --- | --- | --- | --- |
}
| DI e IoC in Spring |     |     |     | 19  | Luca Mainetti |
| ------------------ | --- | --- | --- | --- | ------------- |

Annotazione @Primary
@Controller
public class MyController {
|     | public MyController(MyDependency myDependency) { |        |     |     |
| --- | ------------------------------------------------ | ------ | --- | --- |
|     |                                                  | // ... |     |     |
|     | }                                                |        |     |     |
}
@Bean
public MyDependency myDependency1 {
|     | return new MyDependency(“Prima dipendenza”); |     |     |     |
| --- | -------------------------------------------- | --- | --- | --- |
}
@Primary
@Bean
public MyDependency myDependency2 {
|     | return new MyDependency(“Seconda dipendenza”); |     |     |     |
| --- | ---------------------------------------------- | --- | --- | --- |
}
| DI e IoC in Spring |     |     | 20  | Luca Mainetti |
| ------------------ | --- | --- | --- | ------------- |

Autowiring per nome
! Esiste un ultimo approccio applicabile nel caso di ambiguità
in fase di dependency injection
! In modo simile a @Qualifier ci si affida ai nomi
! Dato il bean myDependency2 — nome del metodo che
istanzia l’oggetto — abbiamo la possibilità di referenziare
questa dipendenza utilizzando lo stesso nome per il
parametro del costruttore nella classe consumer
! Se ci sono più istanze dello stesso tipo, il framework utilizza
quella dichiarata con lo stesso nome
public MyController(MyDependency myDependency2){...}
DI e IoC in Spring 21 Luca Mainetti

Un esempio completo
! Modifichiamo l’applicazione “ciao mondo” introducendo due
bean (“Citta” e “Cittadino”) e facendo salutare il cittadino
! Creiamo il bean “Citta” annotandolo come @Component
! Creiamo il bean “Cittadino” annotandolo come
@Component e attivando l’autowiring a livello di costruttore
per definire in quale citta abita il cittadino (@Autowired)
! Modifichiamo il main utilizzando l’application context per
ottenere un’istanza di cittadino
! La scansione automatica ottenuta dall’annotazione
@SpringBootApplication garantisce la registrazione
delle classi annotate come @Component presenti all’interno
del package (“Citta” e “Cittadino”)
DI e IoC in Spring 22 Luca Mainetti