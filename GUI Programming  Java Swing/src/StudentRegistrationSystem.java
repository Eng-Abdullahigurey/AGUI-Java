import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class StudentRegistrationSystem {
    public static  void main(String[] args){
        JFrame frame=new JFrame("Student Registration System");
        //Label name
        JLabel labelName=new JLabel("Student name: ");
        labelName.setBounds(50 , 30 , 100 , 30);
        JTextField txtName=new JTextField(15);
        txtName.setBounds(150 , 30 , 100 , 30);
        //Label ID
        JLabel labelId=new JLabel("Student ID: ");
        labelId.setBounds(50 , 70 , 100 , 30);
        JTextField txtID=new JTextField(15);
        txtID.setBounds(150 , 70 , 100 , 30);
        //Label department
        JLabel labelDepart=new JLabel("Department");
        labelDepart.setBounds(50 , 110 , 100 , 30);
        String[] depart={"Software Engineering " , "Computer Science" , "Computer Engineering" , "Artificial intelligence"};
        JComboBox<String> comboBox=new JComboBox<>(depart);
        comboBox.setBounds(150 , 110 , 180 , 20);
        JButton button=new JButton("show Result");
        button.setBounds(150 , 180 , 150 , 30);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name=txtName.getText();
                String id=txtID.getText();
                String  dpt=(String) comboBox.getSelectedItem();
                String result=
                        "====Student Registration System====\n"+
                                "Student name:"+name +"\n"+
                                "Student ID: " + id +"\n"+
                                "Department:"+ dpt ;
                JOptionPane.showMessageDialog(frame , result);
            }
        });
        frame.add(labelName);
        frame.add(txtName);
        frame.add(labelId);
        frame.add(txtID);
        frame.add(labelDepart);
        frame.add(comboBox);
        frame.add(button);
        frame.setSize(500 , 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
