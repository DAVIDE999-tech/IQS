Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Introduzione ai design pattern (parte 2)
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Concludere la descrizione generale del concetto di pattern
! Presentare uno studio di caso (un editor di testi) risolto con l’uso di
pattern, che ci consente di introdurre in modo graduale i seguenti
pattern, assai ricorrenti nei sistemi OO
– Composite: per rappresentare la struttura fisica dei documenti
– Strategy: per avere diversi algoritmi di formattazione
– Decorator: per decorare l’interfaccia utente (scrollbar, toolbar, ecc.)
– Abstract factory: per avere differenti modelli di look-and-feel
– Bridge: per supportare differenti sistemi di window
– Command: per poter annullare le operazioni dell’utente (undo)
– Iterator: per accedere a strutture di oggetti
– Visitor: per avere un numero potenzialmente infinito di funzionalità di analisi
di un documento (controllo ortografico, sillabazione, ecc.) senza avere
impatto sulla struttura del documento
Introduzione ai design pattern (parte 2) 2 Luca Mainetti

Per cosa sono utili i pattern
! Utili per trovare gli oggetti dell’applicazione software
– E’ una delle attività più difficili della modellazione di sistemi a oggetti
– Affronteremo in questo corso alcune tecniche per la ricerca degli
oggetti
• Analisi dei periodi dei requisiti espressi in linguaggio naturale,
identificazioni di nomi e verbi e rappresentazione con classi ed
operazioni
• Uso di schede classe-responsabilità (CRC)
• Modellazione dei dati dell’applicazione con diagrammi E-R
– Fare un modello che rispecchi la realtà, spesso porta progetti poco
flessibili e difficilmente riusabili
– Ad esempio, un oggetto che rappresenta un processo o un algoritmo
non corrisponde ad un elemento reale, però abbiamo bisogno di tali
astrazioni (pattern Strategy) per ottenere un progetto flessibile
Introduzione ai design pattern (parte 2) 3 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per definire la granularità degli oggetti
– La granularità degli oggetti può variare molto: possono essere
rappresentati come oggetti dei semplici tipi di dati, oppure possono
essere rappresentate come oggetti delle intere applicazioni
– La dimensione degli oggetti ha effetto sulla flessibilità
dell’applicazione, sull’efficienza, sugli aspetti transazionali, ecc.
– Il pattern Flyweight, ad esempio, dice come rappresentare molti
oggetti di dimensioni molto ridotte, mentre il pattern Facade mostra
come rappresentare interi sottosistemi come oggetti
– Abstract Factory e Builder mostrano come definire oggetti che
hanno la sola responsabilità di creare altri oggetti
– Visitor e Command mostrano come definire oggetti che incapsulano
richieste ad altri oggetti
Introduzione ai design pattern (parte 2) 4 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per definire le interfacce degli oggetti
– Interfaccia: insieme di tutti i prototipi di operazioni di un oggetto
– Un oggetto implementa il tipo T se accetta tutte le richieste definite
nelle operazioni dell’interfaccia T
• Un oggetto può implementare più tipi tra loro diversi ed oggetti differenti
possono implementare lo stesso tipo
• L’associazione tra un oggetto che implementa un’operazione ed una
richiesta, può essere dinamica, cioè stabilita a tempo di esecuzione
(binding dinamico)
• E’ possibile sostituire dinamicamente gli oggetti che implementano la
medesima interfaccia (polimorfismo). In questo modo gli oggetti client
possono essere molto disaccoppiati dagli oggetti server
– I pattern mostrano come definire le interfacce e quante definirne (si
veda Memento, che usa un’interfaccia per salvare lo stato ed una
per ripristinarlo), oppure mostrano quali debbano essere le relazioni
tra interfacce (si veda Visitor, che deve tenere conto delle classi che
possono essere visitate)
Introduzione ai design pattern (parte 2) 5 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per definire le implementazioni degli oggetti
– I pattern mostrano esempi concreti, ben fatti, e ben documentati, di
come possano essere implementati gli oggetti applicativi, cioè di
come possano essere definite delle classi
– Il testo di Gamma et al. utilizza la notazione OMT (Object Modeling
Techinique), che è confluita in UML con alcune variazioni
• Classe
• Operazione
• Attributo
• Istanza
• Ereditarietà di classe
• Ereditarietà multipla
• Classe astratta
• Operazione astratta
• Ridefinizione di operazione (overriding)
Introduzione ai design pattern (parte 2) 6 Luca Mainetti

