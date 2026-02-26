import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColorSelector extends JFrame {

    JComboBox<Integer> r, g, b;
    JButton show;
    JPanel panel;

    public RGBColorSelector() {
        setTitle("RGB Color Selector");
        setSize(400, 300);
        setLayout(new FlowLayout());

        Integer values[] = new Integer[256];
        for (int i = 0; i < 256; i++)
            values[i] = i;

        r = new JComboBox<>(values);
        g = new JComboBox<>(values);
        b = new JComboBox<>(values);

        show = new JButton("Show Output");

        panel = new JPanel();
        panel.setPreferredSize(new Dimension(350, 100));

        add(new JLabel("Red"));
        add(r);
        add(new JLabel("Green"));
        add(g);
        add(new JLabel("Blue"));
        add(b);
        add(show);
        add(panel);

        show.addActionListener(e -> {
            int red = (int) r.getSelectedItem();
            int green = (int) g.getSelectedItem();
            int blue = (int) b.getSelectedItem();

            panel.setBackground(new Color(red, green, blue));
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RGBColorSelector();
    }
}