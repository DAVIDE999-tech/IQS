Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Introduzione ai design pattern (parte 4)
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Concludere lo studio di caso sull’editor di testi, al fine di
introdurre i seguenti pattern
– Command: per poter annullare le operazioni dell’utente (undo)
– Iterator: per accedere a strutture di oggetti
– Visitor: per avere un numero potenzialmente infinito di funzionalità
di analisi di un documento (controllo ortografico, sillabazione, ecc.)
senza avere impatto sulla struttura del documento
Introduzione ai design pattern (parte 4) 2 Luca Mainetti

Operazioni utente
! Lexi permette all’utente di eseguire varie operazioni (come aprire un
documento, salvarlo, cancellare testo, spostare testo, inserire immagini,
ecc.) utilizzando diversi percorsi d’interazione con l’interfaccia grafica
(menu, pulsanti, tastiera, mouse, ecc.)
! Non vogliamo congelare direttamente nelle interfacce utente queste
funzionalità poiché vogliamo avere
– Più interfacce utente per la stessa operazione
– Possibilità di far evolvere operazioni ed interfacce utente indipendentemente
! Vogliamo anche che Lexi supporti operazioni di “undo” e “redo” in modo
selettivo (ad esempio, una cancellazione di testo può essere annullata,
il salvataggio di un documento invece no)
! Non vogliamo inoltre che ci siano limiti alla sequenza temporale di
operazioni di undo/redo
Introduzione ai design pattern (parte 4) 3 Luca Mainetti

Operazioni utente (cont.)
! Concentriamoci su un menu a discesa
– Possiamo modellarlo come un glyph strutturato (contenete altri glyph, che
rappresentano le voci di menu)
– Ha la particolarità di reagire con operazioni sui glyph del documento in seguito alle
azioni del mouse (rilascio del pulsante sinistro del mouse)
! Supponiamo che le voci di menu siano rappresentate da istanze di una
sottoclasse di Glyph chiamata MenuItem. Potremmo definire una sottoclasse di
MenuItem per ogni possibile operazione utente e mettere la logica
dell’operazione nel codice dei metodi di tale classe
! Questa scelta non disaccoppia l’interfaccia utente dalle operazioni
– Non facilita il riuso del codice delle operazioni da altri glyph (altri menu o controlli
utente)
– Non permette di fare evolvere interfaccia e operazioni in modo indipendente
– Richiede un numero di classi pari circa a num_widgerts * num_operazioni
! Dovremmo riuscire a parametrizzare MenuItem con un oggetto che incapsula la
richiesta di operazione utente, che ne memorizza anche lo stato e
l’implementazione di operazioni di undo/redo
! Tale oggetto è detto command
Introduzione ai design pattern (parte 4) 4 Luca Mainetti

Operazioni utente (cont.)
! Definiamo una classe
astratta Command
che predispone
l’interfaccia Execute()
Command
per inviare le
+Execute()
richieste
Le sottoclassi di
!
Command
-save
PasteCommand FontCommand SaveCommand QuitCommand implementano le
| -buffer    | -newFont   | -buffer    |            | differenti richieste |
| ---------- | ---------- | ---------- | ---------- | -------------------- |
| +Execute() | +Execute() | +Execute() | +Execute() |                      |
! Alcune sottoclassi
possono delegare ad
| aggiunge il |     | visualizza la | if (il doc è modificato) { |     |
| ----------- | --- | ------------- | -------------------------- | --- |
applica newFont
| contenuto |     | finestra di dialogo |    save->Execute() |     |
| --------- | --- | ------------------- | ------------------ | --- |
altre parte
al testo selezionato
| nel buffer |     | per specificare  | }                      |                 |
| ---------- | --- | ---------------- | ---------------------- | --------------- |
|            |     | il nome del file | esci dall'applicazione | dell’esecuzione |
e salvarlo
! Altre possono
contenere tutta la
logica necessaria
| Introduzione ai design pattern (parte 4) |     |     | 5   | Luca Mainetti |
| ---------------------------------------- | --- | --- | --- | ------------- |

