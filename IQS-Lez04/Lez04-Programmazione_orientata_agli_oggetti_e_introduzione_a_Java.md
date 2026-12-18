Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Programmazione orientata agli oggetti e introduzione al
linguaggio Java
Prof. Luca Mainetti
Università del Salento

Obiettivi della lezione
! Introdurre il paradigma della programmazione orientata agli
oggetti
! Comprendere la differenza tra programmazione imperativa
e programmazione orientata agli oggetti
! Apprendere alcune tecniche per scomporre un sistema in
moduli (oggetti)
! Vedere alcuni principi guida di modularizzazione
(principalmente l’information hiding)
! Riflettere su alcuni pattern architetturali e su alcuni stili di
progettare le architetture software
! Introdurre il linguaggio Java
Programmazione OO e Java 2 Luca Mainetti

Parte 1
PROGRAMMAZIONE ORIENTATA AGLI OGGETTI

Programmazione procedurale vs.
programmazione orientata agli oggetti
| Programmazione OO e Java | 4   | Luca Mainetti |
| ------------------------ | --- | ------------- |

Programmazione procedurale vs.
programmazione orientata agli oggetti (cont.)
Procedurale Orientata agli oggetti
Procedura Metodo
Record Oggetto
Modulo (es. funzione C) Classe
Chiamata di procedura Messaggio
Programmazione OO e Java 5 Luca Mainetti

C vs. Java: un semplice esempio C
#include <stdio.h>
void sayHello(char *); // prototipo
int main(int argc, char *argv[])
{
sayHello("World");
return 0;
}
void sayHello(char *name)
{
printf("Hello, %s\n", name);
return 0;
}
Programmazione OO e Java 6 Luca Mainetti

C vs. Java: C suddiviso in moduli
SayHello.h Main.c
void sayHello(char *); /* prototipo */ #include <stdio.h>
#include "sayhello.h"
int main(int argc, char *argv[])
SayHello.c
{
#include <stdio.h>
sayHello ("World");
#include "sayhello.h”
return 0;
// se si premettesse static, SayHelloTo
}
// non sarebbe invocabile da main.c
void sayHello (char *name)
{
printf("Hello, %s\n", name);
return 0;
}
Programmazione OO e Java 7 Luca Mainetti

C vs. Java: l’equivalente codice Java
| Greeter.java         | GreeterMain.java         |     |
| -------------------- | ------------------------ | --- |
| public class Greeter | public class GreeterMain |     |
| {                    | {                        |     |
     private String name;     public static void main(String[] args)
|          public Greeter(String aName) |     { |     |
| ------------------------------------- | ----- | --- |
        {         Greeter worldGreeter = new Greeter(“World”);
            name = aName;         String greeting = worldGreeter.sayHello();
|         } |         System.out.println(greeting); |     |
| --------- | ------------------------------------- | --- |
    }
|         public String sayHello() | }   |     |
| -------------------------------- | --- | --- |
       {
            return “Hello, ” + name ;
        }

}
| Programmazione OO e Java | 8   | Luca Mainetti |
| ------------------------ | --- | ------------- |

Dominio del problema e dominio della soluzione
! I linguaggi imperativi definiscono un “dominio della
soluzione” che “astrae” la macchina sottostante
– Es.
1. read i
2. print i
3. goto 1
! Il programmatore deve creare un mapping fra “dominio
del problema” e “dominio della soluzione”
– Tale mapping è spesso innaturale e di difficile comprensione
Programmazione OO e Java 9 Luca Mainetti

Paradigma Object Oriented
! Per risolvere i problemi presentati dall’approccio
procedurale, i programmatori hanno fatto sempre più uso di
tecniche mirate a proteggere dati globali o funzioni
nascondendone il codice
! Il paradigma Object Oriented accentra l’attenzione verso i
dati
– L’applicazione viene suddivisa in un insieme di oggetti in grado di
interagire tra di loro e codificati in modo tale che la macchina sia in
grado di comprenderli
– Un linguaggio OO semplifica il meccanismo di creazione degli
oggetti
– Il paradigma OO si basa sulla tecnica di incapsulare e
raggruppare parti di un programma
Programmazione OO e Java 10 Luca Mainetti

Cos’è un Oggetto?
! Definizione da vocabolario
“Un oggetto è un’entità che si
possa immaginare dotata di
determinate caratteristiche
e funzionalità”.
! Il confinamento di informazioni e funzionalità in
oggetti permette livelli maggiori di astrazione e
semplifica la gestione di sistemi complessi
Programmazione OO e Java 11 Luca Mainetti

