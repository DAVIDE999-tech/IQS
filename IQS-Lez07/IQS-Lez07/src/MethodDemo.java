public class MethodDemo {
    public static void main(String[] args) {
        String greeting = "Ciao, Mamma!";

        System.out.println(greeting);
        int numeroCaratteri = greeting.length();
        System.out.println("La lunghezza della stringa " + greeting + " è " + numeroCaratteri);
        System.out.println(greeting.toLowerCase());
        System.out.println(greeting.replace("Ciao", "Buongiorno"));
        System.out.println(greeting);
    }
}
