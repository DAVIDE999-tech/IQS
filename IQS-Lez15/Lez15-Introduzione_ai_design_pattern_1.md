Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Introduzione ai design pattern (parte 1)
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Introdurre il concetto di pattern di design
! Comprendere il significato e l’uso dei pattern
! Comprendere come i pattern favoriscono il riuso del codice,
la soluzione elegante, efficiente, sintetica, standard e ben
documentata dei problemi
! Introdurre alcuni esempi iniziali di pattern
! Il testo di riferimento sui pattern
– Gamma, Helm, Johnson, Vlissides — Design patterns — Addison-
Wesley 2002
– Contiene una rassega dei pattern più ricorrenti e delle relazioni che li
legano
– Utilizza la notazione di progetto OMT (confluita in UML) e propone
esempi di codice in C++, ma la validità dei concetti non cambia
Introduzione ai design pattern (parte 1) 2 Luca Mainetti

Cos’è un pattern di design
! I progettisti esperti di sistemi ad oggetti (ma anche di altre
tecnologie) tendono ad adottare soluzioni consolidate, che
ben conoscono e che, in altre esperienze, hanno utilizzato
ed hanno funzionato
! I pattern consolidano l’esperienza dei progettisti in “modelli
di design” riusabili
! Poiché vogliono dare soluzioni semplici ed eleganti ai
problemi, spesso sono difficili da comprendere in prima
istanza poiché non corrispondono direttamente a come il
progettista avrebbe affrontato per la prima volta il problema
! Aiutano ad arrivare più velocemente alla soluzione poiché
– Presentano alternative differenti tra cui scegliere
– Favoriscono il riuso e la manutenibilità
– Migliorano la documentazione
Introduzione ai design pattern (parte 1) 3 Luca Mainetti

Cos’è un pattern di design (cont.)
! Possono essere definiti dei pattern orizzontali e dei pattern
verticali, cioè per sistemi specifici (ad esempio, sistemi
concorrenti) o per domini specifici (ad esempio, applicazioni
Web, interfacce grafiche)
! Definizione di Christopher Alexander (1977): “ogni pattern
descrive un problema che si ripete più e più volte nel nostro
ambiente, descrive poi il nucleo della soluzione del
problema, in modo tale che si possa usare la soluzione un
milione di volte, senza mai applicarla nella medesima
maniera”
! Benché Christopher Alexander si riferisse a pattern per la
progettazione architettonica, la validità è generale
Introduzione ai design pattern (parte 1) 4 Luca Mainetti

Un pattern di Christopher Alexander
! Nome: “Corridoio corto”
! Contesto: “… i corridoi lunghi e
inutili rappresentano le cose peggiori
dell’architettura moderna.”
! Problema: “Questa sezione
contiene la descrizione dettagliata
del problema dei lunghi corridoi,
rappresentati dalla deprimente
immagine di un lungo, stretto, diritto
corridoio con porte chiuse, simile a
quello rappresentato in foto.
Alexander parla dei problemi della
luce e del mobilio, citando studi
relativi all’ansia dei pazienti nei
corridoi ospedalieri. Secondo tali
studi, i corridoi più lunghi di 16/17
metri vengono percepiti come un
disagio.”
Introduzione ai design pattern (parte 1) 5 Luca Mainetti

Un pattern di Christopher Alexander (cont.)
! Soluzione: “Realizzare corridoi
brevi, rendendoli quanto più
possibile simili a stanze, con
tappeti o pavimenti in legno,
mobili, librerie e ariose finestre.
Prevedere dimensioni ampie e
usare sempre abbondante
illuminazione; i corridoi migliori
sono quelli che hanno finestre
lungo un’intera parete.”
Introduzione ai design pattern (parte 1) 6 Luca Mainetti

