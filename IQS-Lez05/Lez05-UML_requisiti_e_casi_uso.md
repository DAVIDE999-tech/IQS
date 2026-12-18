Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Introduzione a UML. Requisiti e casi d’uso
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Introdurre il linguaggio UML per la specifica di sistemi
software
! Comprendere come utilizzare UML nell’ambito del corso di
Ingegneria del Software
! Presentare il primo insieme di primitive UML: i casi d’uso
per la specifica dei requisiti
! Apprendere alcune tecniche per estrarre i requisiti
funzionali e non funzionali con casi d’uso / user story
Requisiti e casi d’uso 2 Luca Mainetti

Introduzione a UML
! UML è una notazione semi-formale grafica per la specifica
di sistemi software, tipicamente (ma non solo) orientati agli
oggetti
! E’ una famiglia di notazioni grafiche che si basano su un
unico meta-modello
! E’ controllato e promosso da OMG (Object Management
Group – www.omg.org)
! E’ comparso nel 1997
! E’ attualmente alla versione 2
! Principali autori: Rumbaugh, Booch, Jacobson
Requisiti e casi d’uso 3 Luca Mainetti

Introduzione a UML (cont.)
! UML è un linguaggio visuale, cioè è composto da
– Un insieme di simboli grafici (notazione) che permettono di
rappresentare artefatti software
– Un insieme di regole che dicono come combinare i simboli grafici in
modo da ottenere modelli validi
• Sintassi astratta: è la specifica del meta-modello cioè degli elementi
della notazione. Può essere data in linguaggio naturale oppure con un
sottinsieme di UML (MOF – Meta Object Facility)
• Regole sintattiche: sono vincoli espressi sul meta-modello utilizzati per
verificare che i modelli si attengano alle regole UML e che siano ben
formati. In UML si usa OCL (Object Constraint Language)
• Semantica: significato dei costrutti. Espressa in linguaggio naturale
! La notazione UML
– Noi illustreremo la notazione con esempi e ne daremo la semantica
in linguaggio naturale
Requisiti e casi d’uso 4 Luca Mainetti

I modi di usare UML
! UML come abbozzo (sketch): si usa “carta e matita”
– Forward engineering: supporto alla progettazione, alla presa di
decisioni, alla condivisione di idee, alla discussione
– Reverse engineering: comprendere come funziona un sistema
! UML come progetto dettagliato (blueprint): si usano editor
sofisticati e strumenti CASE
– Forward engineering: fornire una specifica completa di ciò che deve
essere implementato
– Reverse engineering: documentare un sistema esistente
! UML come linguaggio di programmazione
– MDA – Model Driven Architecture
– Executable UML
Requisiti e casi d’uso 5 Luca Mainetti

Diagrammi UML
! Con UML si possono dare viste
Classi
distinte di un sistema software
Componenti
facendo uso di diagrammi differenti
Struttura
| –   | Vista statica: diagramma delle classi |     |     | composita |
| --- | ------------------------------------- | --- | --- | --------- |
Strutturale Deployment
| –   | Vista dei casi d’uso: diagramma dei  |     |     |         |
| --- | ------------------------------------ | --- | --- | ------- |
|     | casi d’uso                           |     |     | Oggetti |
| –   | Vista di implementazione:            |     |     | Package |
diagramma dei componenti,
Diagramma
diagramma di rilascio (deployment)
Attività
| –   | Vista della macchina a stati:  |     |     |     |
| --- | ------------------------------ | --- | --- | --- |
diagramma degli stati
Casi d’uso
| –   | Vista delle attività: diagramma di  |     |           |             |
| --- | ----------------------------------- | --- | --------- | ----------- |
|     | attività                            |     | Comporta- | Macchina a  |
|     |                                     |     | mentale   | stati       |
| –   | Vista di interazione: diagramma di  |     |           |             |
Sequenza
sequenza, diagramma di
collaborazione
Comunica-
zione
| –   | Vista di organizzazione del modello:  |     |     |     |
| --- | ------------------------------------- | --- | --- | --- |
Interazione
diagramma delle classi (package) Interazione
generale
Temporizza-
zione
| Requisiti e casi d’uso |     | 6   |     | Luca Mainetti |
| ---------------------- | --- | --- | --- | ------------- |