Operazioni utente (cont.)
|     |     |     | !   | MenuItem contiene un riferimento ad  |     |
| --- | --- | --- | --- | ------------------------------------ | --- |
un’istanza di Command che
incapsula la richiesta specifica
Glyph
|     |     |     | !   | Possiamo così associare ad ogni  |     |
| --- | --- | --- | --- | -------------------------------- | --- |
oggetto che rappresenta una voce di
menu la corretta operazione
richiesta dall’utente, cioè la corretta
-command
|     | MenuItem | Command |     | istanza della sottoclasse di  |     |
| --- | -------- | ------- | --- | ----------------------------- | --- |
Command
|     | +Clicked() | +Execute() |     |     |     |
| --- | ---------- | ---------- | --- | --- | --- |
Quando un utente selezione una
!
voce di menu, MenuItem invoca
l’operazione Execute() del suo
oggetto command per soddisfare la
command->Execute()
richiesta
|     |     |     | !   | Pulsanti ed altri widgets possono  |     |
| --- | --- | --- | --- | ---------------------------------- | --- |
operare allo stesso modo delle voci
di menu
| Introduzione ai design pattern (parte 4) |     |     | 6   |     | Luca Mainetti |
| ---------------------------------------- | --- | --- | --- | --- | ------------- |

Operazioni utente (cont.)
! Per supportare le operazioni di undo/redo, aggiungiamo l’operazione
Unexecute() all’interfaccia Command
– Unexecute() inverte l’effetto di una precedente Execute(), utilizzando le
informazioni di stato memorizzate dalla Execute()
– Ad esempio, per un FontCommand la Execute() avrà memorizzato la
porzione di testo selezionata ed i font originali
! Osserviamo che
– Non tutte le operazioni sono reversibili
– Se si effettua iterativamente un’operazione che non ha effetto per l’utente
(ad esempio, cambiare il font di una porzione di testo con il medesimo font
in uso), non ha senso permettere all’utente di effettuare lo stesso numero di
undo per tornare all’ultimo stato precedente significativo
! Al fine di stabilire esplicitamente se un comando può essere annullato
aggiungiamo l’operazione Reversible() all’interfaccia Command che
ritorna un valore booleano. Le sottoclassi di Command implementano
Reversible() con una logica che tiene conto dello stato di esecuzione
Introduzione ai design pattern (parte 4) 7 Luca Mainetti

Operazioni utente (cont.)
! Per consentire un numero
arbitrario di operazioni di
undo/redo manteniamo
memorizzata la “history dei
comandi” in una lista
precedenti attuale
! Ogni nodo della lista
corrisponde ad un comando (un
oggetto command) che è stato
eseguito o annullato
! Per annullare l’ultimo comando,
chiamiamo Unexecute() sul
attuale
Unexecute() command a sinistra della
posizione attuale
! Per eseguire nuovamente
l’ultimo comando, chiamiamo
Execute() sul command a destra
della posizione attuale
precedenti attuale successivi
Introduzione ai design pattern (parte 4) 8 Luca Mainetti

Il pattern Command
! I comandi di Lexi sono un esempio di applicazione del
pattern Command
! Il pattern Command incapsula una richiesta, definendo
un’interfaccia uniforme per l’invio di tipologie differenti di
richieste
! In questo modo i client non si devono occupare delle
differenze tra richieste e sono isolati dai dettagli
implementativi necessari per soddisfare le richieste
! Un command può delegare parte o tutta la richiesta ad altri
oggetti, favorento la modularità ed il riuso
! Supporta la history dei comandi con la possibilità di
funzionalità di undo e redo
Introduzione ai design pattern (parte 4) 9 Luca Mainetti

Esempio di Java Command
| Introduzione ai design pattern (parte 4) | 10  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Esempio di Java Memento
| Introduzione ai design pattern (parte 4) | 11  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Controllo ortografico e sillabazione
! Il problema che rimane da risolvere è l’analisi del testo di un documento
contenuto in Lexi per trovare eventuali errori di ortografia e inserire i
trattini di sillabazione al fine di ottimizzare la formattazione
! Anche in questo caso dobbiamo poter usare differenti algoritmi per
eseguire tali compiti e poter scegliere questi algoritmi a run time
! Inoltre vogliamo poter aggiungere in modo dinamico nuovi algoritmi di
controllo ortografico e sillabazione
! Diversamente dalla soluzione data per la formattazione, non vogliamo
inserire queste funzionalità nella struttura del documento (vedi
compositor), poiché controllo ortografico e sillabazione sono solo due
esemplari di analisi del documento. Altri esemplari in futuro potrebbero
essere aggiunti (ricerca, conteggio parole ecc.)
! Scomponiamo il problema in due sotto-problemi
– Accesso all’informazione contenuta nei glyph
– Analisi dell’informazione
Introduzione ai design pattern (parte 4) 12 Luca Mainetti

