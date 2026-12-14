import javax.swing.*;

public class EmptyFrameViewer {
    public static void main(String[] args) {
        JFrame frame = new JFrame(); // Costruttore
        frame.setSize(1000, 800); // Mutator
        frame.setTitle("La mia prima finestra Java"); // Mutator
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Mutator
        frame.setVisible(true); // Mutator
    }
}
