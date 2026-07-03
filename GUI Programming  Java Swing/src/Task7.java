import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task7 {
    public static void main(String[] args){
        JFrame frame=new JFrame("Simple Project GUI");
        frame.setSize(500 , 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JTextField textField=new JTextField(15);
        textField.setBounds(50 , 30 , 100 , 30);
        JTextField textField1=new JTextField(15);
        textField1.setBounds(50 , 90 , 100 , 30);
        String [] courses={"Java " , "Python " , "C++" , "PHP"};
        JComboBox<String> comboBox=new JComboBox<>(courses);
        comboBox.setBounds(100 , 150 , 100 , 30);
        JButton button=new JButton("Show Course");
        button.setBounds(100 , 200 , 100 , 30);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String txt=textField.getText();
                String txt1=textField1.getText();
                String cous=(String) comboBox.getSelectedItem();
                JOptionPane.showMessageDialog(frame , "Name: " + txt
                        + "\nID:"+ txt1
                        +"\nSelected: "+ cous );
            }
        });
        frame.add(textField);
        frame.add(textField1);
        frame.add(comboBox);
        frame.add(button);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