Gli oggetti come modello naturale
! Gli oggetti nel software possono rappresentare entità
del mondo reale
– Il primo uso di linguaggi a oggetti è stato fatto per effettuare
simulazioni
Interazioni tra diversi componenti
=
scambio di messaggi
Programmazione OO e Java 12 Luca Mainetti

Linguaggi orientati agli oggetti
! Forniscono astrazioni che consentono di rappresentare
direttamente nel dominio della soluzione gli elementi
del dominio del problema
– Oggetti
– Classi
– Messaggi
! Il programmatore inizia analizzando tutti i singoli aspetti concettuali che
compongono un programma. Questi concetti sono chiamati oggetti con nomi legati
a ciò che rappresentano
! Gli oggetti sono costituiti da attributi (dati) e funzionalità (metodi)
! L’analisi dovrà includere le modalità di interazione tra gli oggetti e proprio grazie a
queste interazioni sarà possibile riunire gli oggetti per formare un’applicazione
! A differenza di procedure e funzioni, gli oggetti sono auto-documentanti e il
funzionamento interno delle funzionalità di un oggetto è completamente nascosto al
programmatore
Programmazione OO e Java 13 Luca Mainetti

Classi di oggetti
! Pensiamo ad un libro come appartenente ad una classe di oggetti
aventi caratteristiche comuni: numeri di pagine, testo inserito in ogni
pagina, note inserite a fondo pagina (attributi)
! Le azioni che tipicamente si compiono quando si utilizza un libro sono:
voltare pagina, leggere il testo, guardare le figure, ecc.( metodi)
! È interessante notare che si utilizza il termine libro per generalizzare un
concetto relativo a qualcosa che contiene pagine da sfogliare, da
leggere o da strappare ossia ci si riferisce ad un insieme di oggetti con
attributi comuni, ma comunque composto da entità aventi ognuna
caratteristiche proprie che rendono ognuna differente rispetto all’altra
! La classe è una categoria di oggetti che fornisce la descrizione
generale del concetto di libro
! L’oggetto è una istanza della classe (ogni nuovo libro) avente
caratteristiche proprie
Programmazione OO e Java 14 Luca Mainetti

Un modello a oggetti
! L’idea informale:
rappresentare le entità della programmazione
come aggregazioni di variabili e metodi
Esempio: ContoCorrente
comportamento saldoAttuale
deposita
codice
ritira
titolare
struttura saldo
interesse
fido
modificaFido
variabili
modificaInteresse
metodi
Programmazione OO e Java 15 Luca Mainetti

Rappresentazione di un oggetto
M
e
s
s
a
g
g
i
o
M
e
t
o
d
o
M
e
s
M s
e a
t g
o g
d i
Attributo o o
Attributo
M M
e e
Attributo t s
o s
d a
o g
g
i
o
Programmazione OO e Java 16 Luca Mainetti

Messaggi
! Gli oggetti sono gli elementi attivi di un programma
– Come fanno gli oggetti a compiere le azioni desiderate ?
! Gli oggetti sono attivati dalla ricezioni di un messaggio
! Una classe determina i messaggi a cui un oggetto può
rispondere
– metodi
! I messaggi sono inviati da altri oggetti
Programmazione OO e Java 17 Luca Mainetti

Scambio di messaggi
! Il flusso dell’esecuzione viene visto come
un flusso di messaggi
Esempio:
Oggetto A Ciclista
ricevente.nomeMetodo(parametri) bici.cambiaRapporto(2)
bici
Oggetto B Bicicletta
messaggio
! Componenti di un messaggio
– un riferimento al ricevente
– il nome del metodo
– i parametri
Programmazione OO e Java 18 Luca Mainetti

Classi
! Descrivere gli oggetti uno ad uno è poco vantaggioso.
Infatti
– ogni oggetto richiederebbe una descrizione specifica
– la grande varietà ostacolerebbe la comunicazione
! Al contrario, una classe è uno schema generale
per la creazione di oggetti simili
– la struttura degli oggetti è descritta come schema
– il comportamento degli oggetti è definito in modo effettivo
comportamento
struttura
dichiarazione delle variabili
metodi effettivi
Programmazione OO e Java 19 Luca Mainetti

