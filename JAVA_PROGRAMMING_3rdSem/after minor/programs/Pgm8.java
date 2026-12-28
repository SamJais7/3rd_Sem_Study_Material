import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pgm8 extends JFrame implements ActionListener {
    String[] q = {"Which is NOT a Java keyword?", "Which method starts a thread?", "Default value of int?"};
    String[][] op = {{"static", "Boolean", "void", "private"},
                     {"run()", "start()", "go()", "init()"},
                     {"0", "null", "1", "undefined"}};
    int[] ans = {1, 1, 0};        // correct option index
    int[] chosen = {-1, -1, -1};  // user's choices
    int cur = 0;

    JLabel ql = new JLabel();
    JRadioButton[] rb = new JRadioButton[4];
    ButtonGroup bg = new ButtonGroup();
    JButton prev = new JButton("Previous"), next = new JButton("Next"), submit = new JButton("Submit");

    Pgm8() {
        setLayout(new GridLayout(6, 1));
        add(ql);
        for (int i = 0; i < 4; i++) {
            rb[i] = new JRadioButton();
            bg.add(rb[i]);
            add(rb[i]);
        }
        JPanel p = new JPanel();
        p.add(prev); p.add(next); p.add(submit);
        add(p);

        prev.addActionListener(this);
        next.addActionListener(this);
        submit.addActionListener(this);

        showQuestion();
        setSize(350, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void showQuestion() {  // show current question
        ql.setText((cur + 1) + ". " + q[cur]);
        bg.clearSelection();
        for (int i = 0; i < 4; i++) rb[i].setText(op[cur][i]);
        if (chosen[cur] >= 0) rb[chosen[cur]].setSelected(true);
    }

    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 4; i++)           // save current answer
            if (rb[i].isSelected()) chosen[cur] = i;

        if (e.getSource() == next && cur < q.length - 1) cur++;
        else if (e.getSource() == prev && cur > 0) cur--;
        else if (e.getSource() == submit) {
            int score = 0;
            for (int i = 0; i < q.length; i++)
                if (chosen[i] == ans[i]) score++;
            JOptionPane.showMessageDialog(this, "Score: " + score + " / " + q.length);
            return;
        }
        showQuestion();
    }

    public static void main(String[] args) {
        new Pgm8();
    }
}
