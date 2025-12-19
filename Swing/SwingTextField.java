import java.awt.*;
import java.text.*;
import java.util.Date;
import javax.swing.*;

class MyFrame extends JFrame {
    MyFrame() {
        JTextField tf1 = new JTextField(15);

        DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        JFormattedTextField tf2 = new JFormattedTextField(df);

        tf2.setColumns(15);
        tf2.setValue(new Date());

        setLayout(new FlowLayout());
        add(tf1);
        add(tf2);

        setTitle("Swing TextField Example");
    }
}

public class SwingTextField {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MyFrame f = new MyFrame();
            f.setSize(300, 100);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);
        });
    }
}