Classi e istanze: ContoCorrente
public class ContoCorrente {
|   private String codice; | ContoCorrente |     |     |
| ------------------------ | ------------- | --- | --- |
  private String titolare;
|   private float saldo; | ritira |     |     |
| ---------------------- | ------ | --- | --- |
  ...
|   void deposita(float somma) { | codice | istanza di |     |
| ------------------------------ | ------ | ---------- | --- |
N58AB
|     saldo += somma; | titolare |     |     |
| ------------------- | -------- | --- | --- |
Gino
  }
saldo
1.350
deposita
  void preleva(float somma) {
    saldo -= somma;
istanza di
  }
}
c1.deposita(31)
istanza di
AA54Z
Pino
7.823
N58AB
Lino
| 2.500 |     | c2.preleva(275) |     |
| ----- | --- | --------------- | --- |
Operatore
c3.deposita(50)
| Programmazione OO e Java | 20  |     | Luca Mainetti |
| ------------------------ | --- | --- | ------------- |

Attività di progettazione
! La progettazione
– fornisce la struttura agli artefatti
– permette di decomporre un sistema in parti
– di assegnare le relative responsabilità
– assicurare che le parti concorrano ai requisiti globali
! Il risultato della progettazione è il modello dei sistema
! L’architettura è la parte centrale del modello
! Definisce un modo generale di procedere all’organizzazione
di un modello in parti
! La progettazione è il ponte tra requisiti e implementazione
Programmazione OO e Java 21 Luca Mainetti

Attività di progettazione (cont.)
! La scomposizione di un sistema in moduli è la parte
principale dell’attività di progettazione
! Il documento di progettazione pone enfasi
sull’organizzazione del sistema in moduli e sulle relazioni
che esistono tra i moduli
! Questo è ciò che si intende con “architettura software”: un
insieme di moduli e di relazioni tra moduli che concorrono a
realizzare un sistema comune (in termini di requisiti)
! Saper progettare l’architettura del software è quindi
fondamentale
! Non vanno però persi di vista i requisiti: l’architettura
“realizza i requisiti”
Programmazione OO e Java 22 Luca Mainetti

Architettura software
! Mostra la struttura generale del sistema
! I moduli che la compongono sono generalmente troppo
“grandi” per poter essere mappati direttamente in software,
ma sono già una linea guida importante per procedere nel
raffinamento
! La descrizione dell’architettura software include
– i componenti principali del sistema
– le relazioni tra questi componenti
– il motivo e le ragioni per cui si è scelta tale scomposizione
– vincoli che devono essere rispettati nella progettazione dei
componenti
Programmazione OO e Java 23 Luca Mainetti

Architettura software (cont.)
! Vi sono due obiettivi importanti
! Progettazione per il cambiamento (Parnas)
– il design si concentra sulle necessità espresse nei requisiti
– una parte dell’effort è comunque dedicata ad anticipare possibili
cambiamenti
! Progettazione per famiglie di applicazioni (Parnas)
– pensare che il sistema che si sta progettando non è una sola
istanza, ma fa parte di una famiglia di programmi
– gli esemplari della famiglia possono differenziarsi per versioni
dovute a differenti ambienti di rilascio (device/canali) o a contesti di
utilizzo
Programmazione OO e Java 24 Luca Mainetti

Progettazione per il cambiamento
! E’ fondamentale saper progettare per il cambiamento
! Il 60% del costo del software è per la manutenzione
– correttiva
– adattiva
– perfettiva
! Chi non progetta per il cambiamento
– corre il rischio di spendere più effort per la manutenzione adattiva e
perfettiva
– compromette progressivamente la struttura logica del software per
soddisfare le richieste di cambiamento quando queste emergono
– rischia di peggiorare l’affidabilità del sistema
Programmazione OO e Java 25 Luca Mainetti

Alcune cause di cambiamento
! Cambiamenti riguardanti gli algoritmi
– ad esempio, sostituire un algoritmo di ordinamento con uno più
efficiente
– a proposito degli algoritmi, esiste un pattern di progettazione
dedicato dal nome “strategy” che risolve il problema
dell’incapsulamento di un algoritmo al fine di facilitarne la
sostituibilità
! Cambiamenti riguardanti la rappresentazione dei dati
– ad esempio, passare da un albero binario ad un albero tramato
– il 17% dei costi di manutenzione sono attribuibili a cambiamenti nella
struttura dei dati (Lientz e Swanson, 1980)
– il cambiamento nella struttura dati non ha solamente effetto
sull’efficienza. Pensate, ad esempio, a strutture che permettono di
aggiungere facilmente e velocemente informazioni (campi) in un file
Programmazione OO e Java 26 Luca Mainetti

