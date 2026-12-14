import javax.swing.*;
import java.awt.*;

public class RectangleComponent extends JComponent {
    public RectangleComponent() {
        System.out.println("Ho costruito un componente di tipo rettangolo");
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        Rectangle box = new Rectangle(100, 200, 300, 400);
        g2.draw(box);

        int delta = 10;
        while (delta <= 400) {
            box.translate(delta, delta);
            g2.draw(box);
            delta = delta + 100;
        }

    }
}