Diagrammi UML (cont.)
! Poiché una specifica UML di un sistema è caratterizzata da
vari diagrammi, si utilizza il concetto di package per
organizzare gli elementi del modello
! Un package è un contenitore di elementi, di altri package o
di entrambi
! Estensione di UML
– UML ha un meccanismo di estensione (personalizzazione del meta-
modello) basato su concetto di profilo
• Stereotipo
• Vincolo
• Tagged value (coppia attributo valore)
– I profili vengono utilizzati per creare nuovi linguaggi a partire da UML
• Ad esempio, WAE (Web Application Extension) è un profilo UML per la
progettazione di applicazioni web
Requisiti e casi d’uso 7 Luca Mainetti

Come utilizzare UML
! Raccolta dei requisiti
– Linguaggio naturale
• Suddivisione tra requisiti funzionali e non funzionali
– Casi d’uso di alto livello (goal)
! Analisi e specifica dei requisiti
– Casi d’uso dettagliati
– Diagrammi di sequenza, di attività, di collaborazione di alto livello
! Progettazione
– Diagrammi delle classi
– Diagrammi di sequenza, di attività, di collaborazione dettagliati
– Diagrammi di stato
– Diagrammi fisici (architettura)
Requisiti e casi d’uso 8 Luca Mainetti

Editor UML (open source)
Name Platform / OS Software license Programming language used
| ArgoUML           | Cross-platform (Java) | EPL            | Java, C++ (as module) |
| ----------------- | --------------------- | -------------- | --------------------- |
|                   | Cross-platform (Java) |                | Java                  |
| ATL               |                       | EPL            |                       |
| crystal-facet-uml | Windows, Linux        | Apache License | C                     |
|                   | Cross-platform (GTK+) | GPL            | C                     |
Dia
Diagrams.netpreviouslyDraw.io[9] Windows, Linux, macOS, Chrome Free, Apache v2 Javascript, Java
| EclipseUML2 Tools[13] | Cross-platform (Java)       | EPL[15]                                                     | Java     |
| --------------------- | --------------------------- | ----------------------------------------------------------- | -------- |
| JetUML                | Cross-platform (Java)       | GPL                                                         | Java     |
|                       | Windows, Linux, macOS       | Core tool:GPL, Extensions:Apache License,[24]Commercial[25] |          |
| Modelio               |                             |                                                             | Java[26] |
| NClass                | Windows, macOS, Linux, Unix | GPL[29]                                                     | C#[30]   |
| NetBeans[31]          | Windows, macOS, Linux, Unix | CDDLorGPL2                                                  |          |
Java
| Open ModelSphere | Cross-platform (Java)        | GPL | Java     |
| ---------------- | ---------------------------- | --- | -------- |
|                  | Windows, Linux, macOS (Java) |     | Java     |
| Papyrus          |                              | EPL |          |
| PlantUML         | Cross-platform (Java)        | GPL | Java     |
|                  | Unix-like; Windows           | GPL | C++, KDE |
Umbrello UML Modeller
| UML Designer | Windows, macOS, Linux | EPL | Java,Sirius |
| ------------ | --------------------- | --- | ----------- |
|              | Windows, macOS, Linux | GPL | Java        |
UMLet
Umple Cross-platform; Java/Eclipse MIT License Java, PHP, JavaScript
|                        | Windows 7–10 |      | Delphi        |
| ---------------------- | ------------ | ---- | ------------- |
| WhiteStarUML           |              | GPL2 |               |
| Requisiti e casi d’uso |              | 9    | Luca Mainetti |

