import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task6 {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Addition Calculator");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // First Number
        JLabel label = new JLabel("Enter First Number:");
        label.setBounds(50, 30, 150, 30);

        JTextField textField = new JTextField();
        textField.setBounds(220, 30, 150, 30);

        // Second Number
        JLabel label1 = new JLabel("Enter Second Number:");
        label1.setBounds(50, 80, 150, 30);

        JTextField textField1 = new JTextField();
        textField1.setBounds(220, 80, 150, 30);

        // Button
        JButton button = new JButton("Add");
        button.setBounds(150, 130, 100, 35);

        // Result Label
        JLabel result = new JLabel("Result: ");
        result.setBounds(50, 180, 250, 30);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int num1 = Integer.parseInt(textField.getText());
                int num2 = Integer.parseInt(textField1.getText());

                int sum = num1 + num2;

                result.setText("Result: " + sum);
            }
        });

        frame.add(label);
        frame.add(textField);
        frame.add(label1);
        frame.add(textField1);
        frame.add(button);
        frame.add(result);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}