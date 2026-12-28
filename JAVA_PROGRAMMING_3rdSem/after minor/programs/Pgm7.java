import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pgm7 extends JFrame implements ItemListener {
    String[] names = {"Book", "Pen", "Notebook", "Bag"};
    int[] price = {100, 10, 50, 500};
    JCheckBox[] cb = new JCheckBox[4];
    JTextArea out = new JTextArea(6, 20);

    Pgm7() {
        setLayout(new FlowLayout());
        for (int i = 0; i < 4; i++) {
            cb[i] = new JCheckBox(names[i]);
            cb[i].addItemListener(this);
            add(cb[i]);
        }
        add(out);
        setSize(300, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        String text = "";
        int total = 0;
        for (int i = 0; i < 4; i++) {
            if (cb[i].isSelected()) {
                text += names[i] + " : Rs " + price[i] + "\n";
                total += price[i];
            }
        }
        out.setText(text + "Total Bill : Rs " + total);
    }

    public static void main(String[] args) {
        new Pgm7();
    }
}