Alcune cause di cambiamento (cont.)
! Cambiamenti riguardanti la macchina astratta sottostante
– nuove versioni di sistema operativo
– nuove versioni (ottimizzate) dei compilatori
– nuove versioni di DBMS
– ecc.
! Cambiamenti dovuti a periferiche e device
– molto importante ora che nuove periferiche d’interazione si stanno
affermando
! Cambiamenti dovuti al contesto
– ad esempio, nuovo regime fiscale, passaggio all’Euro per un sistema che si
occupa di transazioni finanziarie
! Cambiamenti dovuti al processo di sviluppo
– trasformazioni di prototipi in prodotti in un processo incrementale
Programmazione OO e Java 27 Luca Mainetti

Moduli e architettura
! Un modulo è uno dei sottosistemi che compongono
un’applicazione software
! La progettazione di un’applicazione riguarda quindi la
progettazione dei moduli e delle mutue interrelazioni
! Un modulo è una porzione di software dotata di una sua
memoria persistente. E’ quindi qualcosa di più di una
semplice routine la cui memoria perde di significato quando
lo stack viene deallocato
! Un modulo è una porzione di software che contiene e
fornisce risorse e servizi computazionali
Programmazione OO e Java 28 Luca Mainetti

Moduli e architettura (cont.)
! I principali criteri per una buona modularizzazione sono la
valutazione del grado di coesione e del disaccoppiamento
! Coesione
– è il grado di unità e di legami interni tra gli elementi di un modulo
– un modulo coeso è fatto da elementi omogenei
– un modulo coeso è facilmente comprensibile, è facilmente
realizzabile, rende facilmente modificabile l’intero sistema poiché gli
interventi sono localizzati
! Disaccoppiamento
– è il grado di indipendenza tra moduli distinti
– quanto più i moduli sono disaccoppiati, tanto più sono facili da
comprendere e da realizzare indipendentemente poiché la
comprensione di un modulo non richiede la comprensione degli altri
– moduli disaccoppiati hanno pochi e semplici legami
Programmazione OO e Java 29 Luca Mainetti

Moduli e architettura (cont.)
! L’insieme delle interrelazioni tra i moduli viene detta
architettura del sistema
! In realtà, quando si definisce un’architettura software, si
definiscono contemporaneamente moduli ed interrelazioni.
L’identificazione dei moduli non può essere ovviamente
disgiunta dall’individuazione delle mutue dipendenze
! L’architettura di un sistema viene generalmente
rappresentata tramite grafi diretti (la direzione indica il verso
delle dipendenze)
– G = <N, A>
– N è l’insieme dei nodi
– A Í N x N è l’insieme degli archi (l’ordine è importante nella
specifica delle dipendenze)
Programmazione OO e Java 30 Luca Mainetti

Moduli e architettura (cont.)
! Siamo generalmente interessati a grafi aciclici
–
una sequenza <n , n >,<n , n >, …,<n , n > di archi di un grafo è
|     |               |     | 1                                 | 2   | 3 4 | k-1 k |     |     |     |
| --- | ------------- | --- | --------------------------------- | --- | --- | ----- | --- | --- | --- |
|     | un ciclo se n | =n  | , cioè se si ha un cammino chiuso |     |     |       |     |     |     |
|     |               | 1   | k                                 |     |     |       |     |     |     |
–
un grafo diretto aciclico viene detto gerarchia. In una gerarchia i
nodi possono essere classificati per livelli
– spesso siamo anche interessati a particolari grafi aciclici. In un
albero esiste uno ed un solo cammino diretto che collega la radice
con ciascuno degli altri nodi
|                          |     | A   |     |       |     |     |     | A             |     |
| ------------------------ | --- | --- | --- | ----- | --- | --- | --- | ------------- | --- |
|                          | B   |     | C   | D     |     | B   |     | C             | D   |
|                          | E   | F   |     | G     |     | E   | F   |               | G   |
|                          |     |     |     | Grafo |     |     |     | Albero        |     |
|                          |     | H   |     |       |     |     |     | H             |     |
| Programmazione OO e Java |     |     |     |       | 31  |     |     | Luca Mainetti |     |

