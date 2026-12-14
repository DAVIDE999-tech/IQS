public class CounterDemo {
    public static void main(String[] args) {
        Counter counter = new Counter(); // Crea un'istanza del contapersone
        Counter counter1 = new Counter(6); // Two piloti 4 membri crew

        System.out.println("Numero corrente di persone: " + counter.getValue()); // Ritorna il numero attuale di persone
        counter.click(); // Conta una nuova persona
        counter.click();
        System.out.println("Numero corrente di persone: " + counter.getValue());
        System.out.println("Numero corrente di persone: " + counter1.getValue());
        counter1.click();
        System.out.println("Numero corrente di persone: " + counter1.getValue());
    }
}