Editor UML (non open source)
Name Platform / OS Software license Programming language used
Astah Cross-platform (Java) Commercial. Free education edition, subscription model Java
BOUML Cross-platform Free from v7.0,Commercialstarting from v5.0 up to v6.12, GPL before v5.0[5] C++/Qt and Java ("plug-out")
Cacoo Windows 7+, Mac OS X Commercial, Free edition available HTML5
| CaseComplete    | Windows        | Commercial | C#      |
| --------------- | -------------- | ---------- | ------- |
| ConceptDraw PRO | Windows, macOS | Commercial | Unknown |
Creately Windows, Mac OS X Commercial, Free edition available HTML5
Enterprise Architect Windows (supports Linux and macOS installation) Commercial C++
Gliffy Chrome, Safari, Firefox, Internet Explorer 9+ Commercial, Free trial HTML5 and JavaScript
| JDeveloper | Cross-platform (Java) | Freeware | Java |
| ---------- | --------------------- | -------- | ---- |
Lucidchart Windows, macOS, Linux, Solaris Commercial / Free (educational) HTML5andJavaScript
MagicDraw Windows Vista SP2and later,OS X Mountain Lionand later, orLinux Commercial Java
| Microsoft Visio | Windows | Commercial | Unknown |
| --------------- | ------- | ---------- | ------- |
Microsoft Visual Studio Windows Community & Express editions: Registerware; Enterprise, Professional & Others C++, C#
| MyEclipse     | Windows, Linux | Commercial | Java    |
| ------------- | -------------- | ---------- | ------- |
| PowerDesigner | Windows        | Commercial | Unknown |
PragmaDev Studio Windows, Linux, OS X Free, Commercial Python, C, C++
| Prosa UML Modeller | Windows              | Commercial | C/C++   |
| ------------------ | -------------------- | ---------- | ------- |
| Rational Rose XDE  | Windows, Linux, Unix | IBM EULA   | Unknown |
Rational Software
| Architect | Windows, Linux | IBM EULA | Java/C++ |
| --------- | -------------- | -------- | -------- |
Rational Software
| Modeler                          | Windows, Linux | IBM EULA   | Unknown |
| -------------------------------- | -------------- | ---------- | ------- |
| Rational System ArchitectWindows |                | Commercial | Unknown |
Reactive Blocks Windows, macOS, Linux Commercial, Free Community Edition Java
| Rhapsody | Windows, Linux | Commercial | C, C++, Java, Ada |
| -------- | -------------- | ---------- | ----------------- |
Software Ideas Modeler Windows (.NET), Linux (Mono) Commercial, Freeware for non-commercial use C#
StarUML Windows, macOS, Linux Commercial, You can evaluate for free without time limit V5 Java
| Together               | Cross-platform (Java)       | Commercial | Java                        |
| ---------------------- | --------------------------- | ---------- | --------------------------- |
| UModel                 | Windows                     | Commercial | Java, C#, C++, Visual Basic |
| yEd                    | Windows, macOS, Linux, Unix | Free       | Java                        |
| Requisiti e casi d’uso |                             | 10         | Luca Mainetti               |

Casi d’uso
! I casi d’uso sono una tecnica per identificare i requisiti funzionali di un
sistema
! Sono una descrizione (narrativa) delle interazioni tra utenti e sistema
! Fanno uso di “tecniche basate sugli scenari”
! Uno scenario è di una sequenza di passi che “raccontano”
un’interazione rilevante tra utente e sistema
! Un esempio di scenario per un’applicazione di commercio elettronico
– “Il cliente naviga nel catalogo e aggiunge gli articoli desiderati in un carrello
della spesa. Quando il cliente desidera pagare, prima di concludere
l’acquisto deve scegliere la modalità di spedizione e fornire i dati della
propria carta di credito. Il sistema controlla se la carta di credito è valida e
conferma l’acquisto sia immediatamente che con un successivo messaggio
di posta elettronica”
Requisiti e casi d’uso 11 Luca Mainetti

Casi d’uso e scenari
! Il precedente scenario descrive un’interazione in cui tutte le cose vanno
bene
! Ma la carta di credito potrebbe essere non valida, oppure alcuni dati già
potrebbero essere stati memorizzati nel profilo del cliente
! Questo genera scenari separati, con modalità d’interazione simili
tuttavia differenti
! La somiglianza risiede nel fatto che i vari scenari hanno lo stesso
obiettivo dal punto di vista dell’utente: acquistare un prodotto
! Quindi, un caso d’uso è un insieme di scenari che hanno in comune lo
scopo finale dell’utente
! Questa affermazione ci permette di stabilire una relazione tra goal,
scenari, casi d’uso, scopi e motivazioni dell’utente
– I casi d’uso “derivano” dai goal: un’analisi goal-oriented è preliminare
all’identificazione dei casi d’uso
Requisiti e casi d’uso 12 Luca Mainetti

