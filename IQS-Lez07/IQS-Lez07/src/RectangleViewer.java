import javax.swing.*;
import java.awt.*;

public class RectangleViewer {
    public static void main(String[] args) {
        JFrame frame = new JFrame(); // Costruttore
        frame.setSize(1000, 800); // Mutator
        frame.setTitle("Una finestra Java che mostra due rettangoli"); // Mutator
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Mutator

        RectangleComponent rectangleComponent = new RectangleComponent(); // Crea il rettangolo
        frame.add(rectangleComponent); // Lo aggiunge al frame

        frame.setVisible(true); // Mutator
    }
}