Struttura di un pattern
! Nome: serve per catalogarlo, per richiamare brevemente il
problema che risolve, per utilizzarlo nelle discussioni di
progetto
! Problema: descrive la situazione alla quale applicare il
pattern e le condizioni necessarie per l’applicazione
! Soluzione: è una descrizione astratta della soluzione di
progettazione (oggetti, classi, responsabilità, associazioni,
collaborazioni)
! Conseguenze: sono i risultati ed i vincoli che si hanno
applicando il pattern (costi/benefici, vincoli temporali, vincoli
sul linguaggio di sviluppo, caratteristiche di
estendibilità/flessibilità/portabilità)
Introduzione ai design pattern (parte 1) 7 Luca Mainetti

Un primo esempio di pattern: iterator
! Come si usa un iteratore in Java su una lista concatenata
ListIterator iterator = list.listIterator();
while (iterator.hasNext())
{
Object current = iterator.next();
…
}
! Un approccio tradizionale (svantaggioso) per la lista
Link currentLink = list.head; ! Espone al programmatore i
while (currentLink != null) collegamenti interni della lista
{ (non incapsula
Object current = currentLink.Data; l’implementazione)
currentLink = currentLink.next;
! E’ quindi facile
…
“ingarbugliare” i collegamenti
}
della lista
Introduzione ai design pattern (parte 1) 8 Luca Mainetti

Un primo esempio di pattern: iterator (cont.)
! Come alternativa all’iterator, sarebbe possibile realizzare la
lista con un cursore. Lo stato della lista è dato dell’insieme
degli elementi memorizzati e dalla posizione del cursore
! L’interfaccia della lista può essere la seguente
Object get() //restituisce l’elemento su cui è il cursore
void set(Object x) //l’elemento sui cui è il cursore diviene x
Object remove() //elimina l’elemento su cui è il cursore
void insert(Object x) //inserisce x prima del cursore
void reset() //riporta il cursore all’inizio della lista
void next() //fa avanzare il cursore di una posizione
boolean hasNext() //verifica se il cursore può avanzare
1 2 3 4 5 6 … n-1 n
Introduzione ai design pattern (parte 1) 9 Luca Mainetti

Un primo esempio di pattern: iterator (cont.)
! Ecco come scandire tutti gli elementi della lista
for (list.reset(); list.hasNext(); list.next())
{
Object current = list.get();
…
}
! Tale implementazione potrebbe sembrare vantaggiosa perché
– I collegamenti non sono esposti al programmatore
– Non è richiesta una classe separata per l’iteratore
! Ma ci sono gravi limitazioni
– Essendoci un solo cursore non si possono implementare algoritmi che
confrontano elementi differenti nella medesima lista
– Se si stampa il contenuto della lista a scopo di debugging, si ha l’effetto
collaterale di spostare il cursore alla fine della lista
! Soluzione: il pattern iterator (valido non solo per vettori di dati: ad
esempio, InputStream è un iteratore di byte di un flusso di input)
Introduzione ai design pattern (parte 1) 10 Luca Mainetti

Un primo esempio di pattern: iterator (cont.)
! Contesto
– Un oggetto (che chiamiamo aggregato) contiene altri oggetti (che
chiamiamo elementi)
– I clienti (cioè i metodi che usano l’aggregato) devono accedere agli elementi
– L’aggregato non deve esporre la sua struttura interna
– Possono esistere più clienti che accedono simultaneamente
! Soluzione
– Definire una classe iteratore che recupera un elemento per volta
– Ciascun oggetto iteratore deve tenere traccia della posizione del successivo
elemento da recuperare
– Se esistono diverse varianti delle classi che rappresentano l’aggregato e
l’iteratore, è meglio se realizzano interfacce comuni. In questo modo il
cliente deve conoscere solamente le interfacce e non le classi concrete
Introduzione ai design pattern (parte 1) 11 Luca Mainetti