Gli “ingredienti” dei casi d’uso
! 1. Caso d’uso
! 2. Attori
– Ruoli di utenti che interagiscono con il sistema (es., utente generico,
utente registrato, amministratore)
– Gli attori possono essere anche essere sotto-sistemi (es., sotto-
sistema di spedizione della merce, sotto-sistema di fatturazione)
! 3. Relazioni tra attori e casi d’uso
– Un attore svolge (è interessato a) uno o più casi d’uso
– Un caso d’uso coinvolge uno o più attori
! La notazione UML per i casi d’uso è molto informale: esiste
una notazione grafica ma ciò che più importa è il contenuto
Requisiti e casi d’uso 13 Luca Mainetti

Contenuto di un caso d’uso
! Si una uno stile descrittivo, come una sequenza numerata
di passi, oppure una tabella a due colonne (utente/sistema)
! Si inizia dal caso d’uso principale di successo
! Si identifica l’attore principale, quello che solitamente dà il
via al caso d’uso e che persegue lo scopo
! Si identificano eventuali attori secondari
! Si specificano gli scenari alternativi come estensioni dello
scenario principale
Requisiti e casi d’uso 14 Luca Mainetti

Esempio di contenuto con sequenza di passi
Acquisto di un prodotto
1. Il cliente naviga nel catalogo e seleziona gli articoli da acquistare
2. Il cliente si avvia alla cassa (check-out)
3. Il cliente fornisce le informazioni relative alla spedizione (indirizzo, modalità di consegna)
4. Il sistema presenta un prospetto con il conto totale, comprese le spese di spedizione
5. Il cliente compila un modulo con le informazioni sulla carta di credito
6. Il sistema autorizza l’acquisto
7. Il sistema conferma immediatamente la vendita
8. Il sistema invia al cliente un’email di conferma
Estensioni:
3a: il cliente è abituale
! Il sistema visualizza le preferenze memorizzate riguardanti spedizione e pagamento
! Il cliente può accettare il default o ridefinire le preferenze, in questo caso ritorna al passo 6
6a: il sistema non autorizza l’acquisto con carta di credito
1. Il cliente può inserire nuovamente le informazioni e riprovare oppure cancellare l’acquisto
Requisiti e casi d’uso 15 Luca Mainetti

Linee guida per esprimere il contenuto
! Ogni passo del caso d’uso deve esprimere un’interazione tra utente e
sistema
! Si devono scegliere frasi semplici per esprimere l’interazione
! L’interazione deve riguardare l’intento dell’attore nel compiere il passo e
non caratteristiche tecniche: ad esempio, l’interazione non deve mai
esprimere condizioni sull’interfaccia utente
! Quando si definisce un’estensione a un caso d’uso, si deve scrivere la
condizione che determina il suo verificarsi
! Poi si procedere con la sequenza alternativa di passi, nella quale deve
essere indicato come e quando si rientra nella sequenza principale
! Ad ogni passo ci si deve chiedere cosa potrebbe andare storto e quindi
identificare subito le possibili estensioni
Requisiti e casi d’uso 16 Luca Mainetti

Linee guida per esprimere il contenuto (cont.)
! Se un passo è complicato, può essere sviluppato con un
caso d’uso a parte. Il primo caso d’uso include il secondo
(si usa la sottolineatura per indicarlo)
! Non si deve confondere l’inclusione con la scomposizione
funzionale
! Altre cose utili che possono essere indicate
– Pre-condizioni: lo stato del sistema prima che il caso d’uso abbia
inizio e che lo abilita
– Post-condizioni (garanzie): lo stato del sistema alla fine del caso
d’uso. Il caso di successo garantisce il conseguimento dello scopo
del caso d’uso
– Trigger: l’evento che dà origine al caso d’uso
Requisiti e casi d’uso 17 Luca Mainetti

Notazione grafica: diagramma dei casi d’uso
| Requisiti e casi d’uso | 18  | Luca Mainetti |
| ---------------------- | --- | ------------- |

