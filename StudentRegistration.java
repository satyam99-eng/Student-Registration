
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistration extends JFrame {

    JTextField nameField, rollField, emailField, phoneField;
    JComboBox<String> courseBox;
    JRadioButton male, female, other;
    JTextArea output;

    public StudentRegistration() {

        setTitle("Student Registration System");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Student Registration Form");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setHorizontalAlignment(JLabel.CENTER);

        nameField = new JTextField();
        rollField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        courseBox = new JComboBox<>(new String[]{
            "Computer Science",
            "Information Technology",
            "Mechanical",
            "Civil",
            "Electronics"
        });

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);
        genderPanel.add(other);

        JButton submit = new JButton("Register");
        JButton reset = new JButton("Reset");

        panel.add(new JLabel("Student Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Roll Number:"));
        panel.add(rollField);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

        panel.add(new JLabel("Select Course:"));
        panel.add(courseBox);

        panel.add(new JLabel("Gender:"));
        panel.add(genderPanel);

        panel.add(submit);
        panel.add(reset);

        output = new JTextArea(6, 30);
        output.setEditable(false);
        output.setFont(new Font("Arial", Font.PLAIN, 14));

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        add(new JScrollPane(output), BorderLayout.SOUTH);

        submit.addActionListener(e -> registerStudent());

        reset.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            emailField.setText("");
            phoneField.setText("");
            courseBox.setSelectedIndex(0);
            genderGroup.clearSelection();
            output.setText("");
        });

        setVisible(true);
    }

    private void registerStudent() {

        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String course = (String) courseBox.getSelectedItem();

        String gender = "";

        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        } else if (other.isSelected()) {
            gender = "Other";
        }

        if (name.isEmpty() || roll.isEmpty() ||
            email.isEmpty() || phone.isEmpty() ||
            gender.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill all the fields!"
            );
            return;
        }

        output.setText(
            "STUDENT REGISTRATION SUCCESSFUL\n\n" +
            "Name: " + name + "\n" +
            "Roll Number: " + roll + "\n" +
            "Email: " + email + "\n" +
            "Phone: " + phone + "\n" +
            "Course: " + course + "\n" +
            "Gender: " + gender
        );

        JOptionPane.showMessageDialog(
            this,
            "Student Registered Successfully!"
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentRegistration();
        });
    }
}
