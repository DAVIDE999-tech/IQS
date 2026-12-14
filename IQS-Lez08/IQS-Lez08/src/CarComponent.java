import javax.swing.*;
import java.awt.*;

public class CarComponent extends JComponent {
    /* Questa classe fornisce l'implementazione del metodo paintComponent
    Che sfrutta la classe Car per disegnare due automobili una in coda all'altra
     */
    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        Car car = new Car(100, 100);
        Car car1 = new Car(300, 100);

        car.draw(g2);
        car1.draw(g2);
    }
}