Notazione grafica: diagramma dei casi d’uso
Sistema di trading
Imponi limiti
Aggiorna i conti
finanziari
«include»
Manager commerciale
Sistema di contabilità
«include»
Analizza il rischio
Valuta l'affare
Calcola i costi
Trader Venditore
Chiudi l'affare
Requisiti e casi d’uso 19 Luca Mainetti

Notazione grafica: generalizzazioni
Registra nuovo
utente
Utente
Registrazione Registrazione
telefonica online
Utente generico Amministratore
Utente registrato
Generalizzazione di attori Generalizzazione di casi d’uso
Requisiti e casi d’uso 20 Luca Mainetti

Livelli di casi d’uso
! Casi d’uso di sistema
– Sea-level: interazione tra l’attore principale e il sistema
– Fish-level: sono quelli inclusi nei casi d’uso principali (sono casi
d’uso “sommersi”)
! Casi d’uso di business
– Kite-level: sono generali, entrano nelle ragioni di business di un
sistema software, sono legati ai goal
Requisiti e casi d’uso 21 Luca Mainetti

Requisiti e casi d’uso UML
ESTRARRE I REQUISITI

Come estrarre i requisiti
! Si tratta di un compito non banale, proattivo, molto delicato
e strategicamente rilevante
! Vi è un intero settore dell’ingegneria del software che se ne
occupa: ingegneria dei requisiti (requirements engineering)
! I dettagli esulano dai contenuti di questo corso (servirebbe
un corso apposito)
! Il tutto si fonda su tecniche di «elicitazione» dei requisiti
(requirements elicitation)
! Una delle più note è la tecnica delle 5W: Who, Why, What,
When, Where
Requisiti e casi d’uso 23 Luca Mainetti

Come estrarre i requisiti (cont.)
! Analisi degli stakeholder
! Analisi della concorrenza / del mercato
! Brainstorming
! Interviste
! Analisi della documentazione esistente / dei processi
! Focus group
! Osservazione
! Prototipazione
! Workshop con esperti
! Survey / Questionari
Requisiti e casi d’uso 24 Luca Mainetti

Rappresentare obiettivi di alto livello
Help uncover
0.n
o.m
Scenario
Exemplify STAKEHOLDER
Priorità di uno
[1,n] Stakeholder
Own
Help uncover
0.p
Refine Rilevanza di un
[1,n] goal per uno
stakeholder
GOAL
[1,n]
[1,n]
Operazionalize
[1,n]
DIMENSION [0,N]
REQUIREMENT
Requisiti e casi d’uso Luca Mainetti

Esempio: un’applicazione museale
Stakeholder
Chi potrebbe
Museo Sponsor
essere
interessato al
sito?
Visitatore Altri musei
del museo
Insegnante Giornalista
Requisiti e casi d’uso Luca Mainetti

Esempio: obiettivi (goal)
Obiettivo / Goal
Visitatore Che cosa vuole
museo
o si aspetta uno
Stakeholder dal
sito?
Vedere le
Pianificare
esposizioni
una visita
correnti
Requisiti e casi d’uso Luca Mainetti

Esempio: obiettivi (cont.)
Attrarre più
Museo investitori
Promuovere eventi ed
Arricchire l’esperienza
esposizioni temporanee
culturale del visitatore
Attrarre più
visitatori
Requisiti e casi d’uso Luca Mainetti

Esempio: obiettivi (cont.)
Sponsor
Assicurarsi che il proprio
denaro non sia stato sprecato
Farsi una
buona
Controllare la
pubblicità
pubblicità sul sito
Requisiti e casi d’uso Luca Mainetti

Esempio: obiettivi (cont.)
Raccogliere
informazioni su un
Insegnante argomento specifico
Collaborare con le
Decidere se
attività od i programmi
portare o no gli
didattici del museo
studenti al
Organizzare una
museo
visita scolastica
Requisiti e casi d’uso Luca Mainetti

Esempio: obiettivi (cont.)
Giornalista
Trovare i contatti
Trovare
informazioni
Trovare informazioni
ufficiali su novità
specifiche relative al museo
ed eventi
Requisiti e casi d’uso Luca Mainetti

