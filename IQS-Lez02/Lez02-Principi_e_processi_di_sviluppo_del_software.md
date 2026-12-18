Ingegneria del Software e Qualità del Software
a.a. 2026-2027

Principi e processi di sviluppo del software

Prof. Luca Mainetti

Università del Salento

Obiettivi della lezione

! Discutere i principi dell’ingegneria del software

! Discutere le caratteristiche di diversi processo di sviluppo

del software

! Creare il terreno necessario ad approfondire i processi di

sviluppo agili

Principi e processi di sviluppo del software

2

Luca Mainetti

Parte 1

I PRINCIPI DELL’INGEGNERIA DEL SOFTWARE

Principi, metodi e tecniche, metodologie, tools

Tools

Metodologie

Metodi e tecniche

Principi

Principi e processi di sviluppo del software

4

Luca Mainetti

I principi

! Rigore e formalità

! Separation of concerns

! Modularità

! Astrazione

! Anticipazione del cambiamento

! Generalità

! Incrementalità

Principi e processi di sviluppo del software

5

Luca Mainetti

Rigore e formalità

! L’attività di produzione del software è un procedimento

creativo

! Creativo non va confuso con “artigianale”

! Il rigore (sistematicità, riproducibilità) permette di giungere a

procedimenti predicibili

! Il rigore è il necessario completamento della creatività che
permette di aumentare la sicurezza nelle decisioni prese

! La formalità è il livello più elevato del rigore (sintassi e

semantica sono ben definite)

! Non sempre è necessario essere formali

! Il livello di rigore e formalità varia (concezione, specifica)

Principi e processi di sviluppo del software

6

Luca Mainetti

Separation of concerns

! E’ uno dei principi cardine che permette di dominare la complessità dei
problemi affrontando una problematica per volta (“divide et impera”)

! La difficoltà sta nel capire come suddividere un problema in

problematiche

– Dimensione temporale (prima e dopo)

– Dimensione spaziale (sottosistemi)

– Dimensioni derivanti dagli attributi di qualità del software

– Viste differenti

– Spazio del problema, spazio della soluzione

! Introduce inefficienza poiché rende ostacola le ottimizzazioni globali e

poiché fa perdere di vista relazioni tra parti

! Supporta il team di lavoro nella corretta parallelizzazione dei contributi e

nella separazione delle responsabilità

Principi e processi di sviluppo del software

7

Luca Mainetti

Modularità

! Un sistema complesso può essere diviso in parti più piccole

detti moduli

! Un sistema modulare è un sistema composto da moduli

! La modularità permette di applicare la separation of

concerns in due fasi

– Trattare i dettagli dei singoli moduli separatamente

– Esaminare le caratteristiche complessive e le relazioni tra moduli

! Se le due fasi vengono compiute iniziando dai moduli, si

parla di procedimento bottom-up. In caso contrario si parla
di procedimento top-down

Principi e processi di sviluppo del software

8

Luca Mainetti

Modularità (cont.)

! Benefici della modularità

– Capacità di scomporre un sistema complesso in parti semplici

– Capacità di comporre un sistema complesso a partire dai moduli

esistenti

• Analizzare cosa esiste (fatto da altri) prima di iniziare un nuovo sviluppo

– Capacità di comprendere un sistema in funzione delle sue parti

• Organizzare in modo opportuno la documentazione di progetto

– Capacità di modificare un sistema modificando un insieme (piccolo)

delle sue parti

• Cosa fondamentale per l’evolvibilità

Principi e processi di sviluppo del software

9

Luca Mainetti

Modularità (cont.)

! Per ottenere i benefici di composizione, scomposizione,

comprensibilità e modificabilità bisogna progettare i moduli
in modo che abbiano alta coesione e basso
accoppiamento

! Coesione

– Livello di connessione degli elementi di uno stesso modulo
– Misura quanto i componenti di uno stesso modulo sono correlati tra

loro, cioè concorrono allo stesso obiettivo

! Accoppiamento

– Relazioni tra moduli differenti
– Misura quanto i vari moduli sono indipendenti e quindi possono

essere compresi, modificati, riusati, testati separatamente

