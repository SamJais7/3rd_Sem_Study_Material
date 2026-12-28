import java.awt.event.*;
import javax.swing.*;

public class Pgm6 extends JFrame implements MouseListener, MouseMotionListener {
    JTextArea ta = new JTextArea();
    String last = "";

    Pgm6() {
        add(new JScrollPane(ta));
        ta.addMouseListener(this);
        ta.addMouseMotionListener(this);
        setSize(300, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void log(String s) {
        if (s.equals(last)) return;   // skip repeated event
        last = s;
        ta.append(s + "\n");
        ta.setCaretPosition(ta.getDocument().getLength());   // auto-scroll
    }

    public void mouseClicked(MouseEvent e)  { log("Mouse clicked"); }
    public void mousePressed(MouseEvent e)  { log("Mouse pressed"); }
    public void mouseReleased(MouseEvent e) { log("Mouse released"); }
    public void mouseEntered(MouseEvent e)  { log("Mouse entered"); }
    public void mouseExited(MouseEvent e)   { log("Mouse exited"); }
    public void mouseMoved(MouseEvent e)    { log("Mouse moved"); }
    public void mouseDragged(MouseEvent e)  { log("Mouse dragged"); }

    public static void main(String[] args) {
        new Pgm6();
    }
}