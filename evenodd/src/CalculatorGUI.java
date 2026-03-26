import javax.swing.*;
import java.awt.event.*;

class CalculatorGUI extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JButton add, sub, mul, div;

    CalculatorGUI() {
        setTitle("Simple Calculator");
        setLayout(null);

        // Labels
        JLabel l1 = new JLabel("First Number:");
        l1.setBounds(50, 50, 120, 30);
        add(l1);

        JLabel l2 = new JLabel("Second Number:");
        l2.setBounds(50, 100, 120, 30);
        add(l2);

        JLabel l3 = new JLabel("Result:");
        l3.setBounds(50, 150, 120, 30);
        add(l3);

        // Text fields
        t1 = new JTextField();
        t1.setBounds(180, 50, 150, 30);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(180, 100, 150, 30);
        add(t2);

        t3 = new JTextField();
        t3.setBounds(180, 150, 150, 30);
        t3.setEditable(false);
        add(t3);

        // Buttons
        add = new JButton("+");
        add.setBounds(50, 200, 60, 30);
        add(add);

        sub = new JButton("-");
        sub.setBounds(120, 200, 60, 30);
        add(sub);

        mul = new JButton("*");
        mul.setBounds(190, 200, 60, 30);
        add(mul);

        div = new JButton("/");
        div.setBounds(260, 200, 60, 30);
        add(div);

        // Action listeners
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        setSize(400, 300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double result = 0;

            if (e.getSource() == add)
                result = num1 + num2;
            else if (e.getSource() == sub)
                result = num1 - num2;
            else if (e.getSource() == mul)
                result = num1 * num2;
            else if (e.getSource() == div)
                result = num1 / num2;

            t3.setText(String.valueOf(result));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}