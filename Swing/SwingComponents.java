import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class MyFrame extends JFrame implements ActionListener {
    JLabel l;
    JButton b;

    int count = 0;

    MyFrame() {
        super("Swing");

        l = new JLabel("Clicked " + count + " Times");
        b = new JButton("click");

        setLayout(new FlowLayout());

        add(l);
        add(b);

        b.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        count++;
        l.setText("Clicked " + count + " Times");
    }
}

public class SwingComponents {
    public static void main(String[] args) {
        MyFrame f = new MyFrame();
        f.setSize(300, 100);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
