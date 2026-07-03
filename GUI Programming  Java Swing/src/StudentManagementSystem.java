import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class StudentManagementSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(600, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        ArrayList<String> students = new ArrayList<>();

        // Student Name
        JLabel labelName = new JLabel("Student Name:");
        labelName.setBounds(30, 30, 100, 25);

        JTextField txtName = new JTextField();
        txtName.setBounds(150, 30, 200, 25);

        // Student ID
        JLabel labelId = new JLabel("Student ID:");
        labelId.setBounds(30, 70, 100, 25);

        JTextField txtId = new JTextField();
        txtId.setBounds(150, 70, 200, 25);

        // Department
        JLabel labelDpt = new JLabel("Department:");
        labelDpt.setBounds(30, 110, 100, 25);

        JTextField txtDpt = new JTextField();
        txtDpt.setBounds(150, 110, 200, 25);

        // Text Area
        JTextArea area = new JTextArea();
        area.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setBounds(30, 220, 520, 150);

        // Add Button
        JButton addButton = new JButton("Add Student");
        addButton.setBounds(80, 170, 130, 30);

        // Clear Button
        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(240, 170, 130, 30);

        // Search Button
        JButton searchButton = new JButton("Search");
        searchButton.setBounds(30, 390, 100, 30);

        // Update Button
        JButton updateButton = new JButton("Update");
        updateButton.setBounds(140, 390, 100, 30);

        // Delete Button
        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(250, 390, 100, 30);

        // Save Button
        JButton saveButton = new JButton("Save");
        saveButton.setBounds(360, 390, 100, 30);

        // Add Student
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = txtName.getText().trim();
                String id = txtId.getText().trim();
                String dpt = txtDpt.getText().trim();

                if (name.isEmpty() || id.isEmpty() || dpt.isEmpty()) {

                    JOptionPane.showMessageDialog(frame,
                            "Please fill all fields!");

                } else {

                    String student =
                            "Name: " + name +
                                    " | ID: " + id +
                                    " | Department: " + dpt;

                    students.add(student);

                    area.append(student + "\n");

                    JOptionPane.showMessageDialog(frame,
                            "Student Added Successfully!");

                    txtName.setText("");
                    txtId.setText("");
                    txtDpt.setText("");
                }
            }
        });

        // Clear
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                txtName.setText("");
                txtId.setText("");
                txtDpt.setText("");
                area.setText("");
                students.clear();
            }
        });

        // Search
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String id = JOptionPane.showInputDialog(
                        frame,
                        "Enter Student ID");

                boolean found = false;

                for (String student : students) {

                    if (student.contains("ID: " + id)) {

                        JOptionPane.showMessageDialog(frame,
                                student);

                        found = true;
                        break;
                    }
                }

                if (!found) {

                    JOptionPane.showMessageDialog(frame,
                            "Student Not Found!");
                }
            }
        });

        // Update
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String id = JOptionPane.showInputDialog(
                        frame,
                        "Enter Student ID");

                boolean found = false;

                for (int i = 0; i < students.size(); i++) {

                    if (students.get(i).contains("ID: " + id)) {

                        String newName = JOptionPane.showInputDialog(
                                frame,
                                "Enter New Name");

                        String newDept = JOptionPane.showInputDialog(
                                frame,
                                "Enter New Department");

                        String updatedStudent =
                                "Name: " + newName +
                                        " | ID: " + id +
                                        " | Department: " + newDept;

                        students.set(i, updatedStudent);

                        area.setText("");

                        for (String s : students) {
                            area.append(s + "\n");
                        }

                        JOptionPane.showMessageDialog(frame,
                                "Student Updated Successfully!");

                        found = true;
                        break;
                    }
                }

                if (!found) {

                    JOptionPane.showMessageDialog(frame,
                            "Student Not Found!");
                }
            }
        });

        // Delete
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String id = JOptionPane.showInputDialog(
                        frame,
                        "Enter Student ID");

                boolean found = false;

                for (int i = 0; i < students.size(); i++) {

                    if (students.get(i).contains("ID: " + id)) {

                        students.remove(i);

                        area.setText("");

                        for (String s : students) {
                            area.append(s + "\n");
                        }

                        JOptionPane.showMessageDialog(frame,
                                "Student Deleted Successfully!");

                        found = true;
                        break;
                    }
                }

                if (!found) {

                    JOptionPane.showMessageDialog(frame,
                            "Student Not Found!");
                }
            }
        });

        // Save to File
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    FileWriter writer =
                            new FileWriter("students.txt");

                    for (String student : students) {
                        writer.write(student + "\n");
                    }

                    writer.close();

                    JOptionPane.showMessageDialog(frame,
                            "Data Saved Successfully!");

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(frame,
                            "Error Saving File!");
                }
            }
        });

        // Add Components
        frame.add(labelName);
        frame.add(txtName);

        frame.add(labelId);
        frame.add(txtId);

        frame.add(labelDpt);
        frame.add(txtDpt);

        frame.add(addButton);
        frame.add(clearButton);

        frame.add(searchButton);
        frame.add(updateButton);
        frame.add(deleteButton);
        frame.add(saveButton);

        frame.add(scrollPane);

        frame.setVisible(true);
    }
}