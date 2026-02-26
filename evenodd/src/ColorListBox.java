import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorListBox extends JFrame {

    JList<String> list;
    JButton btn;
    JPanel panel;

    public ColorListBox() {
        setTitle("Color Selector");
        setSize(400, 300);
        setLayout(new FlowLayout());

        String colors[] = {"Red", "Green", "Blue", "Yellow"};

        list = new JList<>(colors);
        btn = new JButton("Change Color");
        panel = new JPanel();
        panel.setPreferredSize(new Dimension(350, 100));

        add(list);
        add(btn);
        add(panel);

        btn.addActionListener(e -> {
            String selected = list.getSelectedValue();

            if (selected.equals("Red"))
                panel.setBackground(Color.RED);
            else if (selected.equals("Green"))
                panel.setBackground(Color.GREEN);
            else if (selected.equals("Blue"))
                panel.setBackground(Color.BLUE);
            else if (selected.equals("Yellow"))
                panel.setBackground(Color.YELLOW);
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ColorListBox();
    }
}