Esempio: obiettivi (cont.)
Visitatore
Insegnante
Vedere le esposizioni
Pianificare
correnti
una visita
Raccogliere informazioni
su un argomento specifico
Lo stesso goal può essere espresso da
differenti Stakeholder
Requisiti e casi d’uso Luca Mainetti

Il raffinamento degli obiettivi in requisiti
Pianificare
una visita
Visitatore
Trovare rapidamente
informazioni pratiche
utili
C
Fornire A
Rendere
informazio
rapido il
ni sulla
percorso
visita
alle info
chiare e
pratiche
complete
Requisiti e casi d’uso Luca Mainetti

Dimensioni dei requisiti
! Le dimensioni rappresentano l’ambito di design su cui il
goal ha implicazioni. Ad esempio, per le applicazioni web
C– Contenuto (“Informazioni sulle opere esposte”)
– Struttura del contenuto (“organizzare il contenuto sull’opera in
S
introduzione, critica, approfondimenti”)
A– Percorsi di Accesso (“Percorso rapido per il reperimento delle info
pratiche”)
N – Navigazione (“Collegare ad ogni autore le sue opere”)
– Presentazione (“I link dall’autore alle opere su una pagina diversa”)
P
– Operazione dell’Utente (“Pagare con carta di credito”)
U
O – Operazione del sistema (“Confermare via mail la transazione”)
! Questa tassonomia può essere estesa e completamente
adattata ai domini
Requisiti e casi d’uso Luca Mainetti

Il raffinamento dei goal è guidato dagli scenari
Pianificare
una visita
Visitatore
Scenario 1
Una coppia di turisti canadesi sta
Trovare rapidamente
pianificando un viaggio a Parigi. I coniugi
informazioni pratiche
vogliono vedere il Louvre, poiché non ci
utili
sono mai stati. Cercano quindi di farsi
un’idea di ciò che andranno a vedere.
U
Richiedi
|            | C         | A          | N           |     |
| ---------- | --------- | ---------- | ----------- | --- |
| Fornire    | Rendere   | Correlare  | l’invio di  |     |
| informazio | breve il  | info       |             |     |
una
| ni sulla  | percorso   | pratiche  | brochure  |     |
| --------- | ---------- | --------- | --------- | --- |
| visita    | alle info  | con       |           |     |
informativa
| chiare e  | pratiche | dettagli sul  |     | Input del raffinamento |
| --------- | -------- | ------------- | --- | ---------------------- |
complete ristorante
Requisiti e casi d’uso Luca Mainetti

Il raffinamento dei goal (cont.)
Visitatore
Decidere che
Pianificare una
cosa vedere
visita
Avere un’idea
|     | Trovare rapidamente  |     |     |     |     | Scoprire I principali  |     |
| --- | -------------------- | --- | --- | --- | --- | ---------------------- | --- |
informazioni pratiche
delle varie
capolavori
utili
sezioni
A
A
|     |     |     |     | Fornire  C |     |     |     |
| --- | --- | --- | --- | ---------- | --- | --- | --- |
Fornire un
|     |     |     |     |              | Supportare  | C        |       |
| --- | --- | --- | --- | ------------ | ----------- | -------- | ----- |
|     |     |     |     | un’overview  |             |          | tour  |
|     |     |     |     |              | la scelta   | Fornire  |       |
U
N Permetter
|          | C        | A          |       | delle varie  |            |          | guidato dei  |
| -------- | -------- | ---------- | ----- | ------------ | ---------- | -------- | ------------ |
| Fornire  | Rendere  | Correlare  |       |              | rapida di  | “buona”  |              |
|          |          |            | e di  | sezione      |            |          | copolavori   |
descrizione
| informazio | breve il  | info  |     |     | una  |     |     |
| ---------- | --------- | ----- | --- | --- | ---- | --- | --- |
richiedere
| ni sulla  | percorso  | pratiche  |     |     | sezione, e  | dei  |     |
| --------- | --------- | --------- | --- | --- | ----------- | ---- | --- |
l’invio di
capolavori
| visita  | alle info  | con  |     |     | il  |     |     |
| ------- | ---------- | ---- | --- | --- | --- | --- | --- |
una
| chiare e  | pratiche | dettagli sul  |     |     | passaggio  |     |     |
| --------- | -------- | ------------- | --- | --- | ---------- | --- | --- |
brochure
Output del
| complete |     | ristorante |     |     | da una sez  |     |     |
| -------- | --- | ---------- | --- | --- | ----------- | --- | --- |
informativa
all’altra
raffinamento
| Requisiti e casi d’uso |     |     |     |     |     | Luca Mainetti |     |
| ---------------------- | --- | --- | --- | --- | --- | ------------- | --- |

