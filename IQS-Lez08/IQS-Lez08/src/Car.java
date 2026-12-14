import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Car {
    /*
    Questa classe fornisce la geometria per disegnare un'automobile
    La cabina è un rettagolo superiore
    Il corpo dell'auto è un rettangolo più grande che sostiene la cabina
    Le ruote sono due cerchi che sostengono il corpo dell'auto
    L'auto è visualizzata in 2D con vista laterale
     */

    private int xLeft;
    private int yTop;

    public Car(int x, int y)
    {
        xLeft = x;
        yTop = y;
    }

    public void draw(Graphics2D g2)
    {
        Rectangle body = new Rectangle(xLeft, yTop + 10, 60, 10);
        Rectangle top = new Rectangle(xLeft + 20, yTop, 20, 10);
        Ellipse2D.Double frontTire
                = new Ellipse2D.Double(xLeft + 10, yTop + 20, 10, 10);
        Ellipse2D.Double rearTire
                = new Ellipse2D.Double(xLeft + 40, yTop + 20, 10, 10);

        g2.draw(body);
        g2.draw(top);
        g2.draw(frontTire);
        g2.draw(rearTire);
    }
}
