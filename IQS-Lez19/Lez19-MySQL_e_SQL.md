Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Interrogazioni e transazioni nelle basi di dati
Prof. Luca Mainetti
Università del Salento

Argomenti trattati
! Il linguaggio SQL
! La gestione delle transazioni in SQL
! Attenzione: quanto segue è una guida completa a SQL. Noi
procederemo per esempi in MySQL senza necessariamente
affrontare tutti gli argomenti qui esposti. La documentazione
è comunque un valido riferimento per lo svolgimenti di
esercizi, da consultare quando lo si ritiene necessario
Interrogazioni e transazioni nelle basi di dati 2 Luca Mainetti

Interrogazioni e transazioni nelle basi di dati
SQL (STRUCTURED QUERY LANGUAGE)

Linguaggi per DBMS
| Il modello           |              | relazionale   |           | definisce     |              | i concetti  |        | generali |
| -------------------- | ------------ | ------------- | --------- | ------------- | ------------ | ----------- | ------ | -------- |
| ed                   | i vincoli    | per modellare |           | e strutturare |              |             | i dati | di una   |
| certa                | applicazione |               | o dominio |               | d’interesse. |             |        |          |
| Q. Come implementare |              |               |           | il modello    |              | relazionale |        | di un    |
DB all’interno di un RDBMS (Relational DataBase
Management Systems)?
|               | Q.1 | Come costruire  |     | lo schema del DB? |             |                |     |     |
| ------------- | --- | --------------- | --- | ----------------- | ----------- | -------------- | --- | --- |
|               | Q.2 | Come manipolare |     |                   | le istanze? |                |     |     |
| A. Attraverso |     | opportuni       |     | linguaggi         |             | data-oriented! |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Linguaggi per DBMS
| 1. Linguaggi |             |             | basati | sulle        |            | proprietà |     | algebrico/ |     |
| ------------ | ----------- | ----------- | ------ | ------------ | ---------- | --------- | --- | ---------- | --- |
| logiche      | del modello |             |        | relazionale. |            |           |     |            |     |
| Ø Calcolo    |             | relazionale |        |              | sui domini |           |     |            |     |
Ø Algebra relazionale
|     | Π   |       | (σ         |     | (T  |   | T  | ...  | T )) |
| --- | --- | ----- | ---------- | --- | --- | --- | ---- | ------ | ---- |
|     | A   | A ..A | Condizione |     |     | 1   | 2    |        | m    |
|     |     | 1 2   | n          |     |     |     |      |        |      |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Linguaggi per DBMS
2. SQL (Structured Query Language)
| Diverse versioni    |                         | standard del linguaggio: |                        |     |           |
| ------------------- | ----------------------- | ------------------------ | ---------------------- | --- | --------- |
| Ø SQL-86 à          | Costrutti               | base                     |                        |     |           |
| Ø SQL-89 à          | Integrita’ referenziale |                          |                        |     |           |
| Ø SQL-92 (SQL2) à   |                         | Modello                  | relazionale, struttura |     | a livelli |
| Ø SQL:1999 (SQL3) à |                         | Modello                  | ad oggetti             |     |           |
| Ø SQL:2003 (SQL3) à |                         | Nuove                    | parti:                 |     |           |
SQL/JRT, SQL/XML
| Ø SQL:2006 (SQL3) à |     | Estensione |     | di  |     |
| ------------------- | --- | ---------- | --- | --- | --- |
SQL/XML
| Ø SQL:2008 (SQL3) à |     | Lievi | aggiunte |     |     |
| ------------------- | --- | ----- | -------- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il Linguaggio SQL
| SQL          | è                       | un linguaggio |                            |                    | per basi            |             | di dati     |            | fondate |             | sul |
| ------------ | ----------------------- | ------------- | -------------------------- | ------------------ | ------------------- | ----------- | ----------- | ---------- | ------- | ----------- | --- |
| modello      |                         | relazionale.  |                            |                    |                     |             |             |            |         |             |     |
| Valgono      |                         | i concetti    |                            | generali           |                     | del modello |             |            |         | relazionale |     |
| visto        | fin qui, ma con qualche |               |                            |                    |                     |             | differenza: |            |         |             |     |
| Ø Si parla   |                         |               | di tabelle                 | (e non relazioni). |                     |             |             |            |         |             |     |
| Ø Le tabelle |                         |               | possono                    |                    | avere               | righe       |             | duplicate. |         |             |     |
| Ø Il sistema |                         |               | dei vincoli                |                    | e’ piu’ espressivo. |             |             |            |         |             |     |
| Ø Il vincolo |                         |               | di integrita’ referenziale |                    |                     |             |             | (chiave    |         | esterna)    |     |
| e’ meno      |                         |               | stringente.                |                    |                     |             |             |            |         |             |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

SQL Dialects
! Esistono varie implementazioni del linguaggio SQL, I
Dialects:
– Standard
– MySQL
– Microsoft SQLServer
– Oracle
– SQLite
– PostgreSQL
– ….
! Praticamente, ogni RDBMS fornisce un dialect specifico per
SQL
Interrogazioni e transazioni nelle basi di dati 8 Luca Mainetti

SQL Clients
! Per ogni DBMS sono presenti diversi client di accesso ai
DB
! Ad esempio, per MySQL:
– MySQL Workbench
– Sequel Pro
– PhpMyAdmin
– Applicazioni custom
Interrogazioni e transazioni nelle basi di dati 9 Luca Mainetti

Preparazione dell’ambiente di lavoro
! Strumenti Community Edition
– RDBMS: MySQL
– Interfaccia Client: MySQL Workbench
Interrogazioni e transazioni nelle basi di dati 10 Luca Mainetti

Preparazione dell’ambiente di lavoro (cont.)
1. http://dev.mysql.com/downloads/
2. Download:
– MySQL Community Server
– MySQL Workbench
3. Selezionare “No thanks, just start my download”
4. Install&enjoy
5. In Workbench, settare una nuova connessione al server Mysql
ed avviarla
Interrogazioni e transazioni nelle basi di dati 11 Luca Mainetti

Il Linguaggio SQL
| Due componenti     |                            | principali: |        |         |       |          |
| ------------------ | -------------------------- | ----------- | ------ | ------- | ----- | -------- |
| Ø DDL              | (Data Definition Language) |             |        |         |       |          |
| Contiene           | i costrutti                | necessari   |        | per la  |       |          |
| creazione/modifica |                            | dello       | schema |         | della | base di  |
dati.
| Ø DML                             | (Data Manipulation Language) |                       |     |     |          |       |
| --------------------------------- | ---------------------------- | --------------------- | --- | --- | -------- | ----- |
| Contiene                          | i costrutti                  | per le interrogazioni |     |     |          | e di  |
| inserimento/eliminazione/modifica |                              |                       |     |     | di dati. |       |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il Linguaggio SQL
| Due componenti     |                            | principali: |        |         |       |          |
| ------------------ | -------------------------- | ----------- | ------ | ------- | ----- | -------- |
| Ø DDL              | (Data Definition Language) |             |        |         |       |          |
| Contiene           | i costrutti                | necessari   |        | per la  |       |          |
| creazione/modifica |                            | dello       | schema |         | della | base di  |
dati.
| Ø DML                             | (Data Manipulation Language) |                       |     |     |          |       |
| --------------------------------- | ---------------------------- | --------------------- | --- | --- | -------- | ----- |
| Contiene                          | i costrutti                  | per le interrogazioni |     |     |          | e di  |
| inserimento/eliminazione/modifica |                              |                       |     |     | di dati. |       |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

DB di esempio
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto CREATE
| Tramite   | il costrutto | create database, è |     |
| --------- | ------------ | ------------------ | --- |
| possibile | creare       | un nuovo database. |     |
create database NomeDB
[owner=Name]
Ø
| Name è | il nome | del proprietario | del DB. |
| ------ | ------- | ---------------- | ------- |
CREATE DATABASE PROVADB
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto CREATE SCHEMA
| Tramite    | il costrutto            |     | create schema, è |              | possibile |            |
| ---------- | ----------------------- | --- | ---------------- | ------------ | --------- | ---------- |
| costruire  | uno schema              |     | di una           | base di dati |           | (ossia il  |
| collettore | di tabelle/viste/etc).  |     |                  |              |           |            |
create schema NomeSchema
[authorization Nome]
| Ø Nome e’ il |     | nome | del proprietario |     | dello | schema. |
| ------------ | --- | ---- | ---------------- | --- | ----- | ------- |
CREATE SCHEMA SCHEMA_NAME AUTHORIZATION DB_OWNER
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto CREATE TABLE
| Tramite                  |     | il costrutto |         | create table, è |     |       | possibile |     |
| ------------------------ | --- | ------------ | ------- | --------------- | --- | ----- | --------- | --- |
| costruire                |     | una          | tabella | all’interno     |     | dello | schema.   |     |
| create table NomeTabella |     |              |         |                 |     | (     |           |     |
nomeAttributo1 Dominio
[ValDefault][Vincoli]
| nomeAttributo2 Dominio |     |     |     |     | [ValDefault][Vincoli]  |     |     |     |
| ---------------------- | --- | --- | --- | --- | ---------------------- | --- | --- | --- |
…
)
| Per ciascun |         |     | attributo, è         |     | possibile | specificare,  |     |     |
| ----------- | ------- | --- | -------------------- | --- | --------- | ------------- | --- | --- |
| oltre       | al nome |     | e dominio, un valore |     |           | di default    |     | e i |
vincoli.
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

L’operatore IF NOT EXISTS
! Ai costrutti create è possibile aggiungere l’operatore IF NOT
EXISTS
! Serve ad evitare errori dovuti a database, schema e tabelle
già presenti
– CREATE DATABASE IF NOT EXISTS DB_NAME;
– CREATE SCHEMA IF NOT EXISTS DB_SCHEMA;
– CREATE TABLE IF NOT EXISTS DB_TABLE;
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
| In SQL, è         | possibile | associare |                | i seguenti | domini  |
| ----------------- | --------- | --------- | -------------- | ---------- | ------- |
| (elementari) agli |           | attributi | di uno schema. |            |         |
Ø Caratteri
| Ø Tipi numerici |           | esatti       |     |     |     |
| --------------- | --------- | ------------ | --- | --- | --- |
| Ø Tipi numerici |           | approssimati |     |     |     |
| Ø Istanti       | temporali |              |     |     |     |
| Ø Intervalli    | temporali |              |     |     |     |
| Ø Tipo booleano |           |              |     |     |     |
Ø
…
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
| Il dominio |           | character |            | consente |              | di rappresentare |      |
| ---------- | --------- | --------- | ---------- | -------- | ------------ | ---------------- | ---- |
| singoli    | caratteri |           | o stringhe |          | di lunghezza |                  | max  |
fissa.
| character/char  |                        |                 | [varying][(Lunghezza)] |         |                      |     |           |
| --------------- | ---------------------- | --------------- | ---------------------- | ------- | -------------------- | --- | --------- |
| Lunghezza       |                        | non specificata |                        |         | à Singolo            |     | carattere |
| Es. specificare |                        |                 | una                    | stringa | di max 20 caratteri. |     |           |
| Ø               | character varying (20) |                 |                        |         |                      |     |           |
Ø
|     | varchar |     | (20) |     |     |     |     |
| --- | ------- | --- | ---- | --- | --- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
| I tipi numerici |              | esatti | consentono     | di        |        |
| --------------- | ------------ | ------ | -------------- | --------- | ------ |
| rappresentare   |              | valori | esatti, interi | o con una | parte  |
| decimale        | di lunghezza |        | prefissata.    |           |        |
Ø numeric [(Precisione[,Scala])])
Ø decimal [(Precisione[,Scala])])
Ø integer
Ø smallint
Es. numeric(4,2) à
|     |     |     | Intervallo | [-99.99:99.99] |     |
| --- | --- | --- | ---------- | -------------- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
I tipi numerici approssimati consentono di
rappresentare valori reali con rappresentazione
in virgola mobile.
Ø float [(Precisione)]
Ø real
Ø double precision
Es. float(5) à
Mantissa di lunghezza 5.
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
| I domini     | temporali |     | consentono   | di rappresentare |
| ------------ | --------- | --- | ------------ | ---------------- |
| informazioni | temporali |     | o intervalli | di tempo.        |
Ø date [(Precisione)]
Ø time [(Precisione)]
Ø timestamp
| Es. time | (2) à | 21:03:04    |     |     |
| -------- | ----- | ----------- | --- | --- |
| time     | (4) à | 21:03:04:34 |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
| I domini             |     | temporali |     | consentono    |     | di rappresentare |
| -------------------- | --- | --------- | --- | ------------- | --- | ---------------- |
| informazioni         |     | temporali |     | o intervalli  |     | di tempo.        |
| Ø interval FirstUnit |     |           |     | [to LastUnit] |     |                  |
Es. interval month to second
| Il dominio |           | boolean |               | consente | di rappresentare |     |
| ---------- | --------- | ------- | ------------- | -------- | ---------------- | --- |
| valori     | di verità |         | (true/false). |          |                  |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Domini elementari
| Tramite            | il costrutto | domain, l’utente |           | può | costruire |
| ------------------ | ------------ | ---------------- | --------- | --- | --------- |
| un proprio dominio |              | di dati          | a partire | dai | domini    |
elementari.
create domain NomeDominio as TipoDati
|     |     | [Valore            | di default] |     |       |
| --- | --- | ------------------ | ----------- | --- | ----- |
|     |     | [Vincolo] (vedremo |             |     | dopo) |
CREATE DOMAIN Voto AS SMALLINT
|   DEFAULT NULL                         |     |     |     |     |     |
| -------------------------------------- | --- | --- | --- | --- | --- |
|   CHECK ( value >=18 AND value <= 30 ) |     |     |     |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio CREATE
CORSO
Corso Codice NumeroOre DataInizio
PPS 0121 80 22/11/2016
CREATE TABLE CORSO (
CORSO VARCHAR(20),
CODICE VARCHAR(4),
NUMEROORE SMALLINT,
DATAINIZIO DATE
);
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Valori Default
| Per ciascun |          | dominio   |     | o attributo, è        |     |     | possibile |     |
| ----------- | -------- | --------- | --- | --------------------- | --- | --- | --------- | --- |
| specificare |          | un valore |     | di default attraverso |     |     |           | il  |
| costrutto   | default. |           |     |                       |     |     |           |     |
default [valore | user | null]
| Ø valore |     | indica           | un valore |     | del dominio. |        |             |     |
| -------- | --- | ---------------- | --------- | --- | ------------ | ------ | ----------- | --- |
| Ø user   | è   | l’id dell’utente |           |     | che          | esegue | il comando. |     |
| Ø null   | è   | il valore        | null.     |     |              |        |             |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