Dai requisiti al design
! I grafi dei goal NON sono use case di UML
– Gli use cases modellano utenti in interazione col sistema (utile per il
design dettagliato)
– La tecnica «goal-oriended» modella stakeholder con obiettivi rispetto
all’applicazione
– Gli stakeholder possono non essere utenti diretti diretti del sistema,
quindi non compariranno mai negli use case UML
! Tuttavia l’analisi goal-oriented è troppo astratta per
procedere direttamente all’implementazione
! I progettisti poi adottare una tecnica di design (UML use
case, Scrum user story ecc) per delineare specifiche
dettagliate che risolvano i requisiti
Requisiti e casi d’uso Luca Mainetti

Dai requisiti al design (cont.)
! Vi è una complessa relazione “molti a molti” tra obiettivi e
requisiti
! Un obiettivo (per uno stakeholder) può influenzare molti
requisiti
! Un requisiti, a sua volta, può derivare da molti obiettivi (di
uno o più stakeholder)
! Le dimensioni aiutano ad organizzare le attività di design
! I progettisti possono leggere i requisiti
– Per dimensione di design
– Per stakeholder
– Per goal
38
Requisiti e casi d’uso Luca Mainetti

Dai requisiti al design (cont.)
SSSttt...   GGGoooaaalll   111 SSSttt...   GGGoooaaalll   222 SSSttt...   GGGoooaaalll   333 SSSttt...   GGGoooaaalll   nnn
RRReeeqqq...   111
!
|     | X   | !!! | !   |
| --- | --- | --- | --- |
RRReeeqqq... 222
| !!  | X   | X   | !!  |
| --- | --- | --- | --- |
RRReeeqqq... 333
!
| X   | !!! |     |     |
| --- | --- | --- | --- |
X
RRReeeqqq... nnn
| X   | !!  | !!  | !   |
| --- | --- | --- | --- |
! Ogni obiettivo deve essere coperto (implementato) da un requisito
! Ogni requisito deve essere sufficientemente motivato da un obiettivo
Requisiti e casi d’uso Luca Mainetti

Dai requisiti al design (cont.)
! I requisiti sono un importante (ma non unico) punto di
partenza per la progettazione
! Ci sono molti altri input per il design
– Conoscenza del dominio
– Glossario del dominio
– Documentazione esistente sui processi da digitalizzare
– Esperienza dei progettisti
– Analisi della concorrenza / Osservazione
– Creatività del progettista
– Vincoli tecnologici e di budget
– Altri sistemi da integrare
Requisiti e casi d’uso Luca Mainetti

Documentare casi d’uso
! Codice caso d’uso
! Nome caso d’uso
! Scenario di riferimento
! Obiettivo(i) / Motivazione(i) d’uso [Collegamento goal-UC/US]
! Attore(i) interessato(i)
! Pre-condizioni
! Post-condizioni
! Descrizione del caso d’uso con estensioni (codificate)
! Priorità
Requisiti e casi d’uso 41 Luca Mainetti

Documentare casi d’uso (cont.)
| Requisiti e casi d’uso | 42  | Luca Mainetti |
| ---------------------- | --- | ------------- |

User story
! Una User Story ha la caratteristica di descrivere
– L’utente a cui ci stiamo rivolgendo
– Il bisogno che vogliamo soddisfare
– Il motivo per cui dobbiamo soddisfarlo
! Nella scrittura di una User Story bisogna rispettare alcuni vincoli
– Ogni User Story non deve dipendere da altre storie
– Ogni User Story deve poter essere sempre stimata
– Ogni User Story deve essere breve in modo da poterla completare in uno
sprint (altrimenti va divisa in User Story più piccole)
– I dettagli che forniscono informazioni importanti per l’implementazione
devono essere definiti dopo che una User Story è stata accettata
Requisiti e casi d’uso 43 Luca Mainetti

