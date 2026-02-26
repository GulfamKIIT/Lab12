import javax.swing.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField t1, t2, result;
    JButton add, sub, mul, reset;

    public SimpleCalculator() {
        setTitle("Calculator");
        setSize(400, 300);
        setLayout(null);

        JLabel l1 = new JLabel("First Number:");
        l1.setBounds(50, 30, 100, 30);
        add(l1);

        JLabel l2 = new JLabel("Second Number:");
        l2.setBounds(50, 70, 120, 30);
        add(l2);

        JLabel l3 = new JLabel("Result:");
        l3.setBounds(50, 110, 100, 30);
        add(l3);

        t1 = new JTextField();
        t1.setBounds(180, 30, 120, 30);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(180, 70, 120, 30);
        add(t2);

        result = new JTextField();
        result.setBounds(180, 110, 120, 30);
        add(result);

        add = new JButton("Add");
        add.setBounds(50, 160, 70, 30);
        add(add);

        sub = new JButton("Sub");
        sub.setBounds(130, 160, 70, 30);
        add(sub);

        mul = new JButton("Mul");
        mul.setBounds(210, 160, 70, 30);
        add(mul);

        reset = new JButton("Reset");
        reset.setBounds(290, 160, 80, 30);
        add(reset);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        reset.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            if (e.getSource() == add)
                result.setText(String.valueOf(a + b));
            else if (e.getSource() == sub)
                result.setText(String.valueOf(a - b));
            else if (e.getSource() == mul)
                result.setText(String.valueOf(a * b));
            else if (e.getSource() == reset) {
                t1.setText("");
                t2.setText("");
                result.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}