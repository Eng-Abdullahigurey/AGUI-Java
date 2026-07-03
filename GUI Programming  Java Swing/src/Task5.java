import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task5 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Registration Form");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Student Name
        JLabel label = new JLabel("Enter Student Name:");
        label.setBounds(50, 30, 150, 25);

        JTextField textField = new JTextField();
        textField.setBounds(200, 30, 150, 25);

        // Student ID
        JLabel label1 = new JLabel("Enter Student ID:");
        label1.setBounds(50, 80, 150, 25);

        JTextField textField1 = new JTextField();
        textField1.setBounds(200, 80, 150, 25);

        // Register Button
        JButton button = new JButton("Register");
        button.setBounds(100, 130, 100, 30);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = textField.getText();
                String id = textField1.getText();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Please enter the student name",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
                else if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Please enter the student ID",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
                else {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Student Registration Successful!\n\n" +
                                    "Student Name: " + name + "\n" +
                                    "Student ID: " + id,
                            "Registration Result",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        frame.add(label);
        frame.add(textField);
        frame.add(label1);
        frame.add(textField1);
        frame.add(button);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}