Un esempi di modelli OMT
| Introduzione ai design pattern (parte 2) | 7   | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Per cosa sono utili i pattern (cont.)
! Utili per distinguere tra classe e interfaccia
– Classe e interfaccia di un oggetto sono differenti: la classe definisce
l’implementazione, l’interfaccia definisce solamente le richieste che
possono essere fatte ad un oggetto
– In alcuni linguaggi (C++) la classe definisce implicitamente anche
l’interfaccia; in altri (Smalltalk), i due concetti sono maggiormente
disaccoppiati
– Ereditarietà di classe e ereditarietà d’interfaccia: la prima permette di
riusare struttura e codice, la seconda permette di usare un oggetto
al posto di un altro
– Molti linguaggio non distinguono tra le due cose (in C++ l’ereditarietà
di classe è ottenuta tramite ereditarietà privata, mentre quella di
interfaccia tramite ereditarietà pubblica da classi astratte)
– Molti pattern invece fanno uso dei due concetti in forma separata (ad
esempio, Command, Observer, State e Strategy sono implementati
tramite classi astratte che sono interfacce pure)
Introduzione ai design pattern (parte 2) 8 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per distinguere tra classe e interfaccia (cont.)
– Per migliorare il riuso conviene sempre sviluppare riferendosi ad
un’interfaccia e non ad un’implementazione
– Ad esempio, non conviene dichiarare variabili come istanze di
specifiche classi, ma è meglio utilizzare le interfacce, cioè classi
astratte
– Poiché però possono essere istanziate solamente le classi concrete,
prima o poi per qualche classe concreta bisogna pur passare. Il
messaggio è: “utilizzate i pattern”, in questo caso i pattern
creazionali (Abstract Factory, Builder, Factory Method, Prototype,
Singleton), che permettono di istanziare classi concrete
indirettamente e non in modo esplicito, cioè garantiscono che un
sistema sia scritto facendo riferimento alle interfacce
• i client rimangono inconsapevoli dei tipi specifici degli oggetti
• i client rimangono inconsapevoli della classe che implementa gli oggetti,
ma fanno riferimento solamente alle interfacce
Introduzione ai design pattern (parte 2) 9 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per ottenere codice riusabile
– Due modi per ottenere il riuso sono l’ereditarietà di classe (riuso
“white-box”) e la composizione (riuso “black-box”)
– Il problema legato all’ereditarietà è che viola il principio
dell’incapsulamento
• Alle sottoclassi viene mostrata parte della struttura della classe padre
• L’implementazione delle sottoclassi è legata alla classe padre
• Una modifica al padre richiede modifiche alle sottoclassi
– La composizione di oggetti è definita dinamicamente tramite oggetti
che acquisiscono riferimenti ad altri oggetti. Fa riferimento alle
interfacce (le interfacce devono essere ben definite e interoperabili)
– Per rendere più riusabile il codice è bene favorire la composizione
rispetto all’ereditarietà di classe
• L’ereditarietà dovrebbe essere limitata alle sole classi astratte, poiché
non forniscono l’implementazione
• Questo tipo di ereditarietà dovrebbe facilitare la creazione di nuovi
componenti che possono essere composti con quelli esistenti
Introduzione ai design pattern (parte 2) 10 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per agire per delega
– Con la delega si riesce a simulare l’ereditarietà tramite la composizione: il
delegante delega una richiesta al delegato (un po’ come una sottoclasse
passa la gestione di una richiesta al padre)
– Con la delega si ha il vantaggio che il comportamento viene definito in fase
di esecuzione e quindi facilmente modificato
– Il codice risulta però più difficile da scrivere e comprendere. I pattern
forniscono utili esempi e modelli da seguire (il pattern State, ad esempio,
delega ad un oggetto la rappresentazione dello stato)
Rectangle
Window +rectangle
-width
-heigh
+area()
+area()
return rectangle > area() return width * heigh
Introduzione ai design pattern (parte 2) 11 Luca Mainetti

Per cosa sono utili i pattern (cont.)
! Utili per progettare per il cambiamento
– I pattern permettono di progettare sistemi flessibili ai cambiamenti
– Alcune cause di riprogettazione e pattern che risolvono il problema
• Creazione di un oggetto specificando esplicitamente la classe (Abstract
Factory, Factory Method, Prototype)
• Dipendenza dalla piattaforma hw e sw (Abstract factory, Bridge)
• Dipendenza dalle rappresentazioni interne di un oggetto (Abstract
Factory, Bridge, Memento, Proxy)
• Dipendenza dagli algoritmi (Builder, Iterator, Strategy, Template Method,
Visitor)
• Accoppiamento stretto (Abstract Factory, Bridge, Chain of
Responsability, Command, Facade, Mediator, Observer)
• Estendere funzionalità tramite sottoclassi (Bridge, Chain of
Responsability, Composite, Decorator, Observer, Strategy)
• Impossibilità di modificare le classi, poiché non si possiede il codice o
poiché implicherebbe la modifica di molte sottoclassi (Adapter,
Decorator, Visitor)
Introduzione ai design pattern (parte 2) 12 Luca Mainetti

