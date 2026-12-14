import java.awt.*;

public class ConstructorDemo {
    public static void main(String[] args) {
        Rectangle box = new Rectangle(5, 10, 20, 30);
        System.out.println(box);
        Rectangle box2 = new Rectangle(10, 20, 30, 80);
        System.out.println(box2);
        System.out.println(new Rectangle(100, 200, 300, 400));
    }
}
