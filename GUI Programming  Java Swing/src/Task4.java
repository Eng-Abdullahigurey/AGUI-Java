import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.classfile.instruction.LabelTarget;

public class Task4 {
    public static void main(String[] args){
        JFrame frame=new JFrame("Smart Home Controller");
        frame.setSize(500 , 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());
        JLabel label=new JLabel("Light Status");
        JTextField textField=new JTextField(15);
        JButton buttonOnn=new JButton("Turn ON Light");
        JButton buttonOff=new JButton("Turn OFF Light");
        JLabel label1=new JLabel("AC  Temperature ");
        JTextField textField1=new JTextField(15);
        JButton buttonInc=new JButton("Increase Temp");
        JButton buttonDe=new JButton("Decrease Temp");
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
        buttonInc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField1.setText("25°C");
            }
        });
        buttonDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField1.setText("22 °C");
            }
        });
        frame.add(label);
        frame.add(textField);
        frame.add(buttonOnn);
        frame.add(buttonOff);
        frame.add(label1);
        frame.add(textField1);
        frame.add(buttonInc);
        frame.add(buttonDe);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
