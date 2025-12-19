import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class MyFrame extends JFrame implements ActionListener {

    JCheckBox c1, c2;
    JRadioButton r1, r2;
    JTextField tf;

    MyFrame() {
        super("Demo");

        tf = new JTextField("Demo Text", 20);

        c1 = new JCheckBox("Bold");
        c1.setMnemonic(KeyEvent.VK_B);

        c2 = new JCheckBox("Italic");
        c2.setMnemonic(KeyEvent.VK_I);

        r1 = new JRadioButton("Lower");
        r2 = new JRadioButton("Upper");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        // Add listeners correctly
        c1.addActionListener(this);
        c2.addActionListener(this);
        r1.addActionListener(this);
        r2.addActionListener(this);

        r1.setActionCommand("lower");
        r2.setActionCommand("upper");

        setLayout(new FlowLayout());
        add(tf);
        add(c1);
        add(c2);
        add(r1);
        add(r2);
    }

    public void actionPerformed(ActionEvent ae) {
        // Handle lowercase / uppercase
        String cmd = ae.getActionCommand();

        switch (cmd) {
            case "lower":
                tf.setText(tf.getText().toLowerCase());
                break;

            case "upper":
                tf.setText(tf.getText().toUpperCase());
                break;
        }

        // Handle Bold + Italic styles
        int b = 0, i = 0;

        if (c1.isSelected()) b = Font.BOLD;
        if (c2.isSelected()) i = Font.ITALIC;

        Font f = new Font("Times New Roman", b | i, 15);
        tf.setFont(f);
    }
}

public class SwingItemDemo {
    public static void main(String[] args) {
        MyFrame f = new MyFrame();
        f.setSize(400, 200); // corrected size
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
