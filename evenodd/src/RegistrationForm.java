import javax.swing.*;
import java.awt.*;

public class RegistrationForm extends JFrame {

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(400, 500);
        setLayout(null);

        // Labels
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        add(nameLabel);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 100, 100, 30);
        add(addressLabel);

        // TextField
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 150, 30);
        add(nameField);

        // TextArea
        JTextArea addressArea = new JTextArea();
        addressArea.setBounds(150, 100, 150, 60);
        add(addressArea);

        // Checkbox
        JCheckBox javaCheck = new JCheckBox("Java");
        javaCheck.setBounds(50, 180, 100, 30);
        add(javaCheck);

        // Radio Button
        JRadioButton male = new JRadioButton("Male");
        male.setBounds(50, 220, 100, 30);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(150, 220, 100, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);

        // Button
        JButton submit = new JButton("Submit");
        submit.setBounds(120, 270, 100, 30);
        add(submit);

        // Image
        ImageIcon icon = new ImageIcon("image.png"); // Put image in project folder
        JLabel imgLabel = new JLabel(icon);
        imgLabel.setBounds(120, 320, 100, 100);
        add(imgLabel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}