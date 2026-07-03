import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task2 {
    public static void main(String[] args){
        //Task 2: Adding Components to the GUI (Buttons, Text Fields, and Labels) (25 minutes)
        //Instructions:
        JFrame frame=new JFrame("Smart Home Controller");
        frame.setSize(500 , 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        JLabel label=new JLabel("Light Status");
        label.setBounds(50 , 30 , 100 , 100);
        JTextField textField=new JTextField(10 );
        textField.setBounds(150 , 30 , 100 , 100);
        JButton button=new JButton("Turn On Light");
        button.setBounds(250 , 50 , 150 , 100);
        JButton button1=new JButton("Turn Off Light");
        button1.setBounds(300 , 50 , 150 , 100);
        // Initial Status
        textField.setText("OFF");
        textField.setEditable(false);
        button.addActionListener(e -> textField.setText("ON"));
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("OFF");
            }
        });
        //Frame ADD
        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.add(button1);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