Scegliere un pattern di design
! Scegliere tra oltre 20 pattern può essere complesso
! Ecco alcune linee guida per la scelta
– Tenere presente come i pattern risolvono i problemi (trovare oggetti,
granularità, interfacce, riuso, ecc.)
– Leggere il paragrafo degli intenti dei pattern
– Analizzare il modo in cui i pattern sono correlati (figura 1.1 del testo)
– Studiare e confrontare i pattern con scopo simile (creazionali,
strutturali, comportamentali)
– Esaminare le specifiche ragioni riprogettazione e confrontarle con le
cause esposte in precedenza
– Analizzare gli elementi del progetto che devono essere modificabili
(l’idea è quella di incapsulare ciò che è modificabile)
Introduzione ai design pattern (parte 2) 13 Luca Mainetti

Usare un pattern di design
! Quando un pattern è stato scelto, deve essere poi usato
! Ecco alcune linee guida per l’uso
– Leggere il pattern per ricavarne un’idea sommaria, facendo
attenzione alle conseguenze ad all’applicabilità
– Analizzare in profondità i paragrafi “struttura”, “partecipanti”,
“collaborazioni”
– Studiare il paragrafo “codice d’esempio”
– Scegliere nomi del particolare dominio applicativo per i partecipanti
al pattern
– Definire le classi (interfacce, ereditarietà, attributi)
– Scegliere nomi del particolare dominio applicativo per le operazioni
– Implementare le operazioni nel rispetto delle collaborazioni e delle
responsabilità definite dal pattern
Introduzione ai design pattern (parte 2) 14 Luca Mainetti

Quello che si vuole progettare
| Introduzione ai design pattern (parte 2) | 15  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Problematiche di progettazione
! Nello studio di caso vengono esposte sette problematiche di
progettazione
– Struttura del documento: influenza tutte le operazioni di visualizzazione,
elaborazione, analisi
– Formattazione: come l’editor suddivide il testo e la grafica in righe e
colonne, quali sono gli oggetti responsabili della formattazione
– Decorazioni dell’interfaccia: è importante poter aggiungere/sostituire
dinamicamente decorazioni all’interfaccia
– Forme di look-and-feel: l’editor deve essere adattato dinamicamente ai
differenti standard di presentazione (Motif, Linux, Windows, ecc.)
– Window system: i window system sono legati agli standard di look-and-feel,
poiché li implementano. L’editor deve essere indipendente dai sistemi di
window
– Operazioni utente: fornire un meccanismo uniforme per accedere alle
diverse funzionalità da menu, pulsanti, barre, e sapere annullare operazioni
– Controllo ortografico e sillabazione: come rendere disponibili operazioni
specifiche e come minimizzare le modifiche alle classi per introdurne di
nuove in modo dinamico
Introduzione ai design pattern (parte 2) 16 Luca Mainetti

Struttura del documento
! Rappresentazione interna
– Capacità di gestire la struttura fisica, cioè la disposizione del testo in linee,
colonne, tabelle, ecc.
– Possibilità di generare la rappresentazione visuale del documento
– Corrispondenza tra elementi sullo schermo e loro rappresentazione interna
! Vincoli
– Considerare testo e grafica in modo uniforme; le stesse operazioni devono
essere applicate sia a testo che a grafica (es: allinea a destra, al centro, a
sinistra)
– Non distinguere nella rappresentazione interna tra elementi singoli ed
elementi composti. Trattarli in modo uniforme. Consentire di elaborare
documenti di complessità arbitraria
– Poter comunque distinguere la natura degli elementi nelle operazioni. Non
ha senso ad esempio applicare la sillabazione o il controllo ortografico ad
un’immagine
Introduzione ai design pattern (parte 2) 17 Luca Mainetti

