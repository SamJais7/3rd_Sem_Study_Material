import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class Pgm2 extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.draw(new Line2D.Double(20, 20, 150, 20));                 // Line
        g2.draw(new Rectangle2D.Double(20, 50, 100, 60));            // Rectangle
        g2.draw(new RoundRectangle2D.Double(150, 50, 100, 60, 20, 20)); // Rounded rectangle
        g2.draw(new Ellipse2D.Double(20, 140, 80, 80));              // Circle
        g2.draw(new Ellipse2D.Double(150, 150, 120, 60));            // Ellipse
        g2.draw(new Arc2D.Double(300, 50, 100, 100, 0, 180, Arc2D.OPEN)); // Arc
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Shapes");
        f.add(new Pgm2());
        f.setSize(450, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