Principi e processi di sviluppo del software

10

Luca Mainetti

Modularità (cont.)

(a)

(b)

Alto accoppiamento

Basso accoppiamento

Principi e processi di sviluppo del software

11

Luca Mainetti

Astrazione

! E’ un caso particolare di separation of concerns poiché
permette di separare gli aspetti importanti dai dettagli

! Astrarre significa considerare gli aspetti fondamentali,

ignorando quelli secondari

! Esistono differenti astrazioni di una medesima realtà

! Ogni astrazione permette di dare un differente punto di

vista, funzionale ad uno specifico scopo

! Esempio: l’interfaccia utente di un orologio astrae dai

dettagli interni dell’orologio allo scopo della regolazione
dell’ora. Se lo scopo fosse la riparazione dell’orologio,
sarebbe necessaria un’altra astrazione

Principi e processi di sviluppo del software

12

Luca Mainetti

Astrazione (cont.)

! Ogni volta che si fa un’astrazione si deve decidere quali dettagli

ignorare, quanto e dove essere imprecisi

! I modelli sono un modo di fare delle astrazioni di sistemi

! Quando un sistema viene rappresentato con un modello, per ragionare

sul sistema è possibile ragionare sul modello

! Esempio: la semantica di un linguaggio di programmazione espressa in
termini di operazioni di una macchina astratta (semantica operazionale);
si ignorano vari dettagli delle macchine reali (meccanismi di
indirizzamento, precisione dei numeri, ecc.)

! Esempio: la stima dei costi di un prodotto effettuata su un numero

limitato di fattori chiave (numero progettisti, esperienza nel dominio,
dimensione, ecc.)

Principi e processi di sviluppo del software

13

Luca Mainetti

Anticipazione del cambiamento

! E’ un principio particolarmente sviluppato nel caso dell’ingegneria del

software poiché il software viene modificato in continuazione

! L’abilità di supportare le evoluzioni del software richiede di anticipare i

possibili futuri cambiamenti

! E questa è la base per l’evolvibilità del software

! Anche la riusabilità è influenzata dall’anticipazione del cambiamento,

poiché può essere vista come l’evolvibilità a livello del singolo
componente

! L’anticipazione dei cambiamenti di fatto può essere supportata da

strumenti software che permettono di controllare le differenti versioni
rilasciate (configuration management)

! L’anticipazione del cambiamento è utile anche per il processo. Ad

esempio, un manager dovrebbe prevedere gli effetti del cambiamento
del team di sviluppo

Principi e processi di sviluppo del software

14

Luca Mainetti

Generalità

! Spesso piuttosto che risolvere direttamente uno specifico

problema, conviene cercare di capire se si tratta si
un’istanza di un problema più generale, la cui soluzione può
essere riusata in altri casi

! Spesso si scopre che risolvere il problema più generale è

più semplice rispetto al caso speciale

! Altre volte si scopre che estono già dei componenti che

risolvono il problema generale

! Oppure che i componenti realizzati ex novo per risolvere il

problema generale sono maggiormente riusabili

! Bisogna porre attenzione ad ottenere un giusto equilibrio tra

generalità, “user experience”, costi di sviluppo

Principi e processi di sviluppo del software

15

Luca Mainetti

Incrementalità

! Si parla di incrementalità quando il processo di sviluppo

procede per passi successivi (incrementi)

! Si cerca di raggiungere l’obiettivo per approssimazioni

successive

! Conviene identificare subito i sottosistemi da sviluppare fin
da subito in modo da ottenere un feedback dal committente

! Ciò è particolarmente utile quando i requisiti non sono

totalmente noti o sono difficilmente estraibili

! Ad ogni passo è possibile considerare il passo precedente

come un prototipo e procedere in modo iterativo

! E’ cruciale gestire in modo controllato e sistematico i

programmi, le specifiche, i dati di test, ecc.

Principi e processi di sviluppo del software

16

Luca Mainetti

Parte 2

PROCESSI DI SVILUPPO DEL SOFTWARE

Ciclo di vita del software

! Il ciclo di vita è il processo produttivo con cui si giunge allo sviluppo di

artefatti software

