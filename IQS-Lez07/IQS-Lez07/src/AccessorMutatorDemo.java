import java.awt.*;

public class AccessorMutatorDemo {
    public static void main(String[] args) {
        Rectangle box = new Rectangle(5, 10, 20, 30);
        System.out.println("Box: " + box);
        System.out.println("La larghezza di box è " + box.getWidth()); // Metodo accessor
        box.translate(100, 100); // Metodo mutator
        System.out.println("Box: " + box);
    }
}