Struttura del documento (cont.)
! Rappresentiamo la struttura fisica del documento tramite composizione
ricorsiva
! Ogni elemento è trattato come oggetto: inseriamo un oggetto per ogni
elemento fisico (carattere, immagine) e anche un oggetto per ogni
elemento strutturale (colonna, riga)
! La struttura ricorsiva permette di aggiungere nuovi tipi di elementi e di
trattare in modo uniforme testo e grafica
! Gli oggetti devono però avere interfacce compatibili
colonna
[composito]
A b
riga riga
[composito] [composito]
A b
Introduzione ai design pattern (parte 2) 18 Luca Mainetti

Struttura del documento (cont.)
La classe Glyph (dal greco glyphé, intaglio, scultura, solco,
!
scannellatura) rappresenta un generico oggetto e la gerarchia dei sotto-
oggetti
! I Glyph hanno le seguenti tre responsabilità
| –   | Sanno come disegnarsi (Draw)                              |     |     |     |     |
| --- | --------------------------------------------------------- | --- | --- | --- | --- |
| –   | Sanno quale è lo spazio che occupano (Bounds, Intersects) |     |     |     |     |
– Sanno chi sono il padre ed i figli (Child, Parent, Insert, Remove)
*
Glyph
+Draw(in Window)
+Intersects(in Point)
+Insert(in Glyph, in int)
|     | Character | Rectangle | Polygon | Row |     |
| --- | --------- | --------- | ------- | --- | --- |
-char c
1
+Draw(in Window w) +Draw(in ...) +Draw(in ...) +Draw(in Window w)
+Intersects(in Point p)
|     | +Intersects(in Point p) | +Intersects(in ...) | +Intersects(in ...) |     |     |
| --- | ----------------------- | ------------------- | ------------------- | --- | --- |
+Insert(in Glyph g, in int i)
| Introduzione ai design pattern (parte 2) |     |     | 19  |     | Luca Mainetti |
| ---------------------------------------- | --- | --- | --- | --- | ------------- |

Struttura del documento (cont.)
! Interfaccia base di un Glyph (come è possibile notare è
composta solamente da operazioni virtuali; per semplicità
sono omesse operazioni sul trattamento di font, colori, ecc.)
– Responsabilità sull’aspetto
• virtual void Draw(Window*)
• virtual void Bounds(Rct&) //area occupata da un glyph
– Responsabilità sulle intersezioni
• virtual bool Intersects(const Point&)
– Responsabilità sulla struttura
• virtual void Insert(Glyph*, int)
• virtual void Remove(Glyph*)
• virtual Glyph* Child(int)
• virtual Glyph* Parent()
Introduzione ai design pattern (parte 2) 20 Luca Mainetti

Struttura del documento (cont.)
! Le sottoclassi di Glyph ridefiniscono Draw passando un
riferimento a Window per ridisegnarsi nella finestra. La
classe Window definisce le operazioni per disegnare testo e
figure in una finestra video. Si agisce per delega
– void Rectangle::Draw (Window* w) {
w->DrawRect(_x0, _y0, _x1, _y1);
}
Dove DrawRect è l’operazione di Window che disegna il rettangolo
! Un Glyph deve sapere quale è l’area che occupa per
potersi disegnare (ad esempio, per poter disporre i suoi
figli). Bounds restituisce l’area rettangolare occupata
occupata. Le sottoclassi di Glyph ridefiniscono Bounds in
modo da restituire la più piccola area in cui essere
disegnate
Introduzione ai design pattern (parte 2) 21 Luca Mainetti

Struttura del documento (cont.)
! Per sapere a quale oggetto deve essere riferita l’interazione utente (ad
esempio il click del mouse) si usa l’operazione Intersects che permette
di stabilire se un punto p è all’interno o all’esterno di un glyph semplice
o aggregato
– Le sottoclassi di Glyph ridefiniscono Intersects
• Per Row la specifica è “per tutti i c in children, if c>Intersects(p) ritorna vero
• Per Character la specifica è “if il carattere passa per p ritorna vero”
! L’operazione Child ritorna il riferimento al figlio individuato dall’indice. Le
operazioni Child, Parent, Insert, Remove offrono un’interfaccia comune
per l’accesso ai glyph semplici e strutturati e per l’aggiunta e la
rimozione di elementi
– Poiché Glyph e Row possono avere figli, dovrebbero usare Child e non
accedere direttamente alla struttura dati dei figli. In questo modo, altre
operazioni come Draw, che itera sui vari figli per disegnarli, non devono
essere modificate a fronte di variazioni nella struttura dati che memorizza i
figli stessi
Introduzione ai design pattern (parte 2) 22 Luca Mainetti