SQL: Esempio DEFAULT
CORSO
Corso Codice NumeroOre DataInizio
PPS 0121 80 22/11/2017
CREATE TABLE CORSO (
CORSO VARCHAR(20),
CODICE VARCHAR(4),
NUMEROORE SMALLINT DEFAULT 40,
DATAINIZIO DATE
);
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio CREATE DOMAIN
CORSO
Corso Codice NumeroOre DataInizio
Basi di dati 0121 80 26/09/2012
CREATE DOMAIN ORELEZIONE AS SMALLINT DEFAULT 40
CREATE TABLE CORSO (
CORSO VARCHAR(20),
CODICE VARCHAR(4),
NUMEROORE ORELEZIONE,
DATAINIZIO DATE
);
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincoli
| Per ciascun |                   | dominio  | o attributo, è |         | possibile    |            |
| ----------- | ----------------- | -------- | -------------- | ------- | ------------ | ---------- |
| definire    | dei               | vincoli  | che            | devono  | essere       | rispettati |
| da tutte    | le istanze        |          | di quel        | dominio | o attributo. |            |
| Ø Vincoli   | intra-relazionale |          |                |         |              |            |
| Ø vincoli   |                   | generici |                |         |              |            |
Ø
| vincolo |     | not null |     |     |     |     |
| ------- | --- | -------- | --- | --- | --- | --- |
Ø
| vincolo   |                   | unique      |     |     |     |     |
| --------- | ----------------- | ----------- | --- | --- | --- | --- |
| Ø vincolo |                   | primary key |     |     |     |     |
| Ø Vincoli | inter-relazionali |             |     |     |     |     |
| Ø vincolo |                   | references  |     |     |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Clausola CHECK
| Mediante la clausola |         | check                | è possible  |
| -------------------- | ------- | -------------------- | ----------- |
| esprimere            | vincoli | di ennupla           | arbitrari.  |
| NomeAttributo        |         | … check (Condizione) |             |
Ø VOTO SMALLINT CHECK((VOTO>=18) and
(VOTO<=30))
Ø Il vincolo viene valutato ennupla per ennupla.
Ø E’ possibile creare vincoli più complessi
mediante le asserzioni  .
(VEDI DOPO)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio clausola CHECK
IMPIEGATI
Codice Nome Cognome Ufficio
123 Marco Marchi A
CREATE TABLE IMPIEGATI (
CODICE SMALLINT CHECK (CODICE >=0),
NOME VARCHAR(30),
COGNOME VARCHAR(30),
UFFICIO CHARACTER
);
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincolo NOT NULL
| Il vincolo | not null indica |             |                  | che | il valore |     | null non  |
| ---------- | --------------- | ----------- | ---------------- | --- | --------- | --- | --------- |
| e’ ammesso |                 | come valore | dell’attributo.  |     |           |     |           |
Es.   NUMEROORE SMALLINT NOT NULL
| Ø In caso           | di inserimento, l’attributo |           |                    |         |     | deve  | essere |
| ------------------- | --------------------------- | --------- | ------------------ | ------- | --- | ----- | ------ |
| specificato, a meno |                             |           | che                | non sia |     | stato |        |
| specificato         |                             | un valore | di default diverso |         |     |       | dal    |
| valore              | null.                       |           |                    |         |     |       |        |
Es.
NUMEROORE SMALLINT DEFAULT 40 NOT NULL
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincolo UNIQUE
| Il vincolo  |            | unique impone |     |                |     | che           | l’attributo/attributi |        |     |
| ----------- | ---------- | ------------- | --- | -------------- | --- | ------------- | --------------------- | ------ | --- |
| su cui sia  |            | applica       |     | non presentino |     |               | valori                | comuni | in  |
| righe       | differenti |               | à   | ossia          | che | l’attributo/i |                       | siano  | una |
| superchiave |            | della         |     | tabella.       |     |               |                       |        |     |
Due sintassi:
Ø
| Attributo    |     |     | Dominio            |     | [ValDefault] unique |     |     |     |     |
| ------------ | --- | --- | ------------------ | --- | ------------------- | --- | --- | --- | --- |
| Se la chiave |     | è   | un solo attributo. |     |                     |     |     |     |     |
Ø unique(Attributo1, Attributo2, ..)
| Se la chiave |     | è   | composta |     | da piu’ attributi. |     |     |     |     |
| ------------ | --- | --- | -------- | --- | ------------------ | --- | --- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio vincolo UNIQUE
IMPIEGATI
Codice Nome Cognome Ufficio
123 Marco Marchi A
CREATE TABLE IMPIEGATI (
CODICE SMALLINT UNIQUE,
NOME VARCHAR(30),
COGNOME VARCHAR(30),
UFFICIO CHARACTER
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio vincolo UNIQUE (cont.)
|     | Violazione | del vincolo | di chiave! |     |
| --- | ---------- | ----------- | ---------- | --- |
IMPIEGATI
| Codice | Nome     | Cognome     |     | Ufficio |
| ------ | -------- | ----------- | --- | ------- |
| 145    | Michele  | Micheli     |     | B       |
| 145    | Giovanni | Di Giovanni |     | B       |
| 123    | Marco    | Marchi      |     | A       |
CREATE TABLE IMPIEGATI (
CODICE SMALLINT UNIQUE,
…
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio vincolo UNIQUE (cont.)
|     | NON sono | violazioni | del vincolo | di chiave! NULL<>NULL |
| --- | -------- | ---------- | ----------- | --------------------- |
IMPIEGATI
| Codice | Nome     | Cognome     |     | Ufficio |
| ------ | -------- | ----------- | --- | ------- |
| NULL   | Michele  | Micheli     |     | B       |
| NULL   | Giovanni | Di Giovanni |     | B       |
| 123    | Marco    | Marchi      |     | A       |
CREATE TABLE IMPIEGATI (
CODICE SMALLINT UNIQUE,
…
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio vincolo UNIQUE (cont.)
| Esempio: Chiave |     | composta | da due attributi. |     |
| --------------- | --- | -------- | ----------------- | --- |
IMPIEGATI
| Codice | Nome  | Cognome |     | Ufficio |
| ------ | ----- | ------- | --- | ------- |
| 123    | Marco | Marchi  |     | A       |
CREATE TABLE IMPIEGATI (
CODICE SMALLINT NOT NULL,
UFFICIO CHARACTER NOT NULL,
UNIQUE(CODICE, UFFICIO)
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio vincolo UNIQUE (cont.)
IMPIEGATI
Codice Nome Cognome Ufficio
123 Marco Marchi A
CREATE TABLE IMPIEGATI (
CODICE SMALLINT NOT NULL UNIQUE,
UFFICIO CHARACTER NOT NULL UNIQUE,
)
ATTENZIONE, NON SONO EQUIVALENTI!!! (perchè?)
CREATE TABLE IMPIEGATI (
CODICE SMALLINT NOT NULL,
UFFICIO CHARACTER NOT NULL,
UNIQUE(CODICE, UFFICIO)
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincolo PRIMARY KEY
| Il vincolo            |           | primary key impone |        |               |         | che        |        |
| --------------------- | --------- | ------------------ | ------ | ------------- | ------- | ---------- | ------ |
| l’attributo/attributi |           |                    | su     | cui sia       | applica | non        |        |
| presentino            |           | valori             | comuni | in righe      |         | differenti | e non  |
| siano                 | nullià    | ossia              | che    | l’attributo/i |         | siano      | una    |
| chiave                | primaria. |                    |        |               |         |            |        |
Due sintassi:
| Ø Attributo  |     | Dominio              |     | [ValDefault] primary key |     |     |     |
| ------------ | --- | -------------------- | --- | ------------------------ | --- | --- | --- |
| Se la chiave |     | è un solo attributo. |     |                          |     |     |     |
Ø primary key(Attributo1, Attributo2, ..)
| e la chiave |     | è composta |     | da piu’ attributi. |     |     |     |
| ----------- | --- | ---------- | --- | ------------------ | --- | --- | --- |
S
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincolo PRIMARY KEY (cont.)
| Il vincolo               |           |     | primary key impone |                         |        |         |               |          |                 | che        |        |           |        |
| ------------------------ | --------- | --- | ------------------ | ----------------------- | ------ | ------- | ------------- | -------- | --------------- | ---------- | ------ | --------- | ------ |
| l’attributo/attributi    |           |     |                    |                         | su     | cui sia |               | applica  |                 |            | non    |           |        |
| presentino               |           |     | valori             |                         | comuni |         | in righe      |          |                 | differenti |        |           | e non  |
| siano                    | nullià    |     |                    | ossia                   |        | che     | l’attributo/i |          |                 | siano      |        | una       |        |
| chiave                   | primaria. |     |                    |                         |        |         |               |          |                 |            |        |           |        |
| IMPORTANTE: A differenza |           |     |                    |                         |        |         |               |          | di unique       |            |        | e not     |        |
| null che                 |           |     | possono            |                         |        | essere  |               | definiti |                 |            | su più | attributi |        |
| della                    | stessa    |     |                    | tabella, il vincolo     |        |         |               |          | primary key può |            |        |           |        |
| apparire                 |           | una |                    | sola volta per tabella. |        |         |               |          |                 |            |        |           |        |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio Vincolo PRIMARY KEY
| Esempio: Chiave |     | composta | da due attributi. |     |
| --------------- | --- | -------- | ----------------- | --- |
IMPIEGATI
| Codice | Nome  | Cognome |     | Ufficio |
| ------ | ----- | ------- | --- | ------- |
| 123    | Marco | Marchi  |     | A       |
CREATE TABLE IMPIEGATI (
CODICE SMALLINT NOT NULL,
UFFICIO CHARACTER NOT NULL,
PRIMARY KEY (CODICE, UFFICIO)
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincolo References e Foreign Key
| I vincoli           | references      |             |             |          | e foreign key  |                 |             |               |              |            |       |     |
| ------------------- | --------------- | ----------- | ----------- | -------- | -------------- | --------------- | ----------- | ------------- | ------------ | ---------- | ----- | --- |
| consentono          |                 | di definire |             |          |                | dei             | vincoli     |               | di integrità |            |       |     |
| referenziale        |                 | tra         |             | i valori |                | di un attributo |             |               |              |            | nella |     |
| tabella             | in cui è        |             | definito    |          |                | (tabella        |             | interna) ed i |              |            |       |     |
| valori              | di un attributo |             |             |          | in una         |                 | seconda     |               |              | tabella    |       |     |
| (tabella            | esterna).       |             |             |          |                |                 |             |               |              |            |       |     |
| NOTA: L’attributo/i |                 |             |             |          | cui si         | fa              | riferimento |               |              |            | nella |     |
| tabella             | esterna         |             | deve/devono |          |                |                 | essere      |               |              | soggetto/i |       | al  |
| vincolo             | unique.         |             |             |          |                |                 |             |               |              |            |       |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Vincoli References e Foreign Key
| I vincoli  |           | references      |         |          | e foreign key consentono |            |                 |              |            |     | di    |
| ---------- | --------- | --------------- | ------- | -------- | ------------------------ | ---------- | --------------- | ------------ | ---------- | --- | ----- |
| definire   |           | dei             | vincoli |          | di integrità             |            |                 | referenziale |            | tra | i     |
| valori     |           | di un attributo |         |          | nella                    | tabella    |                 | in cui è     | definito   |     |       |
| (tabella   |           | interna) ed i   |         |          | valori                   |            | di un attributo |              | in una     |     |       |
| seconda    |           | tabella         |         | (tabella |                          | esterna).  |                 |              |            |     |       |
| CORSO      |           |                 |         |          |                          |            |                 |              |            |     | ESAME |
|            |           |                 |         |          |                          |            |                 | Corso        | Studente   |     | Voto  |
| Nome       |           |                 | Codice  |          | IdDocente                |            |                 |              |            |     |       |
|            |           |                 |         |          |                          |            |                 | 0121         | 4324235245 |     | 30L   |
| PPS        |           |                 | 0121    |          | 00                       |            |                 |              |            |     |       |
|            |           |                 |         |          |                          |            |                 | 1213         | 4324235245 |     | 25    |
| Fondamenti |           | I               | 1213    |          | 01                       |            |                 |              |            |     |       |
|            |           |                 |         |          |                          |            |                 | 1213         | 9854456565 |     | 18    |
| Sistemi    | Operativi |                 | 1455    |          | 02                       |            |                 |              |            |     |       |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio vincolo References e Foreign Key
| CORSO |     |        |           |       |           | ESAME |
| ----- | --- | ------ | --------- | ----- | --------- | ----- |
| Nome  |     | Codice | IdDocente | Corso | Studente  | Voto  |
| PPS   |     | 0121   | 00        | 0121  | 432423524 | 30L   |
5
| Fondamenti | I   | 1213 | 01  |      |           |     |
| ---------- | --- | ---- | --- | ---- | --------- | --- |
|            |     |      |     | 1213 | 432423524 | 25  |
5
| Sistemi | Operativi | 1455 | 02  |      |           |     |
| ------- | --------- | ---- | --- | ---- | --------- | --- |
|         |           |      |     | 1213 | 985445656 | 18  |
5
CREATE TABLE ESAME (
CORSO VARCHAR(4),
STUDENTE VARCHAR(20),
PRIMARY KEY(CORSO, STUDENTE),
FOREIGN KEY (corso) REFERENCES CORSO(codice) ON DELETE SET NULL
ON UPDATE CASCADE
…
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Violazioni del vincolo di integrità referenziale.
CORSO
ESAME
| Nome       |           | Codice  |              | IDDocente   |       | Corso   |     | Studente   | Voto  |
| ---------- | --------- | ------- | ------------ | ----------- | ----- | ------- | --- | ---------- | ----- |
| PPS        |           | 6464    |              | 00          |       | 0121    |     | 4324235245 | 30L   |
|            |           |         |              |             |       | 1213    |     | 4324235245 | 25    |
| Fondamenti | I         | 1213    |              | 01          |       |         |     |            |       |
|            |           |         |              |             |       | 1213    |     | 9854456565 | 18    |
| Sistemi    | Operativi | 1455    |              | 02          |       |         |     |            |       |
| Q. Che     | accade    |         | se un valore |             | nella | tabella |     | esterna    | viene |
| cancellato |           | o viene |              | modificato? |       |         |     |            |       |
A. Il vincolo di integrità referenziale nella tabella interna
| potrebbe |     | non essere |     | più valido! | Cosa |     | fare? |     |     |
| -------- | --- | ---------- | --- | ----------- | ---- | --- | ----- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Violazioni del vincolo di integrità referenziale.
| E’ possibile |             | associare |         |     |              | azioni  |     | specifiche |               |     |     | da  |     |
| ------------ | ----------- | --------- | ------- | --- | ------------ | ------- | --- | ---------- | ------------- | --- | --- | --- | --- |
| eseguire     | sulla       |           | tabella |     |              | interna |     |            | in caso       |     |     | di  |     |
| violazioni   | del vincolo |           |         |     | di integrità |         |     |            | referenziale. |     |     |     |     |
on (delete | update)
(cascade | set null | set default| no action)
| Ø cascade | à   | elimina/aggiorna |     |     |     |     | righe |     | (della |     | tabella |     |     |
| --------- | --- | ---------------- | --- | --- | --- | --- | ----- | --- | ------ | --- | ------- | --- | --- |
interna)
| Ø set null à    |     |     | setta        | i          | valori | a null |          |     |            |        |     |         |          |
| --------------- | --- | --- | ------------ | ---------- | ------ | ------ | -------- | --- | ---------- | ------ | --- | ------- | -------- |
| Ø set default à |     |     |              | ripristina |        | il     | valore   |     | di default |        |     |         |          |
| Ø no action     |     | à   | non consente |            |        |        | l’azione |     |            |        |     |         |          |
|                 |     |     |              |            |        |        |          |     |            | (sulla |     | tabella | esterna) |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Violazioni del vincolo di integrità referenziale.
CORSO
ESAEI
| Nome |         | Codice | IdDocente | Corso | Studente  | Voto |
| ---- | ------- | ------ | --------- | ----- | --------- | ---- |
| Basi | di dati | 0121   | 00        | 0121  | 432423524 | 30L  |
5
| Programmazione |     | 1213 | 01  |      |           |     |
| -------------- | --- | ---- | --- | ---- | --------- | --- |
|                |     |      |     | 1213 | 432423524 | 25  |
5
| Sistemi | Operativi | 1455 | 02  |      |           |     |
| ------- | --------- | ---- | --- | ---- | --------- | --- |
|         |           |      |     | 1213 | 985445656 | 18  |
5
CREATE TABLE ESAME (
|     | CORSO VARCHAR(4) |     | REFERENCES CORSO(CODICE) |     |     |     |
| --- | ---------------- | --- | ------------------------ | --- | --- | --- |
ON DELETE SET NULL
ON UPDATE CASCADE
STUDENTE VARCHAR(20),
PRIMARY KEY(CORSO, STUDENTE),
…
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Violazioni del vincolo di integrità referenziale.
| E’              | possibile                               | modificare |        | gli              | schemi       | di  | dati |
| --------------- | --------------------------------------- | ---------- | ------ | ---------------- | ------------ | --- | ---- |
| precedentemente |                                         |            | creati | tramite          | le primitive |     | di   |
| alter           | (modifica)                              |            | e drop | (cancellazione). |              |     |      |
| drop            | (schema|domain|table|view) NomeElemento |            |        |                  |              |     |      |
| alter           | NomeTabella                             |            |        |                  |              |     |      |
alter column NomeAttributo
add column NomeAttributo
drop column NomeAttributo
|     | add contraint |     | DefVincolo |     |     |     |     |
| --- | ------------- | --- | ---------- | --- | --- | --- | --- |
…
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il Linguaggio SQL
| Due componenti     |                            | principali: |        |         |       |          |
| ------------------ | -------------------------- | ----------- | ------ | ------- | ----- | -------- |
| Ø DDL              | (Data Definition Language) |             |        |         |       |          |
| Contiene           | i costrutti                | necessari   |        | per la  |       |          |
| creazione/modifica |                            | dello       | schema |         | della | base di  |
dati.
| Ø DML                             | (Data Manipulation Language) |                       |     |     |          |       |
| --------------------------------- | ---------------------------- | --------------------- | --- | --- | -------- | ----- |
| Contiene                          | i costrutti                  | per le interrogazioni |     |     |          | e di  |
| inserimento/eliminazione/modifica |                              |                       |     |     | di dati. |       |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Interrogazioni
| Esempio | di interrogazione |          | (query) à  |     | Recuperare   |     | nome         | e   |
| ------- | ----------------- | -------- | ---------- | --- | ------------ | --- | ------------ | --- |
| cognome | dello             | studente | con numero |     | di matricola |     | pari a 4678… |     |
STUDENTI
| Matricola |         | Nome    |     | Cognome |     | DataNascita |     |     |
| --------- | ------- | ------- | --- | ------- | --- | ----------- | --- | --- |
| 4566      |         | Marco   |     | Rossi   |     | 3/5/1989    |     |     |
| 4678      |         | Michele |     | Bianchi |     | 2/5/1989    |     |     |
| 4900      |         | Antonio |     | Rossi   |     | 14/3/1990   |     |     |
|           | Nome    | Cognome |     |         |     |             |     |     |
|           | Michele | Bianchi |     |         |     |             |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE
| Le                | operazioni |         |     |               | di        | interrogazione |     |         |     |     | vengono |     |
| ----------------- | ---------- | ------- | --- | ------------- | --------- | -------------- | --- | ------- | --- | --- | ------- | --- |
| implementate      |            |         | dal |               | costrutto |                | di  | select. |     |     |         |     |
| select  Attributo |            |         |     | , … Attributo |           |                |     |         |     |     |         |     |
|                   |            |         |     | 1             |           |                | M   |         |     |     |         |     |
| from              |            | Tabella |     | , … ,Tabella  |           |                |     |         |     |     |         |     |
|                   |            |         |     | 1             |           |                | N   |         |     |     |         |     |
where   Condizione
| SEMANTICA: |     |                | Effettua |     |      | il prodotto      |     |        | cartesiano    |          |     | delle |
| ---------- | --- | -------------- | -------- | --- | ---- | ---------------- | --- | ------ | ------------- | -------- | --- | ----- |
| Tabella    | ,   | .., Tabella    |          |     | . Da | queste,          |     | estrai |               | le righe |     | che   |
|            | 1   |                |          |     | N    |                  |     |        |               |          |     |       |
| rispettano |     | la Condizione. |          |     |      | Di quest’ultime, |     |        |               | preleva  |     | solo  |
| le colonne |     | corrispondenti |          |     |      | a: Attributo     |     |        | , …,Attributo |          |     | .     |
|            |     |                |          |     |      |                  |     |        | 1             |          |     | M     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE (cont.)
| Nel               | caso | di      | una | sola        | tabella: |     |             |     |     |     |     |     |
| ----------------- | ---- | ------- | --- | ----------- | -------- | --- | ----------- | --- | --- | --- | --- | --- |
| select  Attributo |      |         |     | , Attributo |          |     | … Attributo |     |     |     |     |     |
|                   |      |         |     | i           |          | j,  |             |     | m   |     |     |     |
| from              |      | Tabella |     |             |          |     |             |     |     |     |     |     |
where   Condizione
|     |     |     |     |     |     | STEP1: Si selezionano |     |            |     | le ennuple    |     | della |
| --- | --- | --- | --- | --- | --- | --------------------- | --- | ---------- | --- | ------------- | --- | ----- |
|     |     |     |     |     |     | tabella               | che | soddisfano |     | la condizione |     | …     |
TABELLA
|     | Attributo |     | …   | Attributo |     | …   | Attributo | ….  |     | Attributo |     |     |
| --- | --------- | --- | --- | --------- | --- | --- | --------- | --- | --- | --------- | --- | --- |
|     |           | 1   |     |           | i   |     |           | j   |     |           | m   |     |
e
1
e
2
e
3
e
4
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE (cont.)
| Nel               | caso | di una     | sola        | tabella:              |             |          |                      |     |
| ----------------- | ---- | ---------- | ----------- | --------------------- | ----------- | -------- | -------------------- | --- |
| select  Attributo |      |            | , Attributo |                       | … Attributo |          |                      |     |
|                   |      |            | i           |                       | j,          |          | m                    |     |
| from              |      | Tabella    |             |                       |             |          |                      |     |
| where             |      | Condizione |             |                       |             |          |                      |     |
|                   |      |            |             | STEP2: Si selezionano |             |          | le colonne/attributi |     |
|                   |      |            |             | specificati           | dalla       | SELECT … |                      |     |
TABELLA
|     | Attributo | …   | Attributo | …   | Attributo | ….  | Attributo |     |
| --- | --------- | --- | --------- | --- | --------- | --- | --------- | --- |
|     |           | 1   |           | i   |           | j   |           | m   |
e
1
e
2
e
3
e
4
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE (cont.)
| Nel               | caso | di una     | sola        | tabella:   |                      |             |       |            |           |     |
| ----------------- | ---- | ---------- | ----------- | ---------- | -------------------- | ----------- | ----- | ---------- | --------- | --- |
| select  Attributo |      |            | , Attributo |            |                      | … Attributo |       |            |           |     |
|                   |      |            | i           |            | j,                   |             |       | m          |           |     |
| from              |      | Tabella    |             |            |                      |             |       |            |           |     |
| where             |      | Condizione |             |            | STEP3: Si costruisce |             |       | la tabella | risultato | …   |
|                   |      |            | Numero      | di colonne |                      | definito    | dalla | clausola   | SELECT    |     |
{
|     |     |     |     |     | Attributo |     | Attributo | Attributo |     |     |
| --- | --- | --- | --- | --- | --------- | --- | --------- | --------- | --- | --- |
|     |     |     |     |     |           | 1   |           | i         | m   |     |
{
|     | Numero   | di righe |     |     |     |     |     |     |     |     |
| --- | -------- | -------- | --- | --- | --- | --- | --- | --- | --- | --- |
|     | definito | dalla    |     |     |     |     |     |     |     |     |
|     | clausola | WHERE    |     |     |     |     |     |     |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE step-by-step
| SELECT | TELEFONO         | AS TEL |     |              |
| ------ | ---------------- | ------ | --- | ------------ |
| FROM   | IMPIEGATI,       | SEDI   |     |              |
| WHERE  | (UFFICIO=UFFNUM) |        | AND | (CODICE=145) |
… COSA FA QUESTA QUERY??
IMPIEGATI
SEDI
| Codice | Nome | Cognome | Ufficio | Stipendio |
| ------ | ---- | ------- | ------- | --------- |
UffNum Telefono
| 123 | Marco | Marchi | A   | 12000 |
| --- | ----- | ------ | --- | ----- |
A 2034333
| 145 | Marco | Bianchi | B   | 24000 |
| --- | ----- | ------- | --- | ----- |
B 2035434
| 167 | Lucia   | Di Lucia | A   | 36000 |
| --- | ------- | -------- | --- | ----- |
| 187 | Giorgio | Rossi    | B   | 12000 |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE step-by-step (cont.)
| SELECT | TELEFONO         | AS TEL   |         | STEP1. Si effettua |        | il prodotto |          |
| ------ | ---------------- | -------- | ------- | ------------------ | ------ | ----------- | -------- |
|        |                  |          |         | cartesiano         | delle  | due tabelle | …        |
| FROM   | IMPIEGATI,       | SEDI     |         |                    |        |             |          |
| WHERE  | (UFFICIO=UFFNUM) |          | AND     | (CODICE=145)       |        |             |          |
| Codice | Nome             | Cognome  | Ufficio | Stipendio          | UffNum |             | Telefono |
| 123    | Marco            | Marchi   | A       | 12000              | A      |             | 2034333  |
| 145    | Marco            | Bianchi  | B       | 24000              | A      |             | 2034333  |
| 167    | Lucia            | Di Lucia | A       | 36000              | A      |             | 2034333  |
| 187    | Giorgio          | Rossi    | B       | 12000              | A      |             | 2034333  |
| 123    | Marco            | Marchi   | A       | 12000              | B      |             | 2035434  |
| 145    | Marco            | Bianchi  | B       | 24000              | B      |             | 2035434  |
| 167    | Lucia            | Di Lucia | A       | 36000              | B      |             | 2035434  |
| 187    | Giorgio          | Rossi    | B       | 12000              | B      |             | 2035434  |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE step-by-step (cont.)
|        |                  |          | STEP2. Si selezionano |              |           | le righe | con      |
| ------ | ---------------- | -------- | --------------------- | ------------ | --------- | -------- | -------- |
| SELECT | TELEFONO         | AS TEL   |                       |              |           |          |          |
|        |                  |          | valori                | comuni       | nelle tue | tabelle  | …        |
| FROM   | IMPIEGATI,       | SEDI     |                       |              |           |          |          |
| WHERE  | (UFFICIO=UFFNUM) |          | AND                   | (CODICE=145) |           |          |          |
| Codice | Nome             | Cognome  | Ufficio               | Stipendio    | UffNum    |          | Telefono |
| 123    | Marco            | Marchi   | A                     | 12000        | A         |          | 2034333  |
| 145    | Marco            | Bianchi  | B                     | 24000        | A         |          | 2034333  |
| 167    | Lucia            | Di Lucia | A                     | 36000        | A         |          | 2034333  |
| 187    | Giorgio          | Rossi    | B                     | 12000        | A         |          | 2034333  |
| 123    | Marco            | Marchi   | A                     | 12000        | B         |          | 2035434  |
| 145    | Marco            | Bianchi  | B                     | 24000        | B         |          | 2035434  |
| 167    | Lucia            | Di Lucia | A                     | 36000        | B         |          | 2035434  |
| 187    | Giorgio          | Rossi    | B                     | 12000        | B         |          | 2035434  |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE step-by-step (cont.)
| SELECT | TELEFONO         | AS TEL   | STEP3. Si selezionano  |              |        | le righe |
| ------ | ---------------- | -------- | ---------------------- | ------------ | ------ | -------- |
|        |                  |          | relative all’impiegato |              | 145    | …        |
| FROM   | IMPIEGATI,       | SEDI     |                        |              |        |          |
| WHERE  | (UFFICIO=UFFNUM) |          | AND                    | (CODICE=145) |        |          |
| Codice | Nome             | Cognome  | Ufficio                | Stipendio    | UffNum | Telefono |
| 123    | Marco            | Marchi   | A                      | 12000        | A      | 2034333  |
| 145    | Marco            | Bianchi  | B                      | 24000        | A      | 2034333  |
| 167    | Lucia            | Di Lucia | A                      | 36000        | A      | 2034333  |
| 187    | Giorgio          | Rossi    | B                      | 12000        | A      | 2034333  |
| 123    | Marco            | Marchi   | A                      | 12000        | B      | 2035434  |
| 145    | Marco            | Bianchi  | B                      | 24000        | B      | 2035434  |
| 167    | Lucia            | Di Lucia | A                      | 36000        | B      | 2035434  |
| 187    | Giorgio          | Rossi    | B                      | 12000        | B      | 2035434  |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE step-by-step (cont.)
| SELECT | TELEFONO         | AS TEL   | STEP4. Si seleziona |              |          | la colonna |
| ------ | ---------------- | -------- | ------------------- | ------------ | -------- | ---------- |
|        |                  |          | dell’attributo      |              | Telefono | …          |
| FROM   | IMPIEGATI,       | SEDI     |                     |              |          |            |
| WHERE  | (UFFICIO=UFFNUM) |          | AND                 | (CODICE=145) |          |            |
| Codice | Nome             | Cognome  | Ufficio             | Stipendio    | UffNum   | Telefono   |
| 123    | Marco            | Marchi   | A                   | 12000        | A        | 2034333    |
| 145    | Marco            | Bianchi  | B                   | 24000        | A        | 2034333    |
| 167    | Lucia            | Di Lucia | A                   | 36000        | A        | 2034333    |
| 187    | Giorgio          | Rossi    | B                   | 12000        | A        | 2034333    |
| 123    | Marco            | Marchi   | A                   | 12000        | B        | 2035434    |
| 145    | Marco            | Bianchi  | B                   | 24000        | B        | 2035434    |
| 167    | Lucia            | Di Lucia | A                   | 36000        | B        | 2035434    |
| 187    | Giorgio          | Rossi    | B                   | 12000        | B        | 2035434    |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE: esempio 1
| Esempio1. |          |     | Selezionare  | i   | nomi | degli | impiegati |
| --------- | -------- | --- | ------------ | --- | ---- | ----- | --------- |
| che       | lavorano |     | nell’ufficio | A.  |      |       |           |
IMPIEGATI
| Codice |     | Nome | Cognome | Ufficio | Stipendio |     |     |
| ------ | --- | ---- | ------- | ------- | --------- | --- | --- |
Nome
| 123 |     | Marco | Marchi | A   | 15000 |     |     |
| --- | --- | ----- | ------ | --- | ----- | --- | --- |
Marco
| 125 |     | Michele | Monti | B   | 18000 |     |     |
| --- | --- | ------- | ----- | --- | ----- | --- | --- |
Antonio
| 134 |     | Antonio | Verdi | A   | 25000 |     |     |
| --- | --- | ------- | ----- | --- | ----- | --- | --- |
Giorgio
| 156 |     | Giorgio | Rossi | A   | 32000 |     |     |
| --- | --- | ------- | ----- | --- | ----- | --- | --- |
SELECT NOME FROM IMPIEGATI WHERE (UFFICIO=“A”)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE: esempio 2
| Esempio2. |            | Selezionare |        | i codici |      | degli  | impiegati |
| --------- | ---------- | ----------- | ------ | -------- | ---- | ------ | --------- |
| che       | guadagnano |             | più di | 20000    | euro | annui. |           |
IMPIEGATI
| Codice |     | Nome | Cognome | Ufficio | Stipendio |     |     |
| ------ | --- | ---- | ------- | ------- | --------- | --- | --- |
Nome
| 123 |     | Marco | Marchi | A   | 15000 |     |     |
| --- | --- | ----- | ------ | --- | ----- | --- | --- |
Antonio
| 125 |     | Michele | Monti | B   | 18000 |     |     |
| --- | --- | ------- | ----- | --- | ----- | --- | --- |
Giorgio
| 134 |     | Antonio | Verdi | A   | 25000 |     |     |
| --- | --- | ------- | ----- | --- | ----- | --- | --- |
| 156 |     | Giorgio | Rossi | A   | 32000 |     |     |
SELECT NOME FROM IMPIEGATI WHERE (STIPENDIO>20000)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT-FROM-WHERE: esempio 3
| Esempio3.  |     | Selezionare |          | nomi | e cognomi    | degli |     |
| ---------- | --- | ----------- | -------- | ---- | ------------ | ----- | --- |
| impiegati  |     | che         | lavorano |      | nell’ufficio | B     | e   |
| guadagnano |     | più di      | 20000    | euro | annui.       |       |     |
IMPIEGATI
| Codice | Nome    | Cognome |     | Ufficio | Stipendio |     |     |
| ------ | ------- | ------- | --- | ------- | --------- | --- | --- |
| 123    | Marco   | Marchi  |     | A       | 15000     |     |     |
| 125    | Michele | Monti   |     | B       | 18000     |     |     |
| 134    | Antonio | Verdi   |     | A       | 25000     |     |     |
Nome Cognome
| 156 | Giorgio | Rossi |     | A   | 32000 |     |     |
| --- | ------- | ----- | --- | --- | ----- | --- | --- |
SELECT NOME,COGNOME FROM IMPIEGATI WHERE ((STIPENDIO>20000)
AND (UFFICIO=“B”))
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

I costrutti SELECT, FROM, WEHERE: esempio (cont.)
| SELECT | TELEFONO         | AS TEL |     |              |
| ------ | ---------------- | ------ | --- | ------------ |
| FROM   | IMPIEGATI,       | SEDI   |     |              |
| WHERE  | (UFFICIO=UFFNUM) |        | AND | (CODICE=145) |
STEP5. Si costruisce il risultato
finale …
TEL
2035434
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto WHERE
| La             | clausola    |        | where     |           | specifica |               | quali |              | righe   |           | delle |
| -------------- | ----------- | ------ | --------- | --------- | --------- | ------------- | ----- | ------------ | ------- | --------- | ----- |
| tabelle        |             | devono | comparire |           |           | nel risultato |       |              | finale. |           |       |
| La             | condizione  |        |           | della     | clausola  |               | può   |              |         | contenere |       |
| un’espressione |             |        |           | booleana, |           | o             | una   | combinazione |         |           |       |
| di             | espressioni |        |           | mediante  |           | gli operatori |       |              |         | and,      | or,   |
not.
| SELECT |     | CODICE    |                    |     |     |     |     |     |     |     |     |
| ------ | --- | --------- | ------------------ | --- | --- | --- | --- | --- | --- | --- | --- |
| FROM   |     | IMPIEGATI |                    |     |     |     |     |     |     |     |     |
| WHERE  |     |           | NOT((NOME=“Marco”) |     |     |     |     |     |     |     | AND |
(UFFICIO=“A”))
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto WHERE: le Wildcard
| Nella    |     | clausola |     |     | where,      |     |     | è   | possibile |     |            | fare |     | confronti |     | tra |
| -------- | --- | -------- | --- | --- | ----------- | --- | --- | --- | --------- | --- | ---------- | ---- | --- | --------- | --- | --- |
| stringhe |     | usando   |     |     | l’operatore |     |     |     | like      | e   | l’utilizzo |      | di  | wildcard: |     |     |
à
| _   | carattere |     |     | arbitrario |     |     |     |     |     |     |     |     |     |     |     |     |
| --- | --------- | --- | --- | ---------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
à
| %          |     | sequenza  |            |       | di caratteri |           |           | arbitraria. |         |             |       |      |     |           |     |     |
| ---------- | --- | --------- | ---------- | ----- | ------------ | --------- | --------- | ----------- | ------- | ----------- | ----- | ---- | --- | --------- | --- | --- |
| In questo  |     |           | modo,      |       | è            | possibile |           |             | trovare |             | tutte |      | le  | stringhe  |     | che |
| rispettano |     |           | un         | certo |              | pattern.  |           |             | Es:     | selezionare |       |      |     | il codice |     | di  |
| tutti      | gli | impiegati |            |       | il           | cui       | nome      |             | inizi   |             | per   | ‘M’, |     | abbia     | una | ‘r’ |
| come       |     | terzo     | carattere, |       |              |           | e termini |             | per     |             | ‘o’.  |      |     |           |     |     |
| SELECT     |     | CODICE    |            |       | FROM         |           | IMPIEGATI |             |         |             |       |      |     |           |     |     |
| WHERE      |     | (NOME     |            |       | LIKE         | ‘M_R%O’)  |           |             |         |             |       |      |     |           |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto WHERE: l’operatore IN
| Nella       | clausola |                |          | where, |       | l’operatore |           |       |     | in      | consente   | di  |
| ----------- | -------- | -------------- | -------- | ------ | ----- | ----------- | --------- | ----- | --- | ------- | ---------- | --- |
| verificare  |          | l’appartenenza |          |        |       | ad          | un        | certo |     | insieme | di valori. |     |
| Es. Trovare |          |                | i codici |        | degli |             | impiegati |       |     | il cui  | stipendio  | sia |
| compreso    |          | tra            | i 24000  |        | ed    | i 34000     |           | euro  |     | annui.  |            |     |
IMPIEGATI
| Codice |     |     | Nome  |     | Cognome |     | Ufficio |     | Stipendio |     |     |     |
| ------ | --- | --- | ----- | --- | ------- | --- | ------- | --- | --------- | --- | --- | --- |
| 123    |     |     | Marco |     | Marchi  |     | A       |     | 15000     |     |     |     |
Nome
| 125 |     |     | Michele |     | Monti |     | B   |     | 18000 |     |     | Antonio |
| --- | --- | --- | ------- | --- | ----- | --- | --- | --- | ----- | --- | --- | ------- |
| 134 |     |     | Antonio |     | Verdi |     | A   |     | 25000 |     |     | Giorgio |
| 156 |     |     | Giorgio |     | Rossi |     | A   |     | 32000 |     |     |         |
SELECT NOME FROM IMPIEGATI WHERE STIPENDIO IN (24000,34000)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto WHERE: valori NULL
| Q. Cosa | accade  | nella   | clausola |           | where | in caso | di valori |     |
| ------- | ------- | ------- | -------- | --------- | ----- | ------- | --------- | --- |
| NULL…   | Vengono | inclusi | nel      | risultato |       | finale? | NO!       |     |
IMPIEGATI
| Codice | Nome    | Cognome |     | Ufficio |     | Stipendio |     |         |
| ------ | ------- | ------- | --- | ------- | --- | --------- | --- | ------- |
| 123    | Marco   | Marchi  |     | A       |     | 15000     |     | Nome    |
| 125    | Michele | Monti   |     | B       |     | 18000     |     | Giorgio |
| 134    | Antonio | Verdi   |     | A       |     | NULL      |     |         |
| 156    | Giorgio | Rossi   |     | A       |     | 32000     |     |         |
SELECT NOME FROM IMPIEGATI WHERE (STIPENDIO > 20000)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto WHERE: gli operatori IS NULL e IS NOT NULL
| In generale, |      | SQL       | utilizza | una     | logica | a tre  | valori: | true |
| ------------ | ---- | --------- | -------- | ------- | ------ | ------ | ------- | ---- |
| (T), false   | (F), | unknown   |          | (U).    |        |        |         |      |
| Esistono     | gli  | operatori |          | IS NULL | ed     | IS NOT | NULL.   |      |
IMPIEGATI
| Codice | Nome  |     | Cognome |     | Ufficio | Stipendio |     |     |
| ------ | ----- | --- | ------- | --- | ------- | --------- | --- | --- |
| 123    | Marco |     | Marchi  |     | A       | 15000     |     |     |
Nome
| 125 | Michele |     | Monti |     | B   | 18000 |     |     |
| --- | ------- | --- | ----- | --- | --- | ----- | --- | --- |
Antonio
| 134 | Antonio |     | Verdi |     | A   | NULL  |     | Giorgio |
| --- | ------- | --- | ----- | --- | --- | ----- | --- | ------- |
| 156 | Giorgio |     | Rossi |     | A   | 32000 |     |         |
SELECT NOME FROM IMPIEGATI WHERE ((STIPENDIO > 20000)
OR (STIPENDIO IS NULL))
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT: il selettore *
| La clausola |             |     | select |        | specifica |           | quali | colonne | delle     |
| ----------- | ----------- | --- | ------ | ------ | --------- | --------- | ----- | ------- | --------- |
| righe       | selezionate |     |        | devono |           | comparire |       | nel     | risultato |
finale.
| L’asterisco |     |     | (*) | indica |     | tutte | le  | colonne | della |
| ----------- | --- | --- | --- | ------ | --- | ----- | --- | ------- | ----- |
tabella.
| SELECT |     | *              | FROM | IMPIEGATI |     |     |               |     |     |
| ------ | --- | -------------- | ---- | --------- | --- | --- | ------------- | --- | --- |
| WHERE  |     | (NOME=“Marco”) |      |           |     | AND | (UFFICIO=“A”) |     |     |
IMPIEGATI
|     | Codice |     | Nome |     | Cognome |     | Ufficio | Stipendi |     |
| --- | ------ | --- | ---- | --- | ------- | --- | ------- | -------- | --- |
o
|     | 123 |     | Marco |     | Marchi |     | A   | 15000 |     |
| --- | --- | --- | ----- | --- | ------ | --- | --- | ----- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT: l’operatore AS
| E’ possibile |                | ridenominare |              | le  | colonne     | del risultato |
| ------------ | -------------- | ------------ | ------------ | --- | ----------- | ------------- |
| di una       | query          | attraverso   | il costrutto |     | as.         |               |
| SELECT       | NOME           | as Name,     | Cognome      |     | as LastName |               |
| FROM         | IMPIEGATI      |              |              |     |             |               |
| WHERE        | (NOME=“Marco”) |              |              |     |             |               |
IMPIEGATI
| Codice | Nome | Cognome | Ufficio | Stipendio |     |     |
| ------ | ---- | ------- | ------- | --------- | --- | --- |
Name LastName
| 123 | Marco | Marchi | A   | 12000 |     |     |
| --- | ----- | ------ | --- | ----- | --- | --- |
Marco Marchi
| 145 | Marco | Bianchi | B   | 24000 |     |     |
| --- | ----- | ------- | --- | ----- | --- | --- |
Marco Bianchi
| 167 | Lucia | Di Lucia | C   | 36000 |     |     |
| --- | ----- | -------- | --- | ----- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto SELECT: espressioni aritmetiche
| E’         | possibile      |      |        | usare |              | espressioni |     |     |     | aritmetiche |
| ---------- | -------------- | ---- | ------ | ----- | ------------ | ----------- | --- | --- | --- | ----------- |
| (semplici) |                | sui  | valori |       | degli        | attributi   |     | di  | una | SELECT.     |
| SELECT     |                | NOME | as     | Name, | Stipendio/12 |             |     |     | as  | SalaryM     |
| FROM       | IMPIEGATI      |      |        |       |              |             |     |     |     |             |
| WHERE      | (NOME=“Marco”) |      |        |       |              |             |     |     |     |             |
IMPIEGATI
| Codice |     | Nome | Cognome |     | Ufficio |     | Stipendio |     |     |     |
| ------ | --- | ---- | ------- | --- | ------- | --- | --------- | --- | --- | --- |
Name SalaryM
| 123 |     | Marco | Marchi |     | A   |     | 12000 |     |     |     |
| --- | --- | ----- | ------ | --- | --- | --- | ----- | --- | --- | --- |
Marco 1000
| 145 |     | Marco | Bianchi |     | B   |     | 24000 |     |     |     |
| --- | --- | ----- | ------- | --- | --- | --- | ----- | --- | --- | --- |
Marco 2000
| 167 |     | Lucia | Di  | Lucia | C   |     | 36000 |     |     |     |
| --- | --- | ----- | --- | ----- | --- | --- | ----- | --- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto FROM
| La clausola  |                | from        | specifica    |       | la lista    | delle | tabelle     | cui   |
| ------------ | -------------- | ----------- | ------------ | ----- | ----------- | ----- | ----------- | ----- |
| si deve      | accedere       |             | (nel         | caso  | #tabelle>1, |       | si effettua |       |
| il prodotto  |                | cartesiano  |              | delle | stesse).    |       |             |       |
| E’ possibile |                | specificare |              | degli | alias       | per   | i nomi      | delle |
| tabelle,     | mediante       |             | il costrutto |       | as:         |       |             |       |
| SELECT       | CODICE         |             |              |       |             |       |             |       |
| FROM         | IMPIEGATI      |             | AS           | I     |             |       |             |       |
| WHERE        | (NOME=“MARCO”) |             |              |       |             |       |             |       |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto DISTINCT
| ATTENZIONE: Il risultato |     |            |       |       |      |            | di una | query SQL  |
| ------------------------ | --- | ---------- | ----- | ----- | ---- | ---------- | ------ | ---------- |
| potrebbe                 |     |            | avere | righe |      | duplicate! |        |            |
| SELECT                   |     | NOME       |       | AS    | NAME |            |        |            |
| FROM                     |     | IMPIEGATI  |       |       | AS   | I          |        |            |
| WHERE                    |     | (STIPENDIO |       |       |      | <30000)    |        |            |
IMPIEGATI
|     | Codice |     | Nome |     | Cognome |     | Ufficio | Stipendio |
| --- | ------ | --- | ---- | --- | ------- | --- | ------- | --------- |
Name
|     | 123 |     | Marco |     | Marchi |     | A   | 12000 |
| --- | --- | --- | ----- | --- | ------ | --- | --- | ----- |
Marco
|     | 145 |     | Marco |     | Bianchi |     | B   | 24000 |
| --- | --- | --- | ----- | --- | ------- | --- | --- | ----- |
Marco
|     | 167 |     | Lucia |     | Di  | Lucia | C   | 36000 |
| --- | --- | --- | ----- | --- | --- | ----- | --- | ----- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto DISTINCT (cont.)
| Il costrutto |     | distinct       |        | (nella  | select)      |     | consente | di  |
| ------------ | --- | -------------- | ------ | ------- | ------------ | --- | -------- | --- |
| rimuovere    |     | i duplicati    |        | nel     | risultato.   |     |          |     |
| Il costrutto |     | all            | (nella | select) |              | NON | rimuove  | i   |
| duplicati    |     | (comportamento |        |         | di default). |     |          |     |
| SELECT       |     | DISTINCT       | NOME   | AS      | NAME         |     |          |     |
Name
| FROM | IMPIEGATI |     | AS I |     |     |     |     |     |
| ---- | --------- | --- | ---- | --- | --- | --- | --- | --- |
Marco
| WHERE | (STIPENDIO |     | >20000) |     |     |     |     |     |
| ----- | ---------- | --- | ------- | --- | --- | --- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

La notazione tabella.attributo
| Q. Che | accade    | se  | le tabelle |         | della | clausola | from |
| ------ | --------- | --- | ---------- | ------- | ----- | -------- | ---- |
| hanno  | attributi | con | nomi       | uguali? |       |          |      |
| SELECT | TELEFONO  | AS  | TEL        |         |       |          |      |
???? ERRORE!!!
| FROM  | IMPIEGATI,        | SEDI |     |     |              |     |     |
| ----- | ----------------- | ---- | --- | --- | ------------ | --- | --- |
| WHERE | (UFFICIO=UFFICIO) |      |     | AND | (CODICE=145) |     |     |
IMPIEGATI
SEDI
| Codice | Nome    | Cognome  | Ufficio | Stipendio |     |         |          |
| ------ | ------- | -------- | ------- | --------- | --- | ------- | -------- |
|        |         |          |         |           |     | Ufficio | Telefono |
| 123    | Marco   | Marchi   | A       | 12000     |     |         |          |
|        |         |          |         |           |     | A       | 2034333  |
| 145    | Marco   | Bianchi  | B       | 24000     |     |         |          |
|        |         |          |         |           |     | B       | 2035434  |
| 167    | Lucia   | Di Lucia | A       | 36000     |     |         |          |
| 187    | Giorgio | Rossi    | B       | 12000     |     |         |          |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

La notazione tabella.attributo (cont.)
| In questi                 |            | casi,                            | si può     |     | utilizzare |          | la notazione    |     |
| ------------------------- | ---------- | -------------------------------- | ---------- | --- | ---------- | -------- | --------------- | --- |
| NomeTabella.NomeAttributo |            |                                  |            |     |            | per      | far riferimento |     |
| ad un                     | attributo  |                                  | in maniera |     | non        | ambigua. |                 |     |
| SELECT                    |            | TELEFONO                         | AS TEL     |     |            |          |                 |     |
| FROM                      | IMPIEGATI, |                                  | SEDI       |     |            |          |                 |     |
| WHERE                     |            | (IMPIEGATI.UFFICIO=SEDI.UFFICIO) |            |     |            |          |                 | AND |
(CODICE=145)
| SELECT |                       | TELEFONO | AS TEL |      |     |     |              |     |
| ------ | --------------------- | -------- | ------ | ---- | --- | --- | ------------ | --- |
| FROM   | IMPIEGATI             |          | AS I,  | SEDI | AS  | S   |              |     |
| WHERE  | (I.UFFICIO=S.UFFICIO) |          |        |      |     | AND | (CODICE=145) |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Alias
| Nella | clausola    |         | where  |          | possono |       | comparire |     | più istanze |
| ----- | ----------- | ------- | ------ | -------- | ------- | ----- | --------- | --- | ----------- |
| della | stessa      | tabella |        | mediante |         | gli   | alias     | …   |             |
| Es.   | Selezionare |         | i nomi |          | dei     | nonni | di Matteo |     | Bianchi.    |
GENITORI
|     | Nome     |     | Cognome |     |     | NomeGen |     | Cognome | Gen |
| --- | -------- | --- | ------- | --- | --- | ------- | --- | ------- | --- |
|     | Matteo   |     | Bianchi |     |     | Michele |     | Bianchi |     |
|     | Michele  |     | Bianchi |     |     | Gianni  |     | Bianchi |     |
|     | Matteo   |     | Bianchi |     |     | Lucia   |     | Rossi   |     |
|     | Lucia    |     | Rossi   |     |     | Sara    |     | Rossi   |     |
|     | Nicola   |     | Verdi   |     |     | Simone  |     | Verdi   |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Alias (cont.)
???? ERRORE!!!
| SELECT |           | NOME,                            | COGNOME  |     |     |     |
| ------ | --------- | -------------------------------- | -------- | --- | --- | --- |
| FROM   | GENITORI, |                                  | GENITORI |     |     |     |
| WHERE  |           | (GENITORI.NOME=GENITORI.NOMEGEN) |          |     |     | …   |
GENITORI
|     | Nome     |     | Cognome | NomeGen | CognomeGen |     |
| --- | -------- | --- | ------- | ------- | ---------- | --- |
|     | Matteo   |     | Bianchi | Michele | Bianchi    |     |
|     | Michele  |     | Bianchi | Gianni  | Bianchi    |     |
|     | Matteo   |     | Bianchi | Lucia   | Rossi      |     |
|     | Lucia    |     | Rossi   | Sara    | Rossi      |     |
|     | Nicola   |     | Verdi   | Simone  | Verdi      |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Alias (cont.)
| SELECT                     | G2.NOMEGEN, |                      | G2.COGNOMEGEN |                        |       |     |     |
| -------------------------- | ----------- | -------------------- | ------------- | ---------------------- | ----- | --- | --- |
| FROM                       | GENITORI    | AS G1,               | GENITORI      |                        | AS G2 |     |     |
| WHERE                      |             | (G1.NOMEGEN=G2.NOME) |               |                        |       |     | AND |
| (G1.COGNOMEGEN=G2.COGNOME) |             |                      |               |                        |       |     | AND |
| (G1.NOME=“MATTEO”)         |             |                      | AND           | (G1.COGNOME=“BIANCHI”) |       |     |     |
GENITORI
|     | Nome     | Cognome |     | NomeGen |     | CognomeGen |     |
| --- | -------- | ------- | --- | ------- | --- | ---------- | --- |
|     | Matteo   | Bianchi |     | Michele |     | Bianchi    |     |
|     | Michele  | Bianchi |     | Gianni  |     | Bianchi    |     |
|     | Matteo   | Bianchi |     | Lucia   |     | Rossi      |     |
|     | Lucia    | Rossi   |     | Sara    |     | Rossi      |     |
|     | Nicola   | Verdi   |     | Simone  |     | Verdi      |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto JOIN
! Anziché scrivere i predicati di join nella clausola WHERE, è
possibile “costruire” una joined table direttamente nella clausola
FROM
SELECT *
FROM studente AS s
JOIN esame AS e ON s.matricola=e.matricola;
Interrogazioni e transazioni nelle basi di dati 81 Luca Mainetti

Il costrutto JOIN
! Con un inner join può succedere che alcune righe di una delle
tabelle in gioco non vengano incluse nel risultato in quanto non
esiste una riga corrispondente nell’altra tabella che soddisfi la
condizione specificata.
! Per ovviare a ciò si può utilizzare un outer join che rimpiazza
l’informazione mancante con dei valori NULL.
! Esistono quindi diversi tipi di JOIN:
– INNER: default, non include tuple che non soddisfino la condizione
– LEFT [OUTER] : estende le tuple del primo operando
– RIGHT [OUTER]: estende le tuple del secondo operando ¬ Il join
completo le estende tutte
– FULL [OUTER]: le estende tutte le tuple
Interrogazioni e transazioni nelle basi di dati 82 Luca Mainetti

Il costrutto ORDER BY
| Il costrutto |     | order        |           | by                   | consente |             | di ordinare |         | le  |
| ------------ | --- | ------------ | --------- | -------------------- | -------- | ----------- | ----------- | ------- | --- |
| righe        | del | risultato    |           | di un’interrogazione |          |             |             | in base | al  |
| valore       | di  | un attributo |           | specificato.         |          |             |             |         |     |
| order        |     | by           | Attributo |                      |          | [asc|desc], |             |         | …,  |
1
| Attributo |     | [asc|desc] |     |     |     |     |     |     |     |
| --------- | --- | ---------- | --- | --- | --- | --- | --- | --- | --- |
N
SELECT *
FROM IMPIEGATI
|     |     |     |     |     | Deve | comparire |     |     |     |
| --- | --- | --- | --- | --- | ---- | --------- | --- | --- | --- |
WHERE (UFFICIO=“A”)
|     |     |     |     |     | sempre |     | dopo | la  |     |
| --- | --- | --- | --- | --- | ------ | --- | ---- | --- | --- |
ORDER BY STIPENDIO
|     |     |     |     |     | clausola |     | where! |     |     |
| --- | --- | --- | --- | --- | -------- | --- | ------ | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Esempio
| Supponiamo |       |     | di voler  |     | scrivere    |          | una | query        | per | contare |     |
| ---------- | ----- | --- | --------- | --- | ----------- | -------- | --- | ------------ | --- | ------- | --- |
| il numero  |       | di  | Impiegati |     | che         | lavorano |     | nell’ufficio |     | A.      |     |
| Problema:  |       | La  | SELECT    |     | vista       | fin      | qui | opera        | a   | livello | di  |
| tuple,     | e non |     | a livello |     | di colonne. |          | ..  |              |     |         |     |
IMPIEGATI
Da questa
| Codice |     | Nome |     | Cognome |     | Ufficio | Stipendio |     | colonna |     |     |
| ------ | --- | ---- | --- | ------- | --- | ------- | --------- | --- | ------- | --- | --- |
dovremmo
| 123 |     | Marco   |     | Marchi   |     | A   | 12000 |     |          |          |     |
| --- | --- | ------- | --- | -------- | --- | --- | ----- | --- | -------- | -------- | --- |
|     |     |         |     |          |     |     |       |     | estrarre | un solo  |     |
| 145 |     | Marco   |     | Bianchi  |     | B   | 24000 |     | valore!  |          |     |
| 167 |     | Lucia   |     | Di Lucia |     | A   | 36000 |     |          |          |     |
| 187 |     | Giorgio |     | Rossi    |     | B   | 12000 |     |          |          |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati
| Gli       | operatori |                           |           |       |     | aggregati |     |                       |       | si                 | applicano  |         |       | a   |
| --------- | --------- | ------------------------- | --------- | ----- | --- | --------- | --- | --------------------- | ----- | ------------------ | ---------- | ------- | ----- | --- |
| gruppi    |           |                           | di        | tuple |     | (e        | non |                       | tupla |                    | per        | tupla), |       | e   |
| producono |           |                           |           | come  |     | risultato |     |                       | un    |                    | solo       | valore. |       |     |
| Vengono   |           |                           | in genere |       |     | inseriti  |     |                       | nella | select, e valutati |            |         |       |     |
| DOPO      |           | la clausola               |           |       |     | where     |     | e from.               |       |                    |            |         |       |     |
| count     |           | (* | [distinct|all] Lista |           |       |     |           |     |                       |       |                    | Attributi) |         |       |     |
| *  à      | si        | applica                   |           |       | su  | tutti     | gli | attributi, in pratica |       |                    |            |         | conta | il  |
| numero    |           |                           | di righe  |       | …   |           |     |                       |       |                    |            |         |       |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati (cont.)
| Gli       | operatori |           | aggregati | si      | applicano |         | a   |
| --------- | --------- | --------- | --------- | ------- | --------- | ------- | --- |
| gruppi    | di        | tuple     | (e non    | tupla   | per       | tupla), | e   |
| producono |           | come      | risultato | un solo |           | valore. |     |
| Ø sum     | Lista     | Attributi |           |         |           |         |     |
| Ø avg     | Lista     | Attributi |           |         |           |         |     |
| Ø min     | Lista     | Attributi |           |         |           |         |     |
| Ø max     | Lista     | Attributi |           |         |           |         |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati
Sintassi Generale:
sum
max
min
SELECT OP(Attributo)
avg
| FROM | ListaTabelle |     |     |     |     |
| ---- | ------------ | --- | --- | --- | --- |
count count(*)
WHERE Condizione
STEP 0: Si considerano le tabelle indicate nella clausola FROM
| T   |     |     |     | T   |     |
| --- | --- | --- | --- | --- | --- |
| 1   |     |     |     | N   |     |
T
| …   | … … |     |     | …   | … … |
| --- | --- | --- | --- | --- | --- |
2
| …   | … … | …   | … … | …   | … … |
| --- | --- | --- | --- | --- | --- |
|     |     | …   | … … |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati (cont.)
| Sintassi | Generale: |     |     |     |     |
| -------- | --------- | --- | --- | --- | --- |
sum
max
min
| SELECT | OP(Attributo) |     |     |     |     |
| ------ | ------------- | --- | --- | --- | --- |
avg
| FROM | ListaTabelle |     |     |     |     |
| ---- | ------------ | --- | --- | --- | --- |
count
count(*)
| WHERE               | Condizione |             |            |       |          |
| ------------------- | ---------- | ----------- | ---------- | ----- | -------- |
| STEP 1: Si effettua |            | il prodotto | cartesiano | delle | tabelle. |
| …                   | …          | …           |            |       |          |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni aggregate step-by-step
Sintassi Generale:
sum
max
min
SELECT OP(Attributo)
avg
FROM ListaTabelle
count count(*)
WHERE Condizione
STEP 2: Si selezionano le righe che soddisfano la condizione del WHERE.
… … …
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni aggregate step-by-step (cont.)
| Sintassi |     | Generale: |     |
| -------- | --- | --------- | --- |
sum
max
min
| SELECT | OP(Attributo) |     |     |
| ------ | ------------- | --- | --- |
avg
| FROM | ListaTabelle |     |     |
| ---- | ------------ | --- | --- |
count count(*)
| WHERE | Condizione |     |     |
| ----- | ---------- | --- | --- |
STEP 3: Si considera l’Attributo della SELECT e si applica l’operatore
| aggregato | su tutti | i valori | della colonna. |
| --------- | -------- | -------- | -------------- |
| …         | …        | …        |                |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni aggregate step-by-step (cont.)
Sintassi Generale:
sum
max
min
SELECT OP(Attributo)
avg
FROM ListaTabelle
count count(*)
WHERE Condizione
STEP 4: Dalla colonna si calcola un solo valore come risultato della query
…
Se non si usa l’operatore
…
AS, la colonna risultato
non ha un nome…
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati: esempio
| Es.      | Contare |     | il numero    |     | di         | strutturati |     | che |
| -------- | ------- | --- | ------------ | --- | ---------- | ----------- | --- | --- |
| lavorano |         | nel | Dipartimento |     | di Fisica. |             |     |     |
STRUTTURATI
| Codice | Nome |     | Cognom | Tipo | Dipartimento |     | Stipendio |     |
| ------ | ---- | --- | ------ | ---- | ------------ | --- | --------- | --- |
e
| 123 | Marco   |     | Marchi   | Associato   | Chimica     |     | 20000 |     |
| --- | ------- | --- | -------- | ----------- | ----------- | --- | ----- | --- |
| 124 | Michele |     | Micheli  | Associato   | Fisica      |     | 20000 |     |
| 125 | Lucia   |     | Di Lucia | Ordinario   | Fisica      |     | 30000 |     |
| 126 | Dario   |     | Rossi    | Ordinario   | Informatica |     | 32000 |     |
| 127 | Mario   |     | Rossi    | Ricercatore | Informatica |     | 15000 |     |
| 129 | Michele |     | Bianchi  | Associato   | Fisica      |     | 20000 |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati: esempio (cont.)
| SELECT           | COUNT(*)                | AS CONTATORE |
| ---------------- | ----------------------- | ------------ |
| FROM STRUTTURATI |                         |              |
| WHERE            | (DIPARTIMENTO=“FISICA”) |              |
Contatore
2
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati: esempio (cont.)
| Es.   | Contare     | la somma         | complessiva |            | degli | stipendi |
| ----- | ----------- | ---------------- | ----------- | ---------- | ----- | -------- |
| degli | strutturati | del dipartimento |             | di Fisica. |       |          |
STRUTTURATI
| Codice | Nome    | Cognome  | Tipo        | Dipartimento |     | Stipendio |
| ------ | ------- | -------- | ----------- | ------------ | --- | --------- |
| 123    | Marco   | Marchi   | Associato   | Chimica      |     | 20000     |
| 124    | Michele | Micheli  | Associato   | Fisica       |     | 20000     |
| 125    | Lucia   | Di Lucia | Ordinario   | Fisica       |     | 30000     |
| 126    | Dario   | Rossi    | Ordinario   | Informatica  |     | 32000     |
| 127    | Mario   | Rossi    | Ricercatore | Informatica  |     | 15000     |
| 129    | Michele | Bianchi  | Associato   | Fisica       |     | 20000     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati: esempio (cont.)
| SELECT           | SUM(STIPENDIO)          | AS TOTALE |
| ---------------- | ----------------------- | --------- |
| FROM STRUTTURATI |                         |           |
| WHERE            | (DIPARTIMENTO=“FISICA”) |           |
Totale
70000
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe
| Es.       | Estrarre |     | codice |     | e stipendio |     | del  | professore |     |
| --------- | -------- | --- | ------ | --- | ----------- | --- | ---- | ---------- | --- |
| associato |          | che | ha     | lo  | stipendio   | più | alto | ...        |     |
ERRORE!
| SELECT |             | CODICE,           |     | MAX(STIPENDIO) |     |     |     |     |     |
| ------ | ----------- | ----------------- | --- | -------------- | --- | --- | --- | --- | --- |
| FROM   | STRUTTURATI |                   |     |                |     |     |     |     |     |
| WHERE  |             | (TIPO=“ASSOCIATO) |     |                |     |     |     |     |     |
L’operatore aggregato restituisce un solo valore, mentre la prima parte della select
| restituisce                   | un valore |     | per ogni | tupla | selezionata!!! |          |     |       |      |
| ----------------------------- | --------- | --- | -------- | ----- | -------------- | -------- | --- | ----- | ---- |
| COME FARE? Con interrogazioni |           |     |          |       |                | annidate |     | (vedi | dopo |
…)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Operatori |              | di query      |     | visti     | fin   | qui: |                |            |          |      |
| --------- | ------------ | ------------- | --- | --------- | ----- | ---- | -------------- | ---------- | -------- | ---- |
| Ø         | SELECT       | ATTRIBUTI     |     |           | FROM  |      | WHERE          |            | à Valuta |      |
|           | i valori     | di ciascuna   |     |           | riga  | in   | isolamento.    |            |          |      |
| Ø         | SELECT       | OP(ATTRIBUTI) |     |           |       |      | FROM           |            | WHERE    | à    |
|           | Valuta       | i valori      |     | delle     | righe |      | corrispondenti |            |          | alle |
|           | colonne      | della         |     | SELECT    |       | in   | modo           | aggregato. |          |      |
| Q.        | Possibilita’ |               | di  | combinare |       |      | i due          | approcci?  |          |      |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Operatori |              |          | di  | query                            |              | visti     | fin   | qui:          |                |            |          |      |
| --------- | ------------ | -------- | --- | -------------------------------- | ------------ | --------- | ----- | ------------- | -------------- | ---------- | -------- | ---- |
| Ø         | SELECT       |          |     | ATTRIBUTI                        |              |           | FROM  |               | WHERE          |            | à Valuta |      |
|           | i valori     |          | di  | ciascuna                         |              |           | riga  | in            | isolamento.    |            |          |      |
|           |              | Estrarre |     |                                  | informazioni |           |       | aggregate da  |                |            |          |      |
| Ø         | SELECT       |          |     | OP(gArTuTppRiIdBiU rTigIh)e…FROM |              |           |       |               |                |            | WHERE    | à    |
|           | Valuta       |          | i   | valori                           |              | delle     | righe |               | corrispondenti |            |          | alle |
|           | colonne      |          |     | della                            |              | SELECT    |       | in            | modo           | aggregato. |          |      |
| Q.        | Possibilita’ |          |     |                                  | di           | combinare |       |               | i due          | approcci?  |          |      |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Es.           | Contare | il numero  |     | di strutturati |     | (ricercatori |
| ------------- | ------- | ---------- | --- | -------------- | --- | ------------ |
| + professori) |         | di ciascun |     | dipartimento.  |     |              |
STRUTTURATI
| Codice | Nome | Cognom | Tipo |     | Dipartimento | Stipendio |
| ------ | ---- | ------ | ---- | --- | ------------ | --------- |
e
| 123 | Marco   | Marchi   | Associato   |     | Chimica     | 20000 |
| --- | ------- | -------- | ----------- | --- | ----------- | ----- |
| 124 | Michele | Micheli  | Associato   |     | Fisica      | 20000 |
| 125 | Lucia   | Di Lucia | Ordinario   |     | Fisica      | 30000 |
| 126 | Dario   | Rossi    | Ordinario   |     | Informatica | 32000 |
| 127 | Mario   | Rossi    | Ricercatore |     | Informatica | 15000 |
| 129 | Michele | Bianchi  | Associato   |     | Fisica      | 20000 |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Es.           | Contare | il numero  |     | di strutturati |     | (ricercatori |
| ------------- | ------- | ---------- | --- | -------------- | --- | ------------ |
| + professori) |         | di ciascun |     | dipartimento.  |     |              |
STRUTTURATI
| Codice | Nome | Cognom | Tipo |     | Dipartimento | Stipendio |
| ------ | ---- | ------ | ---- | --- | ------------ | --------- |
e
| 123 | Marco | Marchi | Associato |     | Chimica | 20000 |
| --- | ----- | ------ | --------- | --- | ------- | ----- |
RISULTATO
| 124 | Michele      | Micheli  | Associato |     | Fisica | 20000 |
| --- | ------------ | -------- | --------- | --- | ------ | ----- |
|     | Dipartimento | Numero   |           |     |        |       |
| 125 | Lucia        | Di Lucia | Ordinario |     | Fisica | 30000 |
Chimica 1
| 126 | Dario | Rossi | Ordinario |     | Informatica | 32000 |
| --- | ----- | ----- | --------- | --- | ----------- | ----- |
Fisica 3
| 127 | Mario       | Rossi   | Ricercatore |     | Informatica | 15000 |
| --- | ----------- | ------- | ----------- | --- | ----------- | ----- |
|     | Informatica |         | 2           |     |             |       |
| 129 | Michele     | Bianchi | Associato   |     | Fisica      | 20000 |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Es.           | Contare | il numero  |     | di strutturati |     | (ricercatori |
| ------------- | ------- | ---------- | --- | -------------- | --- | ------------ |
| + professori) |         | di ciascun |     | dipartimento.  |     |              |
STRUTTURATI
| Codice | Nome | Cognom | Tipo |     | Dipartimento | Stipendio |
| ------ | ---- | ------ | ---- | --- | ------------ | --------- |
e
Soluzione 1:
|     | SELECT | COUNT(*)    |     | AS  | NUMERO |     |
| --- | ------ | ----------- | --- | --- | ------ | --- |
|     | FROM   | STRUTTURATI |     |     |        |     |
Numero
6
NON FA QUANTO RICHIESTO!!!
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Es.           | Contare |     | il numero  |     | di strutturati |     | (ricercatori |
| ------------- | ------- | --- | ---------- | --- | -------------- | --- | ------------ |
| + professori) |         |     | di ciascun |     | dipartimento.  |     |              |
STRUTTURATI
| Codice | Nome |     | Cognom | Tipo |     | Dipartimento | Stipendio |
| ------ | ---- | --- | ------ | ---- | --- | ------------ | --------- |
e
| Soluzione |             | 2:       |     |     |                     |     |     |
| --------- | ----------- | -------- | --- | --- | ------------------- | --- | --- |
| SELECT    |             | COUNT(*) |     | AS  | NUMERO,DIPARTIMENTO |     |     |
| FROM      | STRUTTURATI |          |     |     |                     |     |     |
QUERY ERRATA!!!
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| Es.           | Contare | il numero  |     | di strutturati |     | (ricercatori |
| ------------- | ------- | ---------- | --- | -------------- | --- | ------------ |
| + professori) |         | di ciascun |     | dipartimento.  |     |              |
STRUTTURATI
| Codice | Nome | Cognom | Tipo |     | Dipartimento | Stipendio |
| ------ | ---- | ------ | ---- | --- | ------------ | --------- |
e
Soluzione 3:
|     | SELECT           | COUNT(*)                |     | AS  | NUMERO |     |
| --- | ---------------- | ----------------------- | --- | --- | ------ | --- |
|     | FROM STRUTTURATI |                         |     |     |        |     |
|     | WHERE            | (Dipartimento=‘Fisica’) |     |     |        |     |
Numero
| Come faccio | a generalizzare | questa | query? |     |     |     |
| ----------- | --------------- | ------ | ------ | --- | --- | --- |
3
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| L’operatore    |                 |                 | di raggruppamento |        |                      |        |                      | consente       |        |            |     | di  |
| -------------- | --------------- | --------------- | ----------------- | ------ | -------------------- | ------ | -------------------- | -------------- | ------ | ---------- | --- | --- |
| dividere       |                 | la              | tabella           |        | in                   |        | gruppi,              |                |        | ognuno     |     |     |
| caratterizzata |                 |                 | da un             | valore |                      | comune |                      | dell’attributo |        |            |     |     |
| specificato    |                 | nell’operatore. |                   |        |                      |        |                      |                |        |            |     |     |
| SELECT         | ListaAttributi1 |                 |                   |        |                      |        |                      |                |        |            |     |     |
|                |                 |                 |                   |        | ListaAttributi1 deve |        |                      |                | essere |            | un  |     |
| FROM           | ListaTabelle    |                 |                   |        |                      |        |                      |                |        |            |     |     |
|                |                 |                 |                   |        | sottoinsieme         |        | di ListaAttributi2,  |                |        |            |     |     |
| WHERE          | Condizione      |                 |                   |        | puo’ contenere       |        |                      | operatori      |        | aggregati! |     |     |
| GROUPBY        |                 | ListaAttributi2 |                   |        |                      |        |                      |                |        |            |     |     |
| Ogni           | gruppo          |                 | produce           | una    |                      | sola   | riga                 |                | nel    | risultato  |     |     |
finale!
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe (cont.)
| SELECT | DIPARTIMENTO | AS  | DIP, | COUNT(*) | AS  |
| ------ | ------------ | --- | ---- | -------- | --- |
NUMERO
| FROM STRUTTURATI |              |     |     |     |     |
| ---------------- | ------------ | --- | --- | --- | --- |
| GROUPBY          | DIPARTIMENTO |     |     |     |     |
DIP Numero
Chimica 1
Fisica 3
Informatica 2
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe step-by-step
| SELECT           | DIPARTIMENTO |     | AS DIP, | COUNT(*) | AS NUMERO |
| ---------------- | ------------ | --- | ------- | -------- | --------- |
| FROM STRUTTURATI |              |     |         |          |           |
| GROUPBY          | DIPARTIMENTO |     |         |          |           |
STEP1: Partizionamento della tabella
STRUTTURATI
| Codice | Nome | Cognom | Tipo | Dipartimento | Stipendio |
| ------ | ---- | ------ | ---- | ------------ | --------- |
e
| 123 | Marco   | Marchi   | Associato   | Chimica     | 20000 |
| --- | ------- | -------- | ----------- | ----------- | ----- |
| 124 | Michele | Micheli  | Associato   | Fisica      | 20000 |
| 125 | Lucia   | Di Lucia | Ordinario   | Fisica      | 30000 |
| 126 | Dario   | Rossi    | Ordinario   | Informatica | 32000 |
| 127 | Mario   | Rossi    | Ricercatore | Informatica | 15000 |
| 129 | Michele | Bianchi  | Associato   | Fisica      | 20000 |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe step-by-step
| SELECT           | DIPARTIMENTO |     | AS DIP, | COUNT(*) | AS NUMERO |
| ---------------- | ------------ | --- | ------- | -------- | --------- |
| FROM STRUTTURATI |              |     |         |          |           |
| GROUPBY          | DIPARTIMENTO |     |         |          |           |
STEP1: Partizionamento della tabella
| Codice | Nome    | Cognome  | Tipo        | Dipartimento | Stipendio |
| ------ | ------- | -------- | ----------- | ------------ | --------- |
| 123    | Marco   | Marchi   | Associato   | Chimica      | 20000     |
| Codice | Nome    | Cognome  | Tipo        | Dipartimento | Stipendio |
| 124    | Michele | Micheli  | Associato   | Fisica       | 20000     |
| 125    | Lucia   | Di Lucia | Ordinario   | Fisica       | 30000     |
| 129    | Michele | Bianchi  | Associato   | Fisica       | 20000     |
| Codice | Nome    | Cognome  | Tipo        | Dipartimento | Stipendio |
| 126    | Dario   | Rossi    | Ordinario   | Informatica  | 32000     |
| 127    | Mario   | Rossi    | Ricercatore | Informatica  | 15000     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe step-by-
step
| SELECT           | DIPARTIMENTO |     | AS DIP,           | COUNT(*) |              | AS NUMERO |        |
| ---------------- | ------------ | --- | ----------------- | -------- | ------------ | --------- | ------ |
| FROM STRUTTURATI |              |     |                   |          |              |           |        |
|                  |              |     | STEP2: Si applica |          | la select su | ciascun   | gruppo |
| GROUPBY          | DIPARTIMENTO |     |                   |          |              |           |        |
Codice Nome CoDginpoamrtimenTtiopo NumDeriopartimento Stipendio
e
|        |       | Chimica | 1         |              |     |           |     |
| ------ | ----- | ------- | --------- | ------------ | --- | --------- | --- |
| 123    | Marco | Marchi  | Associato | Chimica      |     | 20000     |     |
| Codice | Nome  | Cognom  | Tipo      | Dipartimento |     | Stipendio |     |
e
|        |         | Dipartimento | Numero    |              |     |           |     |
| ------ | ------- | ------------ | --------- | ------------ | --- | --------- | --- |
| 124    | Michele | Micheli      | Associato | Fisica       |     | 20000     |     |
|        |         | Fisica       | 3         |              |     |           |     |
| 125    | Lucia   | Di Lucia     | Ordinario | Fisica       |     | 30000     |     |
| 129    | Michele | Bianchi      | Associato | Fisica       |     | 20000     |     |
| Codice | Nome    | Cognom       | Tipo      | Dipartimento |     | Stipendio |     |
e
|     |       | Dipartimento | Numero      |             |     |       |     |
| --- | ----- | ------------ | ----------- | ----------- | --- | ----- | --- |
| 126 | Dario | Rossi        | Ordinario   | Informatica |     | 32000 |     |
|     |       | Informatica  | 2           |             |     |       |     |
| 127 | Mario | Rossi        | Ricercatore | Informatica |     | 15000 |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Gli operatori aggregati su gruppi di righe step-by-step
| SELECT           | DIPARTIMENTO | AS  | DIP,                 | COUNT(*) | AS           | NUMERO |
| ---------------- | ------------ | --- | -------------------- | -------- | ------------ | ------ |
| FROM STRUTTURATI |              |     |                      |          |              |        |
| GROUPBY          | DIPARTIMENTO |     |                      |          |              |        |
|                  |              |     | STEP3: Si costruisce |          | il risultato | finale |
Dip Numero
Chimica 1
Fisica 3
Informatica 2
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING
| Attenzione! Nella |     |       | SELECT possono |     |       |          | comparire |     | solo un  |
| ----------------- | --- | ----- | -------------- | --- | ----- | -------- | --------- | --- | -------- |
| sottoinsieme      |     | degli | attributi      |     | della | clausola |           |     |          |
GROUPBY
| oppure | operatori |     | aggregati. |             |     |             |     |               |     |
| ------ | --------- | --- | ---------- | ----------- | --- | ----------- | --- | ------------- | --- |
|        |           |     |            | Come faccio |     | ad estrarre |     | 1 sola riga?? |     |
STRUTTURATI
| Codice | Nome |     | Cognom | Tipo |     | Dipartimento |     |     | Stipendio |
| ------ | ---- | --- | ------ | ---- | --- | ------------ | --- | --- | --------- |
e
| 123    | Marco       |          | Marchi  | Associato |           | Fisica |     |         | 20000 |
| ------ | ----------- | -------- | ------- | --------- | --------- | ------ | --- | ------- | ----- |
| 124    | Michele     |          | Micheli | Associato |           | Fisica |     |         | 20000 |
| SELECT | NOME,       | COUNT(*) |         |           | AS NUMERO |        |     |         |       |
| FROM   | STRUTTURATI |          |         |           |           |        |     | ERRORE! |       |
GROUPBY DIPARTIMENTO
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

|              | Il costrutto |     |          | HAVING (cont.) |         |     |             |     |     |
| ------------ | ------------ | --- | -------- | -------------- | ------- | --- | ----------- | --- | --- |
| E’ possibile | filtrare     |     | i gruppi |                | in base | a   | condizioni, |     |     |
| attraverso   | il costrutto |     | having.  |                |         |     |             |     |     |
SELECT ListaAttributi1
…
| GROUPBY ListaAttributi2 |     |     |     |     |     |     |     |     |     |
| ----------------------- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
HAVING Condizione
| Ø clausola |     | à   | valutata |     | riga | per | riga. |     |     |
| ---------- | --- | --- | -------- | --- | ---- | --- | ----- | --- | --- |
where
| Ø clausola | having              |     | à   |           | valutata |           | su  | ciascun |     |
| ---------- | ------------------- | --- | --- | --------- | -------- | --------- | --- | ------- | --- |
| gruppo,    | contiene            |     |     | operatori |          | aggregati |     |         | o   |
| condizioni | su ListaAttributi2. |     |     |           |          |           |     |         |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING step-by-step
Sintassi Generale:
SELECT ListaAttributi1
FROM ListaTabelle
WHERE Condizione
|     |     |     | STEP0: Prodotto | cartesiano | delle tabelle |
| --- | --- | --- | --------------- | ---------- | ------------- |
GROUPBY ListaAttributi2 + Estrazione delle righe che rispettano
|     |     |     | la condizione | della clausola | WHERE |
| --- | --- | --- | ------------- | -------------- | ----- |
HAVING Condizione
| …   | …   | …   |     |     |     |
| --- | --- | --- | --- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING step-by-step
| Sintassi | Generale:       |     |
| -------- | --------------- | --- |
| SELECT   | ListaAttributi1 |     |
| FROM     | ListaTabelle    |     |
| WHERE    | Condizione      |     |
| GROUPBY  | ListaAttributi2 |     |
| HAVING   | Condizione      |     |
STEP1: Partizionamento della tabella
| …   | …   | …   |
| --- | --- | --- |
| …   | …   | …   |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING step-by-step
| Sintassi | Generale:       |     |
| -------- | --------------- | --- |
| SELECT   | ListaAttributi1 |     |
| FROM     | ListaTabelle    |     |
| WHERE    | Condizione      |     |
| GROUPBY  | ListaAttributi2 |     |
| HAVING   | Condizione      |     |
STEP2: Selezione dei gruppi
| …   | …   | …   |
| --- | --- | --- |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING step-by-step
Sintassi Generale:
SELECT ListaAttributi1
FROM ListaTabelle
WHERE Condizione
GROUPBY ListaAttributi2
HAVING Condizione
| STEP3: Selezione |     | dei | valori | delle colonne |     | o   |     |
| ---------------- | --- | --- | ------ | ------------- | --- | --- | --- |
…
| esecuzione             | degli | operatori | aggregati |         | su ciascuno |     | dei |
| ---------------------- | ----- | --------- | --------- | ------- | ----------- | --- | --- |
| gruppi, e composizione |       |           | della     | tabella | finale.     |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING: esempio
| Es.    | Estrarre |     | il nome     | dei | dipartimenti |           | che | hanno |
| ------ | -------- | --- | ----------- | --- | ------------ | --------- | --- | ----- |
| almeno |          | due | strutturati | nel | suo          | organico. |     |       |
STRUTTURATI
| Codice |     | Nome | Cognom | Tipo |     | Dipartimento | Stipendio |     |
| ------ | --- | ---- | ------ | ---- | --- | ------------ | --------- | --- |
e
| 123 |     | Marco   | Marchi   | Associato   |     | Chimica     | 20000 |     |
| --- | --- | ------- | -------- | ----------- | --- | ----------- | ----- | --- |
| 124 |     | Michele | Micheli  | Associato   |     | Fisica      | 20000 |     |
| 125 |     | Lucia   | Di Lucia | Ordinario   |     | Fisica      | 30000 |     |
| 126 |     | Dario   | Rossi    | Ordinario   |     | Informatica | 32000 |     |
| 127 |     | Mario   | Rossi    | Ricercatore |     | Informatica | 15000 |     |
| 129 |     | Michele | Bianchi  | Associato   |     | Fisica      | 20000 |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Il costrutto HAVING: esempio
| SELECT           | DIPARTIMENTO |     | AS DIP |
| ---------------- | ------------ | --- | ------ |
| FROM STRUTTURATI |              |     |        |
| GROUPBY          | DIPARTIMENTO |     |        |
| HAVING           | COUNT(*)     | > 2 |        |
DIP
Fisica
Informatica
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Uno statement SQL completo
| Costrutto | select | nella | sua | forma più |
| --------- | ------ | ----- | --- | --------- |
generale.
SELECT ListaAttributi
FROM ListaTabelle
WHERE Condizione
GROUPBY AttributiRaggruppamento
| HAVING  | CondizioniGruppi          |     |     |     |
| ------- | ------------------------- | --- | --- | --- |
| ORDERBY | ListaAttributiOrdinamento |     |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni insiemistiche
| Es.       | Estrarre |               | nome | e cognome    |     | di tutto    |     | il  |
| --------- | -------- | ------------- | ---- | ------------ | --- | ----------- | --- | --- |
| personale |          | universitario |      | (strutturati |     | + tecnici). |     |     |
STRUTTURATI
| Codic | Nome    | Cognom   | Ruolo      | TECNICI |         |        |         |     |
| ----- | ------- | -------- | ---------- | ------- | ------- | ------ | ------- | --- |
| e     |         | e        |            |         |         |        |         |     |
|       |         |          |            | Codic   | Nome    | Cognom | Livello |     |
| 123   | Marco   | Marchi   | Associato  | e       |         | e      |         |     |
|       |         |          |            | 445     | Michele | Marini | 5       |     |
| 124   | Michele | Micheli  | Ordinario  |         |         |        |         |     |
| 125   | Lucia   | Di Lucia | Ricercator | 356     | Daniele | Marini | 6       |     |
e
|     |         |         |           | 154 | Giovann | Bianchi  | 5   |     |
| --- | ------- | ------- | --------- | --- | ------- | -------- | --- | --- |
| 126 | Dario   | Rossi   | Ordinario |     | a       |          |     |     |
| 127 | Mario   | Rossi   | Ordinario | 156 | Lucia   | Di Lucia | 4   |     |
| 129 | Michele | Bianchi | Associato |     |         |          |     |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni insiemistiche (cont.)
| In            | SQL, | è   | possibile   | effettuare |          |     | operazioni    |
| ------------- | ---- | --- | ----------- | ---------- | -------- | --- | ------------- |
| insiemistiche |      |     | tra tabelle | o in       | generale |     | tra risultati |
di SELECT:
| Ø   | UNION  |     |     |     |     |     |     |
| --- | ------ | --- | --- | --- | --- | --- | --- |
[ALL]
| Ø   | INTERSECT  |     |     |     |     |     |     |
| --- | ---------- | --- | --- | --- | --- | --- | --- |
[ALL]
| Ø   | EXCEPT  |     |     |     |     |     |     |
| --- | ------- | --- | --- | --- | --- | --- | --- |
[ALL]
| Gli         | attributi | della                 | SELECT devono |     |        | avere | tipi di dato |
| ----------- | --------- | --------------------- | ------------- | --- | ------ | ----- | ------------ |
| compatibili |           | e (possibilmente) gli |               |     | stessi |       | nomi.        |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni insiemistiche (cont.)
| Es.       | Estrarre |               | nome | e cognome    |      | di tutto  | il  |
| --------- | -------- | ------------- | ---- | ------------ | ---- | --------- | --- |
| personale |          | universitario |      | (strutturati | +    | tecnici). |     |
|           |          |               |      |              | Nome | Cognom    |     |
e
SELECT NOME, COGNOME
|     |     |     |     |     | Marco | Marchi |     |
| --- | --- | --- | --- | --- | ----- | ------ | --- |
FROM STRUTTURATI
|       |     |     |     |     | Michele | Micheli  |     |
| ----- | --- | --- | --- | --- | ------- | -------- | --- |
| UNION |     |     |     |     | Lucia   | Di Lucia |     |
|       |     |     |     |     | Dario   | Rossi    |     |
SELECT NOME, COGNOME
|     |     |     |     |     | Mario | Rossi |     |
| --- | --- | --- | --- | --- | ----- | ----- | --- |
FROM TECNICI
|     |     |     |     |     | Michele | Bianchi |     |
| --- | --- | --- | --- | --- | ------- | ------- | --- |
|     |     |     |     |     | Michele | Marini  |     |
|     |     |     |     |     | …       | …       |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni insiemistiche (cont.)
| Es. | Estrarre | nome  | e cognome |     | degli    | strutturati |      |
| --- | -------- | ----- | --------- | --- | -------- | ----------- | ---- |
| che | hanno    | degli | omonimi   | che | lavorano |             | come |
tecnici ...
SELECT NOME, COGNOME
|     |     |     |     |     | Nome | Cognome |     |
| --- | --- | --- | --- | --- | ---- | ------- | --- |
FROM STRUTTURATI
|     |     |     |     |     | Lucia | Di  | Lucia |
| --- | --- | --- | --- | --- | ----- | --- | ----- |
INTERSECT
SELECT NOME, COGNOME
FROM TECNICI
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Operazioni insiemistiche (cont.)
| Attenzione. |     | Gli attributi | delle |     |     | nelle | due |
| ----------- | --- | ------------- | ----- | --- | --- | ----- | --- |
SELECT
| tabelle | devono | avere | tipi | compatibili |     | …   |     |
| ------- | ------ | ----- | ---- | ----------- | --- | --- | --- |
SELECT RUOLO
FROM STRUTTURATI
ERRORE!
UNION
|                |     |     | STRUTTURATO.Ruolo |     |               | e’ una | stringa |
| -------------- | --- | --- | ----------------- | --- | ------------- | ------ | ------- |
| SELECT LIVELLO |     |     | TECNICI.Livello   |     | e’ un intero. |        |         |
FROM TECNICI
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze
| Oltre    | ad        | i comandi    |          | di    | interrogazione, |            |          |        | la parte |     |
| -------- | --------- | ------------ | -------- | ----- | --------------- | ---------- | -------- | ------ | -------- | --- |
| DML      | definisce |              | anche    |       | le              | operazioni |          |        | per      | la  |
| modifica |           | dell’istanza |          | della |                 | base       | di dati. |        |          |     |
| Ø insert |           | à inserisce  |          |       | una             | o più      | righe.   |        |          |     |
| Ø delete |           | à cancella   |          |       | una             | o più      | righe.   |        |          |     |
| Ø update |           | à            | aggiorna |       | un              | attributo  |          | o più. |          |     |
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze: INSERT
| E’ possibile |         | inserire      | una    | riga      | esplicitando |          | i   |
| ------------ | ------- | ------------- | ------ | --------- | ------------ | -------- | --- |
| valori       | degli   | attributi     | oppure | estraendo |              | le righe |     |
| da altre     | tabelle | del database. |        |           |              |          |     |
Ø
| insert |     | into NomeTabella |     |     |     |     |     |
| ------ | --- | ---------------- | --- | --- | --- | --- | --- |
[ListaAttributi] values (ListaValori)
INSERT INTO IMPIEGATI(Codice, Nome,
Cognome, Ufficio) values
(‘8’,‘Vittorio’,’Rossi’,’A’)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze: INSERT
| E’ possibile |         | inserire      | una    | riga      | esplicitando |          | i   |
| ------------ | ------- | ------------- | ------ | --------- | ------------ | -------- | --- |
| valori       | degli   | attributi     | oppure | estraendo |              | le righe |     |
| da altre     | tabelle | del database. |        |           |              |          |     |
Ø
| insert |     | into NomeTabella |     |     |     |     |     |
| ------ | --- | ---------------- | --- | --- | --- | --- | --- |
[ListaAttributi] values (ListaValori)
INSERT INTO IMPIEGATI(Codice, Nome,
Cognome) values(‘8’,‘Vittorio’
|     |     |     |     |     | Ufficio | à   | non  |
| --- | --- | --- | --- | --- | ------- | --- | ---- |
,’Rossi’)
specificato,
NULL
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze: INSERT
| E’ possibile |         | inserire         |               | una    | riga      | esplicitando |          | i   |
| ------------ | ------- | ---------------- | ------------- | ------ | --------- | ------------ | -------- | --- |
| valori       | degli   | attributi        |               | oppure | estraendo |              | le righe |     |
| da altre     | tabelle |                  | del database. |        |           |              |          |     |
| Ø insert     |         | into NomeTabella |               |        |           | SQLSelect    |          |     |
INSERT INTO IMPIEGATI
(Codice,Nome,Cognome,Ufficio) (
SELECT *
FROM IMPIEGATICOMUNE
)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze: DELETE
| E’         | possibile     | cancellare   |            | tutte            | le righe |       | che |
| ---------- | ------------- | ------------ | ---------- | ---------------- | -------- | ----- | --- |
| soddisfano |               | una          | condizione | (cancella        |          | tutto | se  |
| non        | specificata). |              |            |                  |          |       |     |
| Ø          | delete        | from Tabella |            | where Condizione |          |       |     |
DELETE FROM IMPIEGATI
DELETE FROM IMPIEGATI WHERE (UFFICIO=“A”)
DELETE FROM TABELLA WHERE NOME IN (
SELECT NOME FROM IMPIEGATICOMUNE)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze: UPDATE
| E’ possibile | aggiornare |         | il contenuto |            | di uno | o più |
| ------------ | ---------- | ------- | ------------ | ---------- | ------ | ----- |
| attributi    | di una     | tabella | che          | rispettano | una    | certa |
condizione.
Ø update NomeTabella
set attributo=expr|SELECT|null|default
[where Condizione]
UPDATE IMPIEGATI SET NOME=“Mario” WHERE
(CODICE=5)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Comandi di modifica istanze: UPDATE
E’ possibile aggiornare il contenuto di uno o più
attributi di una tabella che rispettano una certa
condizione.
Ø UPDATE IMPIEGATI SET NOME=‘MARCO’
WHERE (CODICE=5)
Ø UPDATE IMPIEGATI SET NOME=(SELECT
NOME FROM IMPIEGATICOMUNE WHERE
CODICE=5) WHERE (CODICE=5)
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Interrogazioni e transazioni nelle basi di dati
TRANSAZIONI NELLE BASI DI DATI

Transazione
! Insieme di operazioni da considerare
– Indivisibile (cioè “atomico”)
– Corretto
! Anche in presenza di
– Concorrenza
! E con effetti
– Definitivi
! Si tratta di un concetto assai rilevante con riferimento alle
operazioni che modificano il contenuto della base di dati
Interrogazioni e transazioni nelle basi di dati Luca Mainetti

Definizione di transazione
! Un sistema transazionale è un sistema che mette a
disposizione un meccanismo per la definizione e
l’esecuzione di transazioni
! Un sistema transazionale (OLTP) è in grado di definire ed
eseguire transazioni per conto di un certo numero di
applicazioni concorrenti
! Transazione: parte di programma caratterizzata da
– un inizio (begin-transaction, start transaction in SQL)
– una fine (end-transaction, non esplicitata in SQL) e al cui interno deve
essere eseguito una e una sola volta uno dei seguenti comandi
• commit work per terminare correttamente
• rollback work per abortire la transazione
Interrogazioni e transazioni nelle basi di dati 133 Luca Mainetti

Un esempio di transazione in SQL
! Segue un esempio di transazione in SQL che trasferisce 10
unità da un conto corrente ad un altro
! start transaction;
! update ContoCorrente
set Saldo = Saldo + 10 where NumConto = 12202;
! update ContoCorrente
set Saldo = Saldo – 10 where NumConto = 42177;
! commit work;
Interrogazioni e transazioni nelle basi di dati 134 Luca Mainetti

Un esempio di transazione con decisioni in SQL
! Se il saldo del conto da cui si preleva risulta negativo, allora
gli aggiornamenti vanno annullati (ROLLBACK)
! start transaction;
! update ContoCorrente
set Saldo = Saldo + 10 where NumConto = 12202;
! update ContoCorrente
set Saldo = Saldo – 10 where NumConto = 42177;
! select Saldo into A
from ContoCorrente
where NumConto = 42177;
! if (A >= 0) then commit work
else rollback work;
Interrogazioni e transazioni nelle basi di dati 135 Luca Mainetti

Le proprietà di una transazione
! Una transazione è una unità di elaborazione che gode delle
proprietà "ACIDE"
! Atomicità
! Consistenza
! Isolamento
! Durabilità (Persistenza)
Interrogazioni e transazioni nelle basi di dati 136 Luca Mainetti

Atomicità
! Una transazione è una unità atomica di elaborazione
! Non può lasciare la base di dati in uno stato intermedio
– Un guasto o un errore prima del commit debbono causare
l'annullamento (UNDO) delle operazioni svolte fino a quel momento
– Un guasto o errore dopo il commit non deve avere conseguenze; se
necessario vanno ripetute (REDO) le operazioni
! Esito
– Commit = caso "normale" e più frequente
– Abort (o rollback)
• Richiesto dall'applicazione = suicidio
• Richiesto dal sistema(violazione dei vincoli, concorrenza, incertezza in
caso di fallimento) = omicidio
Interrogazioni e transazioni nelle basi di dati 137 Luca Mainetti

Consistenza
! La transazione rispetta i vincoli di integrità
! Conseguenza
– Se lo stato iniziale è corretto
– Anche lo stato finale è corretto
! Verifica dei vincoli
– Immediata
• Fatta nel corso della transazione
• Gestione situazioni anomale e rimozione della cause di violazione dei
vincoli (NO ABORT)
– Differita
• Fatta alla conclusione della transazione dopo la richiesta di COMMIT
• Se viola il vincolo il COMMIT non va a buon fine (ABORT)
Interrogazioni e transazioni nelle basi di dati 138 Luca Mainetti

Isolamento
! La transazione non risente degli effetti delle altre
transazioni concorrenti
– L'esecuzione concorrente di una collezione di transazioni deve
produrre un risultato che si potrebbe ottenere con una esecuzione
sequenziale
! Conseguenza: una transazione non espone i suoi stati
intermedi
– Si evita l'"effetto domino"
Interrogazioni e transazioni nelle basi di dati 139 Luca Mainetti

Durabilità (Persistenza)
! Gli effetti di una transazione andata in commit non vanno
perduti ("durano per sempre"), anche in presenza di guasti
– Commit significa impegno
Interrogazioni e transazioni nelle basi di dati 140 Luca Mainetti