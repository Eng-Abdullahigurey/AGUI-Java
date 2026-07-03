import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task3 {
    public static  void main(String[] args){
        JFrame frame=new JFrame("Smart Home Controller");
        frame.setSize(500 , 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        JLabel label=new JLabel("Light Status");
        JTextField textField=new JTextField(15);
        JButton buttonOnn=new JButton("Turn ON Light");
        JButton buttonOff=new JButton("Turn OFF Light");

        buttonOnn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("ON");
            }
        });
        buttonOff.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("OFF");
            }
        });
        frame.add(label);
        frame.add(textField);
        frame.add(buttonOnn);
        frame.add(buttonOff);
        frame.setVisible(true);
    }
}