La relazione USA
! La relazione USA è una di quelle più spesso ricorrenti tra i
moduli
! Tale relazione evidenzia quali sono i servizi che un modulo
mette a disposizione agli altri, e quali sono i servizi che ogni
singolo modulo richiede agli altri
! E’ quindi la struttura logica più importante di un’architettura
di sistema
! n USA n se perché il modulo n risulti corretto rispetto alle
i j i
specifiche è necessaria anche la corretta esecuzione di n
j
! In altri termini n risulta cliente dei servizi di n
i j
Programmazione OO e Java 32 Luca Mainetti

La relazione USA (cont.)
! La relazione USA sta tra due estremi
– USA = M x M
• tutti i moduli del sistema sono in relazione USA
• il grado di disaccoppiamento del sistema è troppo basso
– USA = Æ
• nessun modulo usa servizi di nessun altro
• il sistema è fatto di sottosistemi isolati in cui è presumibile che siano
replicate varie funzionalità, quindi il livello di coesione è scarso
! Si deve trovare il giusto equilibrio tra i due estremi
– un modulo deve fare uso di un numero limitato di risorse di altri
moduli (il modulo risulta più facilmente comprensibile da solo),
quindi il numero di archi uscenti deve essere basso
– un modulo deve ricevere invece parecchie richieste dall’esterno (i
servizi sono stati fattorizzati), quindi il numero di archi entranti deve
essere elevato
Programmazione OO e Java 33 Luca Mainetti

La relazione USA (cont.)
! La relazione USA non si esaurisce con la sola chiamata di
metodo o di procedura
! Vanno considerate situazioni in cui i moduli si scambino
messaggi oppure condividano strutture dati
! Questa osservazione è molto importante vista la costante
evoluzione tecnologica e dei linguaggi di programmazione
! I moduli che si scambiano messaggi ed i moduli che usano
strutture condivise sono in relazione USA
Programmazione OO e Java 34 Luca Mainetti

La relazione USA (cont.)
! Nella progettazione di sistemi concreti, è utile che la
relazione USA sia aciclica. In altri termini è utile che
l’architettura del sistema sia gerarchica
! In una gerarchia si dice che m è ad un livello di astrazione
i
maggiore di m sei il suo livello rispetto alla gerarchia USA è
j
minore del livello di m
j
! Un sistema gerarchico può essere analizzato dal livello più
alto di astrazione: per comprendere un modulo è sufficiente
avere conoscenza dei moduli utilizzati
! Un sistema gerarchico può essere realizzato, integrato e
verificato per parti
! Si evitano quindi i casi pericolosi in cui nulla funziona finché
tutto funziona
Programmazione OO e Java 35 Luca Mainetti

La relazione COMPONENTE_DI
! Una relazione ortogonale a USA è COMPONENTE_DI
! In questo caso si rappresenta il raffinamento progressivo di
un modulo in sottomoduli
! COMPONENTE_DI Í M x M
– tale relazione deve dare luogo necessariamente ad una gerarchia
– la gerarchia non deve essere necessariamente un albero, ma in
generale può contenere collegamenti diretti anche tra livelli non
contigui
! Tra tutti i moduli appartenenti ad una relazione
COMPONENTE_DI solamente quelli terminali esistono
effettivamente nel sistema. I moduli intermedi servono per il
raffinamento del sistema e per la sua documentazione
Programmazione OO e Java 36 Luca Mainetti

La relazione COMPONENTE_DI (cont.)
! Una volta che un modulo che appartiene alla relazione USA
viene scomposto in sottomoduli, devono essere anche
ridefiniti gli archi USA sui sottomoduli stessi
|     |     | A   |     | A   |     | a1  | a2  | a3  |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
B C
|     |     |     | a1  | a2  | a3  |     | F   | B C |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| E   | F   | D   |     |     |     |     |     |     |
I: specifica di USA II: specifica di III: ridefinizione di USA
|                          |     |     | COMPONENTE_DI |     |     | per i moduli coinvolti |               |     |
| ------------------------ | --- | --- | ------------- | --- | --- | ---------------------- | ------------- | --- |
| Programmazione OO e Java |     |     | 37            |     |     |                        | Luca Mainetti |     |