Un primo esempio di pattern: iterator (cont.)
Modello astratto del pattern iterator
«interfaccia»
Client
«interfaccia» Iterator
Aggregate
+next()
| +createIterator() |     | +isDone() |
| ----------------- | --- | --------- |
+currentItem()
«realizza»
«realizza»
| ConcreteAggregate                        |     | ConcreteIterator |
| ---------------------------------------- | --- | ---------------- |
| Introduzione ai design pattern (parte 1) | 12  | Luca Mainetti    |

Un primo esempio di pattern: iterator (cont.)
Modello concreto del pattern iterator per liste concatenate
«interfaccia»
| «interfaccia» | Client | ListIterator |
| ------------- | ------ | ------------ |
List
+next()
| +listIterator() |     | +isDone() |
| --------------- | --- | --------- |
+currentItem()
«realizza»
• ConcreteIterator può essere una classe
«realizza»
anonima che realizza l’interfaccia ListIterator
• isDone() è il contrario di hasNext()
• currentItem() è il valore restituito da next()
| LinkedList                               |     | ConcreteIterator |
| ---------------------------------------- | --- | ---------------- |
| Introduzione ai design pattern (parte 1) | 13  | Luca Mainetti    |

Esempio di Java Iterator
| Introduzione ai design pattern (parte 1) | 14  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Un secondo esempio di pattern: observer
! MVC (Model-View-Controller) viene spesso
utilizzato per chiarire cosa sia un pattern
V C
! E’ stato introdotto in Smalltalk per
modellare interfacce grafiche
M
! Ha tre tipi di oggetti
– Modello: ha la responsabilità di memorizzare i dati in una qualche
struttura (array, albero, documento, ecc.), ma non ha alcuna
caratteristica visiva in sé
– Vista: ha la responsabilità di presentare i dati (ad esempio, a video)
in un formato specifico per ogni tipologia di visualizzazione
– Controllore: ha la responsabilità di accettare e gestire l’interazione
con l’utente (elabora gli eventi di mouse e tastiera, contiene elementi
dell’interfaccia grafica come pulsanti e menu)
Introduzione ai design pattern (parte 1) 15 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
Qui sono mostrate tre
viste differenti della
medesima presentazione
(modello) powerpoint
Introduzione ai design pattern (parte 1) 16 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
! Vediamo come potrebbe essere descritta la collaborazione
tra gli oggetti di un’architettura MVC per il sistema di editing
di powerpoint
1. L’utente digita del testo in una diapositiva
2. Il controllore dice al modello di inserire il testo digitato
dall’utente
3. Il modello informa tutte le proprie viste della modifica
avvenuta al proprio interno
4. Tutte le viste si ridisegnano
5. Durante il disegno, ciascuna vista chiede al modello il testo
attuale
Introduzione ai design pattern (parte 1) 17 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
|     | Controller | Model | View |
| --- | ---------- | ----- | ---- |
InsertText
notify
repaint
getText
| Introduzione ai design pattern (parte 1) |     | 18  | Luca Mainetti |
| ---------------------------------------- | --- | --- | ------------- |

