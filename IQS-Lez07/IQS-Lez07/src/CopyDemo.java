import java.awt.*;

public class CopyDemo {
    public static void main(String[] args) {
        Rectangle box = new Rectangle(5, 10, 20, 30);
        System.out.println("Box: " + box);

        Rectangle box2 = box; // box2 è un alias di box
        System.out.println("Box2: " + box2);
        box.translate(100, 200);
        System.out.println("Box2: " + box2);
        box2.translate(300, 300);
        System.out.println("Box: " + box);

        int numero = 10;
        System.out.println(numero);
        int numero2 = numero; // Le due variabili NON sono alias
        numero2 = numero2 + 100;
        System.out.println(numero);
    }
}