! Sono stati proposti vari modelli di ciclo di vita

– Modello a cascata
– Modelli evolutivi

• Modello trasformazionale
• Modello a spirale
• Modello incrementale
• Modello “Agile”

! Così come esistono strumenti a supporto dello sviluppo del prodotto,

così esistono strumenti (concettuali e tecnici) a supporto della gestione
del processo

! Un esempio di tali strumenti è il RUP (Rational Unified Process) che

ben si accoppia con UML

Principi e processi di sviluppo del software

18

Luca Mainetti

Ciclo di vita a cascata

Studio di fattibilità

Analisi e specifica dei
requisiti

Progettazione

Programmazione e
test di unità

Integrazione e test di
sistema

Manutenzione

! Sequenza di
fasi percorsa
in un solo
verso
! Le fasi

producono dei
semilavorati,
alcuni dei quali
non sono
programmi

! Il modello a
cascata
definisce sia le
fasi sia la
struttura e i
tempi dei
semilavorati

Principi e processi di sviluppo del software

19

Luca Mainetti

Modelli evolutivi

! Con questi modelli si cerca di anticipare l’evoluzione del
sistema; si parte quindi dall’ipotesi delle necessità della
manutenzione

! Si arriva al prodotto finale per incrementi successivi
! L’aspetto critico è la valutazione dell’entità dell’incremento
! Un tipico modello evolutivo è quello basato sulla tecnica di

prototipazione
– Un prototipo è un modello del sistema finale ad un certo stadio di

sviluppo

– Viene discusso con lo stakeholder
– Prototipo usa e getta: viene utilizzato esclusivamente per ottenere

dei feedback (tipico esempio: il mockup)

– Prototipo evolutivo: trasformazione del prototipo precedente (che

deve avere quindi requisiti di modificabilità)

– Ovviamente anche i singoli prototipi devono essere pianificati

Principi e processi di sviluppo del software

20

Luca Mainetti

Modello a spirale

! Parte dall’idea

della
valutazione
dei rischi nella
scelta del
modello di
sviluppo

! E’ in realtà un
meta-modello

! Può descri-
vere un
modello
incrementale
oppure un
modello a
cascata

Il raggio della spirale indica il costo accumulato nello
svolgimento del progetto

Principi e processi di sviluppo del software

21

Luca Mainetti

Modello iterativo

! Si suppone che i requisiti e il
design dell’architettura siano
sufficientemente stabili

! Si parte dall’idea di definire con
anticipo le “build” del sistema da
rilasciare e si dà supporto a

– Integrazione continua e
validazione del sistema

– Dimostrazione frequente delle

evoluzioni al committente

– Pianificazione attenta nelle varie

build delle funzionalità che
inevitabilmente vengono
modificate/riscritte

IEEE Computer, Vol. 38, N. 9, Settembre 2005

Principi e processi di sviluppo del software

22

Luca Mainetti

Modello iterativo (cont.)

! Durante la fase di

implementazione delle build, il
design complessivo viene
partizionato

! Ogni build aggiunge nuove

funzionalità al sistema

! Gli sviluppi delle build si

sovrappongono nel tempo: ad
esempio, uno sviluppatore può
iniziare il progetto dettagliato
della build successiva mentre
valida la build corrente

! Tipicamente si produce una

nuova versione dimostrabile del
sistema ogni settimana

IEEE Computer, Vol. 38, N. 9, Settembre 2005

Principi e processi di sviluppo del software

23

Luca Mainetti

Modelli “Agili”

! I punti cardine di tali metodologie
(XP – Extreme Programming,
SCRUM, DSDM, FDD) sono

– Coinvolgimento continuo di un

committente

– Sviluppo di casi di test prima
dello sviluppo della versione
successiva del sistema

– Dimostrazione di ogni nuova

versione del sistema al
committente e raccolta di nuovi
requisiti

– Collaborazione “spontanea” nel

team di sviluppo

IEEE Computer, Vol. 38, N. 9, Settembre 2005

Principi e processi di sviluppo del software

24

Luca Mainetti

AI e processo di sviluppo

Principi e processi di sviluppo del software

25

Luca Mainetti