Un secondo esempio di pattern: observer (cont.)
! L’architettura MVC minimizza l’accoppiamento tra modello, le viste ed i
controllori per migliorare flessibilità e riuso
– Il modello non sa nulla delle viste, se non del fatto che devono essere
avvertite di tutte le modifiche
• Il modello sa di avere un certo numero di osservatori (le viste)
• Un osservatore è un oggetto che si dichiara interessato ai cambiamenti di stato
del modello
– Le viste non sanno nulla dei controllori
! Flessibilità e riuso
– E’ possibile avere presentazioni differenti dei medesimi dati (flessibilità)
– E’ semplice modificare il controllore di una vista, ad esempio, per inserire
dati multimediali (flessibilità)
– E’ possibile creare una nuova vista per un modello senza doverlo riscrivere
(riuso)
Introduzione ai design pattern (parte 1) 19 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
! In realtà MVC non è un pattern singolo, ma fa uso di vari
pattern
– Observer: per disaccoppiare due oggetti (modello e vista) in modo
che i cambiamenti di stato di uno abbiano effetto sull’altro senza
che l’oggetto modificato conosca i dettagli degli oggetti che da lui
dipendono
– Composite: per trattare un gruppo di oggetti come un oggetto
singolo (un’interfaccia grafica può contenere elementi strutturati,
quindi una vista può contenere delle sotto-viste)
– Strategy: per avere un algoritmo con varianti (una vista con più
controllori che possono anche cambiare a runtime, ad esempio per
implementare differenti strategie di risposta all’input utente.
Permette di modificare il modo in cui una vista reagisce all’input
utente senza modificare la sua rappresentazione)
Introduzione ai design pattern (parte 1) 20 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
! Contesto
– Un oggetto (che chiamiamo soggetto) è una sorgente di eventi (ad
esempio, “i miei dati sono cambiati”)
– Uno o più oggetti (che chiamiamo osservatori) vogliono essere
informati del verificarsi di tali eventi
! Soluzione
– Definire un’interfaccia per l’osservatore. Le classi degli osservatori
devono realizzare tale interfaccia
– Il soggetto gestisce un elenco dei propri osservatori
– La classe del soggetto fornisce metodi per associare osservatori
– Ogni volta che si verifica un evento, il soggetto ne dà notizia a tutti i
propri osservatori
Introduzione ai design pattern (parte 1) 21 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
Modello astratto del pattern observer
Subject «interfaccia»
Observer
+notify()
+attach()
«realizza»
ConcreteObserver
Sorgente di eventi
Introduzione ai design pattern (parte 1) 22 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
Modello concreto del pattern observer per un pulsante
JButton «interfaccia»
ActionListener
+actionPerformed()
+addActionListener()
«realizza»
ConcreteObserver
Sorgente di eventi
Introduzione ai design pattern (parte 1) 23 Luca Mainetti

Un secondo esempio di pattern: observer (cont.)
public interface ActionListener
{
//il parametro event contiene informazioni sull’evento
void actionPerformed(ActionEvent event);
}
//per definire l’azione sul pulsante helloButton
//si aggiunge un ascoltatore di eventi tramite una classe anonima
//che realizza l’interfaccia ActionListener
helloButton.addActionListener(new
ActionListener()
{
public void actionPerformed(ActionEvent event)
{
//azione corrispondente al pulsante
textField.setText(“Hello, World!”);
}
});
Introduzione ai design pattern (parte 1) 24 Luca Mainetti

Esempio di Java Observer
| Introduzione ai design pattern (parte 1) | 25  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Descrivere un pattern
! Questo è lo schema di classificazione e descrizione dei
pattern proposto nel testo di Gamma et al.
– Nome del pattern e classificazione (l’essenza del pattern)
– Intento (cosa fa e quale è il suo fondamento logico)
– Altri nomi del pattern
– Motivazione (uno scenario d’uso del pattern)
– Applicabilità (quali sono le situazioni in cui il pattern è applicabile)
– Struttura (modello grafico delle classi e collaborazioni del pattern)
– Partecipanti (classi ed oggetti che partecipano e relative
responsabilità)
– Collaborazioni (come le classi collaborano per rispettare le relative
responsabilità)
Introduzione ai design pattern (parte 1) 26 Luca Mainetti

Descrivere un pattern (cont.)
! (Cont.)
– Conseguenze (come il pattern raggiunge gli obiettivi preposti;
vantaggi e svantaggi ed effetti collaterali nell’uso; quali aspetti del
pattern possono essere modificati liberamente)
– Implementazione (suggerimenti e tecniche per l’implementazione;
problemi legati ad uno specifico linguaggio di programmazione per
la realizzazione del pattern)
– Codice d’esempio (frammenti di programmi che realizzano il
pattern)
– Usi conosciuti (esempi d’uso in sistemi reali)
– Pattern correlati (differenze con altri pattern; con quali altri pattern
dovrebbe essere utilizzato)
Introduzione ai design pattern (parte 1) 27 Luca Mainetti