Il pattern Composite
! Il pattern composite permette di rappresentare in modo
efficiente una struttura gerarchica ricorsiva
! Un modo per comprendere gradualmente i pattern può
essere quello di analizzarli man mano che li incontriamo
nello studio di caso
! Vediamo quindi in dettaglio il pattern Composite facendo
uso del testo di riferimento
! Analizziamo anche un’implementazione in Java del pattern
Composite
Introduzione ai design pattern (parte 2) 23 Luca Mainetti

Esempio di Java Composite
| Introduzione ai design pattern (parte 2) | 24  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Formattazione del documento
! In precedenza abbiamo visto come rappresentare una struttura fisica di
un documento
! Ora dobbiamo vedere come costruire una struttura che corrisponde ad
un documento formattato, cioè suddiviso in righe secondo una
particolare politica visuale (ci limitiamo alla suddivisione in righe per
semplicità, ma il discorso vale anche per formattazioni più complesse)
! Rappresentazione (contenuto) e formattazione sono due aspetti distinti
ed è bene che rimangano separati
– Per applicare più politiche di formattazione ad una stessa struttura
– Perché si possono ideare algoritmi di formattazione differenti per qualità e
velocità di esecuzione, così da poter scegliere il miglio compromesso tra
qualità di formattazione e velocità di applicazione della stessa (WYSIWYG)
– Perché si dovrebbe poter aggiungere una nuova sottoclasse di Glyph senza
modificare l’algoritmo di formattazione e, viceversa, l’aggiunta di un nuovo
algoritmo di formattazione non dovrebbe richiedere modifiche alle
sottoclassi di Glyph
Introduzione ai design pattern (parte 2) 25 Luca Mainetti

Formattazione del documento (cont.)
• Compositor è una classe di oggetti che
possono incapsulare un algoritmo di
Glyph
formattazione
+Draw(in Window) • I glyph che possono essere formattati
* +Intersects(in Point)
+Insert(in Glyph, in int) sono figli di una particolare sottoclasse
di Glyph chiamata Composition
1 -compositor
Compositor
Composition
-children 1 1
+Compose()
+Insert(in Glyph g, in int i)
+SetCompose()
-composition
ArrayCompositor TeXCompositor SimpleCompositor
Glyph::Insert(g, i)
compositor.Compose()
+Compose() +Compose() +Compose()
Introduzione ai design pattern (parte 2) 26 Luca Mainetti

Formattazione del documento (cont.)
! E’ stata aggiunta una gerarchia di classi (Compositor) che
incapsulano l’algoritmo di formattazione, con interfaccia
– void SetComposition (Composition*)
• Dice quali Glyph devono essere formattati, cioè i figli di una particolare
sottocalsse di Glyph detta Composition
– virtual void Compose()
• dice quando la formattazione deve essere applicata
! Al momento della creazione un’istanza di Composition riceve un
riferimento ad un’istanza di Compositor che viene utilizzato da
Compose() per richiedere la formattazione dei glyph che fanno parte
della composition
! Per applicare la formattazione il Compositor itera attraverso i figli della
sua Composition ed inserisce i glyph di classe row e column sulla base
dell’algoritmo di formattazione (suddivisione in righe e colonne)
Introduzione ai design pattern (parte 2) 27 Luca Mainetti

Formattazione del documento (cont.)
Composition
Compositor
colonna
riga riga
A b
! Gli ovali colorati sono quelli corrispondono ai glyph generati
dall’algoritmo di formattazione
! Inizialmente, un oggetto Composition non formattato contiene i soli
glyph che corrispondono alla struttura fisica del documento
Introduzione ai design pattern (parte 2) 28 Luca Mainetti

Il pattern Strategy
! Ciascuna sottoclasse di Compositor può implementare un
algoritmo differente di formattazione
– Formattazione semplice
– Formattazione che cerca di bilanciare il “colore” della pagina,
ripartendo testo e spazi bianchi in modo uniforme
– Formattazione per le figure
! L’incapsulamento di un algoritmo in un oggetto è l’intento
del pattern Strategy
– Gli aspetti chiave del pattern Strategy sono gli oggetti Strategy che
contengono gli algoritmi (i Compositor in Lexi) ed il contesto in cui gli
algoritmi devono operare (le Composition in Lexi)
– Le interfacce delle strategie e del contesto devono essere a tal
punto generiche da permettere di aggiungere nuovi algoritmi senza
richiedere modifiche strutturali
Introduzione ai design pattern (parte 2) 29 Luca Mainetti

Esempio di Java Strategy
| Introduzione ai design pattern (parte 2) | 30  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |