Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Verifica del software
Prof. Luca Mainetti
Università del Salento

Argomenti trattati
! Introduzione alla verifica di unità del software
! Verifica di unità e Test Driven Development
! Introduzione al framework JUnit per la verifica di unità di
applicazioni Java
! Cenni alla verifica di regressione del software
Verifica del software 2 Luca Mainetti

Verifica di unità
! La verifica di unità del software è una tecnica orientata a
validare ogni singolo modulo dell’architettura, in modo
indipendente dagli altri
! Il test di unità viene spesso praticato per programmi
sviluppati con linguaggio orientati agli oggetti. Il modulo
coincide con la classe
! In sintesi, per ogni classe che compone il software, viene
scritta una classe di test
! La classe di test invia messaggi alla classe di business per
verificare il comportamento dei suoi metodi
! La classe di test fa uso di asserzioni per verificare alcune
proprietà che la classe di business deve rispettare
Verifica del software 3 Luca Mainetti

Verifica di unità con JUnit: sintesi dei concetti
! JUnit (www.junit.org) è un framework open source che permette di
automatizzare i test di unità
| –   | Una test suite è un insieme di test case |     |     |     |     |
| --- | ---------------------------------------- | --- | --- | --- | --- |
–
Un test case è una singola classe di test. Tale classe estende TestClass.
Per convenzione, ha lo stesso nome della classe sotto osservazione, con il
suffisso “Test”
class HelloWorld { public class HelloWorldTest extends TestCase{
public String sayHello(){ public HelloWorldTest(String name){
super(name);
return "Hello World";
| }   |     |     | }   |     |     |
| --- | --- | --- | --- | --- | --- |
public static void main(String[] args){ public static void main(String[] args){
HelloWorld world=new HelloWorld(); junit.textui.TestRunner.run(HelloWorldTest.class);
| System.out.println(world.sayHello()); |     |     | }   |     |     |
| ------------------------------------- | --- | --- | --- | --- | --- |
public void sayHelloTest(){
}
} HelloWorld world = new HelloWorld();
assertEquals("Hello World", world.sayHello());
}
|     | Classe | sotto osservazione |     | Classe | di test (test case) |
| --- | ------ | ------------------ | --- | ------ | ------------------- |
}
| Verifica del software |     |     | 4   |     | Luca Mainetti |
| --------------------- | --- | --- | --- | --- | ------------- |

Costo di una modifica lungo le fasi di vita del software
| Verifica del software | 5   | Luca Mainetti |
| --------------------- | --- | ------------- |

Test Driven Development (TDD)
! “Test-driven development (TDD) is a programming practice that
instructs developers to write new code only if an automated test has
failed, and to eliminate duplication. The goal of TDD is ‘clean code that
works.” (JUnit in Action, Manning Publications, 2003)
! “Test-driven development (TDD) is the craft of producing automated
tests for production code, and using that process to drive design and
programming. For every tiny bit of functionality in the production code,
you first develop a test that specifies and validates what the code will do.
You then produce exactly as much code as will enable that test to pass.
Then you refactor (simplify and clarify) both the production code and the
test code.” (Agile Alliance, www.agilealliance.org/programs/ roadmaps/
Roadmap/tdd/tdd_index.htm)
Verifica del software 6 Luca Mainetti

Le regole e il “ritmo” del TDD
! Non scrivere codice senza che esista un test automatico
che fallisce
! Eliminare le duplicazioni
! Fail -> Pass -> Refactor
! Fail
– Scrivere un test che non funziona (o addirittura non compila!)
! Pass
– Scrivere il codice in modo che il test funzioni, velocemente
! Refactor
– Eliminare duplicazioni e compromessi introdotti cercando il verde,
ingegnerizzare l’architettura
Verifica del software 7 Luca Mainetti

Esempio
! Problema: calcolare la media di una serie di valori
! Definizione di dati esemplari di input e output (espressione
empirica del problema)
– Input
• 5
• 5, 7
– Output
• 5
• 6
Verifica del software 8 Luca Mainetti

Si scrive il codice del test
import junit.framework.*;
public class CalcoloMediaTest extends TestCase {
  public void testConUnValore(){
|     |     | int[] valori = new int[]{5};          |     |     |
| --- | --- | ------------------------------------- | --- | --- |
|     |     | Calcolatore ti99 = new Calcolatore(); |     |     |
|     |     | int media = ti99.media(valori);       |     |     |
|     |     | assertEquals(5, ti99.media(valori));  |     |     |
  }
}
La classe Calcolatore non esiste, il test fallisce
| Verifica del software |     |     | 9   | Luca Mainetti |
| --------------------- | --- | --- | --- | ------------- |

Si scrive la classe “di business”
public class Calcolatore {
public int media(int[] valori){
return 0;
}
}
Ora il codice può essere compilato, il test fallisce
Verifica del software 10 Luca Mainetti

Si scrive il codice “di business”
public class Calcolatore {
public int media(int[] valori){
return valori[0];
}
}
Si esegue il test, il test ha successo
Si rifattorizza il codice
Si aggiunge un nuovo test
Verifica del software 11 Luca Mainetti

Si scrive il codice del nuovo test
public void testConDueValori() {
int[] valori = new int[]{5,7};
Calcolatore ti99 = new Calcolatore();
int media = ti99.media(valori);
assertEquals(6, media);
}
Si esegue il test, il test fallisce
Verifica del software 12 Luca Mainetti

Si scrive il codice “di business”
public class Calcolatore {
public int media(int[] valori) {
if (valori.length == 1)
return valori[0];
else
return (valori[0]+valori[1])/2;
}
}
Si esegue il test, il test ha successo
Si rifattorizza il codice
Verifica del software 13 Luca Mainetti

Codice “di business” rifattorizzato
public class Calcolatore {
public int media(int[] valori) {
int somma = 0;
for (int i=0; i<valori.length; i++)
somma+=valori[i];
return somma/valori.length;
}
}
Si esegue il test, il test ha successo
Verifica del software 14 Luca Mainetti

Alcuni vantaggi del TDD
! TDD aiuta ad affrontare un problema per volta e mai più di
un test alla volta
– Si mantiene sempre una “to do list”
– Si raggiungono i risultati incrementalmente
! TDD aiuta a capire, descrivere e definire in anticipo cosa un
metodo deve fare
– Si è costretti a pensare come scrivere un test
– Si è costretti a chiedere “subito” quando non si capisce
Verifica del software 15 Luca Mainetti

Implicazioni del TDD
! Lo sviluppatore scrive i propri test
– È portato a scriverne molti
– Rispondono alle domande che lo sviluppatore si pone
– Descrivono le intenzioni dello sviluppatore
! L’ambiente di sviluppo deve reagire velocemente
– I cambiamenti sono piccoli e molto frequenti
– I cicli Fail -> Pass -> Refactor si svolgono in minuti
! L'incrementalità spinge a non scrivere molto codice fra la
barra rossa e la barra verde
! Il design migliora ed evolve continuamente
Verifica del software 16 Luca Mainetti

Implicazioni del TDD (cont.)
! Il sistema non regredisce
– Le suite di test proteggono dalla regressione
– Gli errori non riappaiono all'improvviso
– Il sistema funziona con continuità
! I test diventano la forma di documentazione più aggiornata
del software
– Quindi i test devono essere leggibili
– Altri sviluppatori devono poter capire il software dai test
! Lo sviluppatore è più “sereno” nell'affrontare i problemi
– Non ha timore che mentre si eseguono modifiche si "rompa"
qualcosa
– Sai che quando vedrà pass, avrà finito
Verifica del software 17 Luca Mainetti

Dati raccolti sull’uso del TDD
| Verifica del software | 18  | Luca Mainetti |
| --------------------- | --- | ------------- |

Caratteristiche di JUnit
! Fornisce annotazioni per identificare i metodi di test
! Fornisce asserzioni per verificare i risultati attesi
! Fornisce «test runner»
! Automatizza l’attività di verifica grazie a console di controllo
rapido dell’esito dei test
! Consente di organizzare le attività di verifica tramite «test
suite» che aggregano «test case» e altre test suite
! Un test case è una porzione di codice che verifica un’altra
porzione di codice di business (ad esempio, un metodo)
! Bisognerebbe avere almeno due test case per ogni
requisito, uno positivo e uno negativo
Verifica del software 19 Luca Mainetti

Installazione di JUnit e supporto di IntelliJ IDEA
! JUnit è costituito da un insieme di librerie Java, quindi va scaricato e
installato
! Intellij IDEA ci supporta all’installazione
! Configura anche due variabili d’ambiente necessarie all’utilizzo:
JUNIT_HOME e CLASSPATH
! Siamo alla versione 5 (release 5.8.2) ma per le necessità del corso di
Ingegneria del Software è sufficiente anche la versione 4 (release 4.13)
! L’installazione può essere ottenuta aggiungendo le librerie JUnit al
progetto: File -> Project Structure -> Libraries, premere add (+) e
selezionare junit da Maven
! Configurare Test Source Root (click destro su folder e scelta voce Make
Directory as) e Test Resource Root
Verifica del software 20 Luca Mainetti

Le risorse della libreria JUnit
! Una volta installato e configurato, JUnit mette a
disposizione varie risorse
! Fixture: un insieme di stati e di oggetti da usare per creare i
test e per poterli eseguire in modo sistematico
! Test suite: insiemi di test case da eseguire unitariamente in
modo da creare test per intere applicazioni
! Test runner: metodi utilizzati per eseguire test case
! Classi JUnit: classi da impiegare nella scrittura dei test
– Assert: fornisce metodi per definire asserzioni
– TestCase: contenitore di fixture per eseguire più test
– TestResult: fornisce metodi per collezionare i risultati dei test
Verifica del software 21 Luca Mainetti

Esempio di Fixture
import junit.framework.*;
public class JavaTest extends TestCase {
protected int value1, value2;
// assigning the values
protected void setUp(){
value1 = 3;
value2 = 3;
}
// test method to add two values
public void testAdd(){
double result = value1 + value2;
assertTrue(result == 6);
}
}
Verifica del software 22 Luca Mainetti

Esempio di test Suite
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
//JUnit Suite Test
@RunWith(Suite.class)
@Suite.SuiteClasses({
TestJunit1.class ,TestJunit2.class
})
public class JunitTestSuite {
}
Verifica del software 23 Luca Mainetti

Esempio di test Suite (cont.)
import org.junit.Test;
import org.junit.Ignore;
import static org.junit.Assert.assertEquals;
public class TestJunit1 {
String message = "Robert";
MessageUtil messageUtil = new MessageUtil(message);
@Test
public void testPrintMessage() {
System.out.println("Inside testPrintMessage()");
assertEquals(message, messageUtil.printMessage());
}
}
Verifica del software 24 Luca Mainetti

Esempio di test Suite (cont.)
import org.junit.Test;
import org.junit.Ignore;
import static org.junit.Assert.assertEquals;
public class TestJunit2 {
String message = "Robert";
MessageUtil messageUtil = new MessageUtil(message);
@Test
public void testSalutationMessage() {
System.out.println("Inside testSalutationMessage()");
message = "Hi!" + "Robert";
assertEquals(message,messageUtil.salutationMessage());
}
}
Verifica del software 25 Luca Mainetti

Esempio di test Runner
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
public class TestRunner {
public static void main(String[] args) {
Result result = JUnitCore.runClasses(TestJunit.class);
for (Failure failure : result.getFailures()) {
System.out.println(failure.toString());
}
System.out.println(result.wasSuccessful());
}
}
Verifica del software 26 Luca Mainetti

Procedimento di base per l’uso di JUnit
! Creare la classe di business (oppure creare una classe di
test se si adotta il TDD)
! Creare la classe di test (oppure creare la classe di business
se si adotta il TDD)
! Creare una classe test runner
! Eseguire il test runner
! Analizzare e storicizzare i risultati dei test
! L’esecuzione delle operazioni è facilitato e automatizzato
dall’ambiente Intellij IDEA, come vedremo in un esempio
pratico
Verifica del software 27 Luca Mainetti