Formato di una user story
! Per migliorare la leggibilità di una User Story si utilizza spesso un
formato ricorrente
– COME …
– VOGLIO …
– PER / IN MODO CHE …
! Alcuni semplici esempi
– COME utente loggato, VOGLIO migrare tutti i miei dati di backup in un
sistema cloud IN MODE CHE possa liberare memoria sul mio dispositivo
– COME studente, VOGLIO poter ordinare trascrizioni ufficiali delle lezioni
online IN MODE CHE possa risparmiare tempo durante lo studio
– COME cliente di un supermercato, VOGLIO pagare gli articoli messi nel mio
carrello da un’app mobile IN MODE CHE possa saltare la fila in negozio e
guadagnare tempo
Requisiti e casi d’uso 44 Luca Mainetti

Un esempio di user story
! User Story
– Come utente alla prima visita voglio poter inviare una mail al
supporto per segnalare un malfunzionamento del sito
– Come utente alla prima visita voglio poter inviare una mail al
supporto per ricevere informazioni sui costi di spedizione
– Come utente registrato voglio poter inviare una mail al supporto per
segnalare un malfunzionamento del sito
! Dettagli
– Quali campi deve avere il modulo di segnalazione?
– Come fa l’utente a trovarlo?
– Criteri di accettazione: una sintesi del modulo di segnalazione è
inviata all’utente, una proposta di tempi di soluzione è inviata
all’utente
Requisiti e casi d’uso 45 Luca Mainetti

Casi d’uso e user story: durata
! Un caso d’uso richiede il ! User Story può essere scritta e
coinvolgimento di più persone modificata durante uno Sprint
per raccogliere tutte le
! Il Product Owner, l’utente finale
informazioni tecniche
o entrambi possono creare una
! Il tempo necessario per User Story
raccogliere tutte le specifiche
! È poi necessario un analista o
può essere superiore alla tipica
un esperto della materia per
durata di uno Sprint
scrivere i dettagli, ad esempio,
con un elenco puntato, come nei
casi d’uso
Requisiti e casi d’uso 46 Luca Mainetti

Casi d’uso e user story: dettagli
! Un caso d’uso contiene ! In una User Story le specifiche
informazioni molto dettagliate sono scritte a livello alto in modo
comprensibili agli sviluppatori o che tutti i partecipanti possano
tecnici membri del team comprenderle
! Se ci sono cambiamenti durante ! Le User Story consentono alle
lo sviluppo, un analista deve persone senza esperienza
aggiornare tutti i documenti di tecnica di comprendere
specifica coinvolti l’evoluzione delle funzionalità in
sviluppo
! L’assunzione è che gli
sviluppatori scrivano il codice
per creare le funzionalità
richieste dall’utente finale,
invece di concentrarsi sulle
caratteristiche del sistema
Requisiti e casi d’uso 47 Luca Mainetti

Casi d’uso e user story: scopo
! Un caso d’uso è scritto con ! Una User Story è scritta
particolare attenzione al pensando alle esigenze
comportamento del prodotto dell’utente
! Infatti, l’elenco puntato ! Il beneficio è che il team tecnico
tipicamente alterna azioni da è connesso direttamente con
parte dell’utente e reazioni l’utente
conseguenti del prodotto
! Gli sviluppatori comprendono le
motivazioni per le quali stanno
sviluppando una funzionalità
! Questo approccio migliora la
comunicazione e la
collaborazione tra gli stakeholder
Requisiti e casi d’uso 48 Luca Mainetti

Casi d’uso e user story: gestione
! I casi d’uso sono gestiti in un ! Le User Story sono raggruppate
archivio di documenti, dove ogni insieme per creare il backlog di
funzionalità è rappresentata da un prodotto
uno specifico documento
! Il backlog è contenuto in un solo
! Poiché i documenti possono sistema di archiviazione,
essere tanti, deve essere generalmente un tool di gestione
possibile creare collegamenti da dei requisiti
un documento a un altro per i
! Le dipendenze sono mappate
dettagli
facilmente e la definizione delle
priorità o le stime dell’effort
possono essere effettuate
velocemente
Requisiti e casi d’uso 49 Luca Mainetti