Attraversare la struttura dati
! Per implementare un meccanismo di attraversamento delle
struttura dati è necessario sapere come la struttura dati è
fisicamente codificata
! Ma la struttura dati potrebbe essere codificata nei glyph
come lista di puntatori, come array ecc.
! Inoltre dobbiamo avare la possibilità di attraversare la
struttura dati secondo strategie differenti (in ordine, in
preordine, in postordine)
! Infine potrebbero esserci più necessità di attraversamento
contemporanee, che non devono collidere tra di loro
Introduzione ai design pattern (parte 4) 13 Luca Mainetti

Attraversare la struttura dati (cont.)
! Poiché il glyph deve nascondere ai suoi client la struttura dati potremmo
pensare che una buona soluzione sia di aggiungere metodi di accesso e
attraversamento nelle classi Glyph
! Ad esempio, l’interfaccia Glyph potrebbe contenere le seguenti operazioni
void First (Traversal kind)
void Next()
bool IsDone()
Glyph* GetCurrent()
void Insert(Glyph*)
! Una generica funzionalità di analisi potrebbe quindi effettuare una visita in
preordine nel seguente modo
Glyph* g;
for (g->First(PREORDER); !g->IsDone(); g->Next()) {
Glyph* current = g->GetCurrent();
// business logic di analisi specifica
}
Introduzione ai design pattern (parte 4) 14 Luca Mainetti

Attraversare la struttura dati (cont.)
! Benché questa soluzione eviti ai client di Glyph di
implementare direttamente gli algoritmi di attraversamento,
questo approccio ha alcuni svantaggi
– Non è in grado di introdurre nuove modalità di attraversamento
senza aggiungere nuove operazioni
– Il meccanismo di attraversamento è difficilmente riusabile per
strutture differenti dal Glyph
– Non è possibile avere più attraversamenti contemporanei del Glyph
! La soluzione migliore consiste nell’incapsulare il concetto
che varia (cioè l’attraversamento) in un’altra classe
! Introduciamo quindi la classe Iterator
Introduzione ai design pattern (parte 4) 15 Luca Mainetti

Attraversare la struttura dati (cont.)
| Introduzione ai design pattern (parte 4) | 16  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Attraversare la struttura dati (cont.)
! E’ quindi possibile accedere a una struttura gerarchica di glyph senza
conoscerne la rappresentazione interna
Glyph* g;
Iterator<Glyph*>* i = g->CreateIterator();
for (i->First(); !i->IsDone(); i->Next()) {
Glyph* child = i->CurrentItem();
// operazioni sul figlio
}
! NullIterator è un iteratore che non esegue alcuna logica per i glyph foglia. Una
sottoclasse di Glyph che ha figli definisce l’implementazione corretta di
CreateIterator. Ad esempio se la sottoclasse Row di Glyph memorizza i figli in
una lista _children, l’implementazione di CreateIterator è
Iterator<Glyph*>* Row::CreateIterator() {
return new ListIterator<Glyph*>(_children);
}
Introduzione ai design pattern (parte 4) 17 Luca Mainetti

Il pattern Iterator
! Il pattern Iterator fornisce l’accesso e l’attraversamento di
strutture di oggetti
! E’ applicabile a strutture composite e a collezioni di oggetti
! Consente di aggiungere nuove modalità di attraversamento
senza la necessità di modificare gli oggetti che attraversa
! Poiché ogni iteratore memorizza il suo stato di
attraversamento, è possibile implementare attraversamenti
multipli e contemporanei
! Inoltre, il meccanismo di attraversamento non dipende dalla
tipologia di oggetti da attraversare (i Glyph in questo
esempio), ma può essere parametrizzato
Introduzione ai design pattern (parte 4) 18 Luca Mainetti

Esempio di Java Iterator
| Introduzione ai design pattern (parte 4) | 19  | Luca Mainetti |
| ---------------------------------------- | --- | ------------- |