Il catalogo di pattern
! Abstract Factory: fornisce un’interfaccia per la creazione di famiglie di
oggetti correlati o dipendenti senza specificare e conoscere le classi
concrete
! Adapter: converte l’interfaccia di una classe in un’altra interfaccia
richiesta dal client. L’adapter permette a classi diverse di collaborare
(cosa che non sarebbe possibile per via di interfacce incompatibili)
! Bridge: disaccoppia un’astrazione dalla sua implementazione in modo
che le due possano variare indipendentemente
! Builder: separa la costruzione di un oggetto complesso dalla sua
rappresentazione, così che lo stesso processo di costruzione possa
creare rappresentazioni differenti
! Chain of Responsibility: evita di accoppiare il mittente di una richiesta
con il suo destinatario dando la possibilità a più di un oggetto di gestire
la richiesta
Introduzione ai design pattern (parte 1) 28 Luca Mainetti

Il catalogo di pattern (cont.)
! Command: incapsula una richiesta in un oggetto, rendendo possibile
parametrizzare i client con diverse tipologie di richieste, con richieste
bufferizzate, con richieste registrate (log) e con richieste annullabili
(undo)
! Composite: raggruppa oggetti in strutture ad albero che rappresentano
gerarchie “parti-tutto”. I client possono trattare uniformemente oggetti
singoli e raggruppamenti di oggetti
! Decorator: aggiunge dinamicamente responsabilità ad un oggetto. E’
un’alternativa all’ereditarietà per estendere le funzionalità fornite
! Facade: fornisce un’interfaccia singola ad un insieme di interfacce di un
sottosistema. Definisce un’interfaccia di più alto livello che rende il
sistema più facile da utilizzare
! Factory Method: definisce un’interfaccia per creare un oggetto, ma
lascia decidere alle sottoclassi quale oggetto istanziare. Cioè permette
ad una classe di delegare la creazione di un oggetto alle sue sottoclassi
Introduzione ai design pattern (parte 1) 29 Luca Mainetti

Il catalogo di pattern (cont.)
! Flyweight: usa la condivisione per gestire efficacemente numerosi
oggetti a granularità fine
! Interpreter: dato un linguaggio, definisce una rappresentazione della
sua grammatica e del suo interprete (che usa la rappresentazione della
grammatica per interpretare le frasi)
! Iterator: fornisce un modo per accedere sequenzialmente agli elementi
di un oggetto aggregato, senza esporre la struttura dati
! Mediator: definisce un oggetto che incapsula le strategie di
collaborazione di un gruppo di oggetti. Favorisce un basso livello di
accoppiamento evitando che gli oggetti facciano riferimento l’un l’altro
esplicitamente, e permette di cambiare le strategie di collaborazione in
modo indipendente dagli oggetti che collaborano
! Memento: senza violare l’incapsulamento, coglie e rende esplicito lo
stato interno di un oggetto, così che si possa riportare l’oggetto stesso
allo stato originale in un secondo tempo
Introduzione ai design pattern (parte 1) 30 Luca Mainetti

Il catalogo di pattern (cont.)
! Observer: definisce una dipendenza uno-a-molti fra oggetti, in modo
che, quando un oggetto cambia stato, tutto gli oggetti che dipendono da
questo vengano notificati ed aggiornati automaticamente
! Prototype: specifica gli oggetti da creare utilizzando un’istanza
prototipale. La creazione dei nuovi oggetti avviene replicando questo
prototipo
! Proxy: fornisce un surrogato di un oggetto per controllare l’accesso ad
esso
! Singleton: fa in modo che una classe abbia una sola istanza e fornisce
un punto di accesso globale ad essa
! State: permette ad un oggetto di modificare il proprio comportamento
quando il suo stato interno cambia. Si ha l’impressione che l’oggetto
abbia cambiato classe
Introduzione ai design pattern (parte 1) 31 Luca Mainetti