I metodi della libreria JUnit: classe Assert
1 void assertEquals(boolean expected, boolean actual)
Checks that two primitives/objects are equal.
2 void assertFalse(boolean condition)
Checks that a condition is false.
3 void assertNotNull(Object object)
Checks that an object isn't null.
4 void assertNull(Object object)
Checks that an object is null.
5 void assertTrue(boolean condition)
Checks that a condition is true.
6 void fail()
Fails a test with no message.
Verifica del software 28 Luca Mainetti

I metodi della libreria JUnit: classe TestCase
1 int countTestCases()
Counts the number of test cases executed by run(TestResult result).
2 TestResult createResult()
Creates a default TestResult object.
3 String getName()
Gets the name of a TestCase.
4 TestResult run()
A convenience method to run this test, collecting the results with a default TestResult object.
5 void run(TestResult result)
Runs the test case and collects the results in TestResult.
6 void setName(String name)
Sets the name of a TestCase.
7 void setUp()
Sets up the fixture, for example, open a network connection.
8 void tearDown()
Tears down the fixture, for example, close a network connection.
9 String toString()
Returns a string representation of the test case.
Verifica del software 29 Luca Mainetti

I metodi della libreria JUnit: classe TestResult
1 void addError(Test test, Throwable t)
Adds an error to the list of errors.
2 void addFailure(Test test, AssertionFailedError t)
Adds a failure to the list of failures.
3 void endTest(Test test)
Informs the result that a test was completed.
4 int errorCount()
Gets the number of detected errors.
5 Enumeration<TestFailure> errors()
Returns an Enumeration for the errors.
6 int failureCount()
Gets the number of detected failures.
7 void run(TestCase test)
Runs a TestCase.
8 int runCount()
Gets the number of run tests.
9 void startTest(Test test)
Informs the result that a test will be started.
10 void stop()
Marks that the test run should stop.
Verifica del software 30 Luca Mainetti

I metodi della libreria JUnit: classe TestSuite
1 void addTest(Test test)
Adds a test to the suite.
2 void addTestSuite(Class<? extends TestCase> testClass)
Adds the tests from the given class to the suite.
3 int countTestCases()
Counts the number of test cases that will be run by this test.
4 String getName()
Returns the name of the suite.
5 void run(TestResult result)
Runs the tests and collects their result in a TestResult.
6 void setName(String name)
Sets the name of the suite.
7 Test testAt(int index)
Returns the test at the given index.
8 int testCount()
Returns the number of tests in this suite.
9 static Test warning(String message)
Returns a test which will fail and log a warning message.
Verifica del software 31 Luca Mainetti

Le annotazioni di Junit 4
! @BeforeClass
– Esegue una sola volta, all’inizio
! @AfterClass
– Esegue una sola volta, alla fine
! @Before
– Esegue una volta per ogni test case, prima del test case
! @After
– Esegue una volta per ogni test case, dopo il test case
! @Ignore
– Ignora il test case annotato (oppure l’intera classe di test annotata)
! @Test
– Definisce un test case
Verifica del software 32 Luca Mainetti

Differenze JUnit 4 con JUnit 5
| Verifica del software | 33  | Luca Mainetti |
| --------------------- | --- | ------------- |

Verifica di regressione del software
! La verifica di regressione del software consiste nello
storicizzare i test
! Se abbinata alla verifica di unità, consiste nell’eseguire e ri-
eseguire i test in seguito a ogni modifica del codice, per
assicurare che i moduli già verificati, continuino a superare i
test
! Se alcuni moduli già verificati non superano precedenti test,
ci si trova di fronte a una «regressione» che va individuata e
risolta
! Perché la tecnica di verifica di regressione sia efficace, va
abbinata a metodi e strumenti di «continuous integration»
Verifica del software 34 Luca Mainetti