Eseguire le azioni nell’attraversamento
! Sappiamo come attraversare la struttura di glyph; ora possiamo pensare a
come eseguire il controllo ortografico e la sillabazione
! In entrambi i casi dobbiamo accumulare informazione durante l’attraversamento
del documento poiché è necessario analizzare più glyph per applicare le regole
di correttezza ortografica e di sillabazione
! Chi si occupa dell’analisi? Se diamo la responsabilità alle classi Iterator
perdiamo in riusabilità del codice poiché analisi differenti potrebbero richiedere
la medesima tecnica di attraversamento
! Conviene mantenere separate attraversamento e analisi
! L’analisi deve conoscere la natura dei glyph, poiché, ad esempio, si applica il
controllo ortografico e la sillabazione a caratteri ma non a immagini
! Una possibile scelta sarebbe, allora, inserire le funzionalità di analisi nelle classi
Glyph, aggiungendo operazioni astratte di analisi che poi sono implementate
dalle singole tipologie di glyph
! Ma questo richiederebbe di modificare la gerarchia Glyph ogni qualvolta si
voglia aggiungere una nuova modalità di analisi
Introduzione ai design pattern (parte 4) 20 Luca Mainetti

Eseguire le azioni nell’attraversamento (cont.)
! Conviene incapsulare l’analisi in un oggetto separato
! Questo nuovo oggetto usa un iteratore per spostarsi nella struttura di
glyph, quindi esegue l’analisi accumulando informazione man mano che
visita i glyph
! Per distinguere la diversa natura dei glyph potremmo usare condizioni
come segue, ma aumenta la complessità e diminuisce l’evolvibilità
void SpellingChecker::Check(Glyph* glyph) {
Character* c;
Row* r;
Image* i;
if (c = dynamic_cast<Character*>(glyph)) {
// analizza il carattere
} else if (r = dynamic_cast<Row*>(glyph)) {
// analizza i figli di r
} else if (i = dynamic_cast<Image*>(glyph)) {
// non fare nulla
}
}
Introduzione ai design pattern (parte 4) 21 Luca Mainetti

Eseguire le azioni nell’attraversamento (cont.)
! Se invece aggiungessimo in Glyph la seguente operazione astratta
void CheckMe(SpellingChecker&)
! Che ogni sottoclasse di Glyph implementa nel seguente modo
void GlyphSubclass::CheckMe(SpellingChecker&) {
cheker.CheckGlyphBublcass(this);
}
! Dove a GlyphSubclass deve essere sostituito il nome dalla
sottoclasse concreta di Gyph considerata. Ad esempio
Class SpellingCheker {
public:
SpellingCheker();
virtual void CheckCharacter(Character*);
virtual void CheckRow(Row*);
virtual void CheckImage(Image*);
…
private:
char _currentWord[MAX_WORD_SIZE]; // accumula caratteri
…
}
Introduzione ai design pattern (parte 4) 22 Luca Mainetti

Eseguire le azioni nell’attraversamento (cont.)
! Ora mettiamo tutto insieme e attraversiamo la struttura di glyph invocando
CheckMe su ogni glyph passando come argomento il correttore ortografico
SpellingChecker spellingChecker;
Composition* c;
Glyph* g;
PreorderIterator i(c);
for (i.First(); !i.IsDone(); i.Next()) {
g = i.CurrentItem();
g->CheckMe(spellingChecker);
}
iteratore
1
barre
analizzatore
scorrimento
“a_”
2
composition
3
4 colonna
5 riga riga
6 7
a _
Introduzione ai design pattern (parte 4) 23 Luca Mainetti

Il pattern Visitor
! Il pattern Visitor cattura la
tecnica che richiede un
numero indefinito di analisi su
una struttura di oggetti
! Nuove strategie di analisi
possono essere aggiunte
senza modificare gli oggetti
analizzati
! Il pattern Visitor può essere
applicato non solo a strutture
ad albero, ma anche a insiemi,
liste ecc.
! Non è necessario che le classi
visitate abbiamo una super-
classe comune
Introduzione ai design pattern (parte 4) 24 Luca Mainetti

Esempio di Java Visitor
Introduzione ai design pattern (parte 4) 25 Luca Mainetti