Il catalogo di pattern (cont.)
! Strategy: definisce una famiglia di algoritmi, li incapsula e li rende tra
loro intercambiabili. Permette di variare gli algoritmi indipendentemente
dai client che li usano
! Template Method: definisce lo scheletro di un algoritmo in un metodo,
delegando alcuni passi alle sottoclassi, le quali possono ridefinire alcuni
passi dell’algoritmo, senza cambiarne la struttura complessiva
! Visitor: rappresenta un’operazione da svolgersi sugli elementi di una
struttura di oggetti. Permette di definire nuove operazioni senza
cambiare le classi degli elementi su cui opera
! I pattern più spesso ricorrenti nei progetti
– Abstract Factory, Adapter, Composite, Decorator, Factory Method,
Observer, Strategy, Template Method
– E’ difficile trovare un sistema ad oggetti che non usi almeno un paio
di questi pattern
Introduzione ai design pattern (parte 1) 32 Luca Mainetti

Organizzazione del catalogo dei pattern
! Poiché i pattern sono tanti, è utile darne un’organizzazione che
permetta di distinguerli e ricordarli più facilmente
! E’ possibile definire differenti tassonomie di pattern
– Per granularità e livello d’astrazione dei pattern
– Per gruppi di pattern tra loro logicamente correlati
– Per gruppi di pattern che vengono fisicamente utilizzati insieme
– Per scopo e raggio d’azione dei pattern
Introduzione ai design pattern (parte 1) 33 Luca Mainetti

Organizzazione del catalogo dei pattern (cont.)
! Scopo
– Creazionale: processo di creazione degli oggetti
– Strutturale: composizione di classi ed oggetti
– Comportamentale: collaborazioni e reciproche responsabilità di
classi ed oggetti
! Raggio d’azione: a cosa si applica il pattern (classi, oggetti)
– Class pattern creazionali: delega creazione oggetti alle sottoclassi
– Object pattern creazionali: delega creazione oggetti ad altri oggetti
– Class pattern strutturali: uso dell’ereditarietà per comporre le classi
– Object pattern strutturali: definizione di modi di raggruppare oggetti
– Class pattern comportamentali: uso ereditarietà per descrivere
algoritmi e flussi di controllo
– Object pattern comportamentali: definizione di collaborazioni tra
gruppi d’oggetti per attività che un solo oggetto non potrebbe fare
Introduzione ai design pattern (parte 1) 34 Luca Mainetti

Organizzazione del catalogo dei pattern (cont.)
Porzione della
Memento
Builder
figura 1.1 del
|     |     | salvataggio stato |     |     | testo Gamma  |
| --- | --- | ----------------- | --- | --- | ------------ |
iterazione
et al. con
creazione oggetti
| composti |          |     |     |     | alcune delle   |
| -------- | -------- | --- | --- | --- | -------------- |
|          | aggiunta |     |     |     | relazioni tra  |
Iterator
responsabilità
pattern
ad oggetti
Decorator
enumerazione
figli
definizione
| cambiamento    |     |              |     | regole    |     |
| -------------- | --- | ------------ | --- | --------- | --- |
| dell’involucro |     | condivisione |     | scansione |     |
oggetti
|     |     | composti | Composite |     |     |
| --- | --- | -------- | --------- | --- | --- |
aggiunta
Flyweight
operazioni Visitor
|     | condivisione | condivisione |     |     |     |
| --- | ------------ | ------------ | --- | --- | --- |
Strategy aggiunta
|     | strategie | simboli | Interpreter |     |     |
| --- | --------- | ------- | ----------- | --- | --- |
operazioni
terminali
| Introduzione ai design pattern (parte 1) |     |     | 35  |     | Luca Mainetti |
| ---------------------------------------- | --- | --- | --- | --- | ------------- |

La mappa dei pattern completa
| Introduzione ai design pattern (parte 1) | 36  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |