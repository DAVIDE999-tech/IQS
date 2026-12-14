import javax.swing.*;

public class CarViewer {
    public static void main(String[] args) {
        /* Questa classe imposta un JFrame che utilizza un CarComponent per visualizzare
        Un componente grafico che mostri due auto stilizzate una in coda all'altra
         */
        JFrame frame = new JFrame();

        frame.setSize(1000, 800);
        frame.setTitle("Una finestra con due macchinine");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CarComponent component = new CarComponent();
        frame.add(component);

        frame.setVisible(true);
    }
}
