import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class Pgm3 extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(5));

        g2.setColor(Color.BLUE);
        g2.draw(new Ellipse2D.Double(20, 20, 80, 80));
        g2.setColor(Color.BLACK);
        g2.draw(new Ellipse2D.Double(90, 20, 80, 80));
        g2.setColor(Color.RED);
        g2.draw(new Ellipse2D.Double(160, 20, 80, 80));
        g2.setColor(Color.YELLOW);
        g2.draw(new Ellipse2D.Double(55, 65, 80, 80));
        g2.setColor(Color.GREEN);
        g2.draw(new Ellipse2D.Double(125, 65, 80, 80));
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Olympic Rings");
        f.add(new Pgm3());
        f.setSize(280, 210);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