Information hiding
! Una volta definita l’architettura di sistema, con le relazioni
USA e COMPONENTE_DI, prima di procedere
all’implementazione è necessario entrare maggiormente nel
dettaglio della progettazione delle effettive relazioni che
legano i moduli
! In sostanza devono essere definite le interfacce dei moduli,
cioè l’insieme dei servizi messi a disposizione
! Il contenuto del modulo (anche detto realizzazione o
implementazione) rimane invisibile dall’esterno. Deve poter
essere deciso localmente e non deve dipendere dagli altri
moduli
! Questo in sintesi è il concetto di information hiding
– interfaccia (risorse esportate, risorse importate)
– realizzazione
Programmazione OO e Java 38 Luca Mainetti

Information hiding (cont.)
! Sono principalmente le scelte di progetto locali (interne al
modulo) che devono essere tenute nascoste, così che
possa essere garantita la modificabilità
! Ad esempio, tipiche scelte locali possono essere
– gli algoritmi utilizzati (non è utile che un modulo cliente conosca i
dettagli degli algoritmi utilizzati da un modulo servente per fornire
servizi)
– le strutture dati locali (differente è ovviamente il discorso per le
strutture dati condivise)
– le politiche di assegnamento delle risorse
! L’elenco sopra riportato è ampiamente incompleto e
puramente indicativo
Programmazione OO e Java 39 Luca Mainetti

Architetture standard
! Si possono riscontrare alcune
architetture ricorrenti
– pipeline pipeline
– blackboard: un modulo fa
comunicare tutti gli altri
– basate su eventi: soddisfano il
paradigma “pubblicazione-
sottoscrizione”; alcuni moduli
blackboard
pubblicano (generano) eventi,
altri si registrano (si
sottoscrivono)
– specifiche di dominio: tengono
conto delle caratteristiche di
eventi
determinati domini applicativi
Programmazione OO e Java 40 Luca Mainetti

Architetture standard (cont.)
! Un esempio molto noto di un’architettura specifica di dominio è
“model-view-controller”
! Si presta a risolvere situazioni in cui è rilevante l’interazione con l’utente
| Programmazione OO e Java | 41  | Luca Mainetti |
| ------------------------ | --- | ------------- |

Parte 2
INTRODUZIONE AL LINGUAGGIO JAVA

Linguaggio di programmazione Java
! Linguaggio di programmazione di alto livello
! Fa uso di astrazioni
! Servono strumenti di sviluppo per tradurre il codice di alto
livello in codice macchina (sequenza di istruzioni eseguibili
dalla CPU)
! 1991 James Gosling e Patrick Naughton dipendenti di Sun
Microsystems progettano il linguaggio Green pensato per
set-top-box di differenti marche: sicuro, portabile
! Non ebbe successo
! 1995 al SunWorld presentano un browser scritto in Java in
grado di eseguire applet
Programmazione OO e Java 43 Luca Mainetti

Versioni di Java
| Versione |     | Anno | Principali novità               |     |
| -------- | --- | ---- | ------------------------------- | --- |
|          | 1.0 | 1996 |                                 |     |
|          | 1.1 | 1997 | Classi interne                  |     |
|          | 1.2 | 1998 | Swing, Collections              |     |
|          | 1.3 | 2000 | Miglioramento delle prestazioni |     |
|          | 1.4 | 2002 | Asserzioni, XML                 |     |
5 2004 Classi generiche, ciclo for generico, auto-incapsulamento,
enumerazioni, annotazioni
|     | 6   | 2006 | Miglioramento della libreria |     |
| --- | --- | ---- | ---------------------------- | --- |
7 2011 Piccole modifiche al linguaggio e miglioramento della libreria
8 2014 Espressioni lambda, flussi, nuovi oggetti per il tempo e le date
|                          | 9   | 2017 | Moduli |               |
| ------------------------ | --- | ---- | ------ | ------------- |
| Programmazione OO e Java |     |      | 44     | Luca Mainetti |

Versioni di Java (cont.)
Versione Anno Principali novità
10,11 2018 Ogni sei mesi una nuova versione con alcune modifiche
17 2021 Filtri di deserializzazione, semantica floating point, sicurezza,
nuovi generatori di numeri casuali
18, 19 2022 Server HTTP per applicazioni web, pattern di ricerca record
20, 21 2023 Virtual Threads e Structured Concurrency, String Templates
22, 23 2024 Foreign Function & Memory API, tipi primitive nei costrutti di
pattern matching
24, 25 2025 tipi primitivi nei costrutti instanceof e switch, miglioramento
delle performance e della stabilità
Programmazione OO e Java 45 Luca Mainetti

