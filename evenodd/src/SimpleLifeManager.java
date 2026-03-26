import javax.swing.*;
import java.awt.*;

public class SimpleLifeManager {
    JFrame f;
    CardLayout cl;
    JPanel main;

    DefaultListModel<String> tasks = new DefaultListModel<>();

    SimpleLifeManager() {
        f = new JFrame("Life Manager");
        cl = new CardLayout();
        main = new JPanel(cl);

        main.add(dashboard(), "d");
        main.add(taskPanel(), "t");
        main.add(habitPanel(), "h");

        f.add(main);
        f.setSize(300,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    JPanel dashboard() {
        JPanel p = new JPanel();
        JButton t = new JButton("Task");
        JButton h = new JButton("Habit");

        t.addActionListener(e -> cl.show(main,"t"));
        h.addActionListener(e -> cl.show(main,"h"));

        p.add(t); p.add(h);
        return p;
    }

    JPanel taskPanel() {
        JPanel p = new JPanel(new BorderLayout());
        JTextField tf = new JTextField();
        JList<String> list = new JList<>(tasks);

        JButton add = new JButton("Add");
        JButton back = new JButton("Back");

        add.addActionListener(e -> {
            tasks.addElement(tf.getText());
            tf.setText("");
        });

        back.addActionListener(e -> cl.show(main,"d"));

        p.add(tf, BorderLayout.NORTH);
        p.add(new JScrollPane(list), BorderLayout.CENTER);
        p.add(add, BorderLayout.SOUTH);
        p.add(back, BorderLayout.EAST);

        return p;
    }

    JPanel habitPanel() {
        JPanel p = new JPanel();
        p.add(new JCheckBox("Exercise"));
        p.add(new JCheckBox("Study"));

        JButton back = new JButton("Back");
        back.addActionListener(e -> cl.show(main,"d"));
        p.add(back);

        return p;
    }

    public static void main(String[] args) {
        new SimpleLifeManager();
    }
}