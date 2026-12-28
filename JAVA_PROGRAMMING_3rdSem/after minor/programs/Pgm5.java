import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pgm5 extends JFrame implements ActionListener {
    JTextField t1 = new JTextField(), t2 = new JTextField(), res = new JTextField();
    JButton bAdd = new JButton("+"), bSub = new JButton("-");
    JButton bMul = new JButton("*"), bDiv = new JButton("/");

    Pgm5() {
        setLayout(new GridLayout(4, 2, 5, 5));
        add(t1); add(t2);
        add(bAdd); add(bSub);
        add(bMul); add(bDiv);
        add(new JLabel("Result:")); add(res);

        bAdd.addActionListener(this);
        bSub.addActionListener(this);
        bMul.addActionListener(this);
        bDiv.addActionListener(this);

        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());
        Object s = e.getSource();
        if (s == bAdd) res.setText("" + (a + b));
        else if (s == bSub) res.setText("" + (a - b));
        else if (s == bMul) res.setText("" + (a * b));
        else if (b == 0) res.setText("Cannot divide by zero");
        else res.setText("" + (a / b));
    }

    public static void main(String[] args) {
        new Pgm5();
    }
}