Ambiente di programmazione Java e primo
programma
! Mettere in esecuzione IntelliJ IDEA
! Scrivere un primo semplice programma: attenzione, Java
come molti altri linguaggi di programmazione è case
sensitive
! Eseguire il programma e riconoscere la sequenza di
operazione che l’ambiente di sviluppo esegue
! Organizzare il lavoro in cartelle
Programmazione OO e Java 46 Luca Mainetti

La sequenza di operazioni eseguite dall’ambiente
di sviluppo
| Programmazione OO e Java | 47  | Luca Mainetti |
| ------------------------ | --- | ------------- |

Analisi del primo programma Java
! In Java ciascun file sorgente può contenere al massimo una classe pubblica
! Le stringhe di testo sono racchiuse tra doppie virgolette (perché?)
| Programmazione OO e Java | 48  | Luca Mainetti |
| ------------------------ | --- | ------------- |

Alcune prove: numeri, stringhe, print
! Facciamo alcune prove per familiarizzare con println e
con print
! Proviamo a stampare valori numerici
! Proviamo a eliminare le doppie virgolette
! Priviamo a mettere in sequenza enunciati che contengono
println oppure print
! Verifichiamo sempre i risultati nella console del nostro
ambiente di sviluppo
! Ricordiamoci che ogni enunciato deve terminare con un
punto e virgola. Non tutte le righe del programma, solo gli
enunciati
Programmazione OO e Java 49 Luca Mainetti

Altre prove: errori sintattici, errori run-time
! Facciamo altre prove per familiarizzare con gli errori che
possiamo commettere durante la scrittura del programma
! Errori sintattici: errori derivanti dal fatto che non abbiamo
seguito le regole lessicali oppure le regole di composizione
delle «frasi» Java
! Gli errori sintattici sono evidenziati dal compilatore, ma
prima ancora gli ambienti di sviluppo ci aiutano avvisandoci
in vario modo
! Errori in esecuzione: errori logici (dovuti alla «business
logic») oppure eccezioni
Programmazione OO e Java 50 Luca Mainetti

Progettare algoritmi
! Java ci serve per implementare applicazioni oppure servizi
che sono in grado di eseguire algoritmi
! Qual è la differenza tra applicazione e servizio?
! Un algoritmo è una sequenza di passi
– Non ambigua
– Eseguibile
– Che termini in un tempo finito
! Si distingue tra dominio del problema e dominio della
soluzione
! Nel dominio della soluzione si distingue tra specifica e
implementazione
Programmazione OO e Java 51 Luca Mainetti

Esempio di algoritmo finanziario
! Vogliamo progettare un algoritmo che risponda alla
seguente domanda
Vengono depositati 10.000 dollari in un conto bancario
che fornisce il 5 per cento di interesse annuo. Quanti
anni occorrono perché il saldo del conto arrivi al doppio
dell’importo inziale?
! Diciamo che questa è la descrizione funzionale del compito
nello spazio del problema
! In altri termini è una descrizione in linguaggio naturale dei
requisiti, che utilizza il linguaggio del dominio finanziario
! Come procediamo per spostarci dallo spazio del problema
allo spazio della soluzione?
Programmazione OO e Java 52 Luca Mainetti

Analisi
! Ragioniamo sui dati
che abbiamo nei
requisiti
! Iniziamo con un saldo
E’ una
di 10.000 all’anno 0
rappresentazione
intermedia
ancora non
descritta in un
! Ripetiamo i passi
linguaggio
finché il saldo è minore
comprensibile dal
calcolatore
di 20.000
Programmazione OO e Java 53 Luca Mainetti

Pseudocodice
! Lo pseudocodice è una
descrizione informale
1. Iniziare con anno = 0 e
di una sequenza di saldo = 10.000
2. Ripetere i passi seguenti
passi che risolvono il
finché il saldo è < 20.000
problema
2.1 Aggiungere 1 all’anno
2.2 Calcolare l’interesse
! E’ già parte dello
come saldo * 0.05
spazio della soluzione
2.3 Aggiungere l’interesse
al saldo
! Utilizza il linguaggio
3. Riportare il valore finale
dello spazio del
dell’anno come risposta
problema
Programmazione OO e Java 54 Luca Mainetti