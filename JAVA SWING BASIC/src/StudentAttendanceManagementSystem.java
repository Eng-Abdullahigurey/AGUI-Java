import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

// MAIN CLASS
public class StudentAttendanceManagementSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginAdmin::new);
    }
}

// ADMIN LOGIN SYSTEM
class LoginAdmin extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginAdmin() {
        setTitle("Admin Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        panel.add(new JLabel());
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (username.equals("Admin") && password.equals("13137990")) {
            new Dashboard();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid login", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

// DASHBOARD
class Dashboard extends JFrame {
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Attendance> attendanceList = new ArrayList<>();

    public Dashboard() {
        setTitle("Student Attendance Management System");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton addStudentBtn = new JButton("Add Student");
        JButton markAttendanceBtn = new JButton("Mark Attendance");
        JButton viewAttendanceBtn = new JButton("View Attendance");

        addStudentBtn.addActionListener(e -> new AddStudent());
        markAttendanceBtn.addActionListener(e -> new MarkAttendance());
        viewAttendanceBtn.addActionListener(e -> new ViewAttendance());

        panel.add(addStudentBtn);
        panel.add(markAttendanceBtn);
        panel.add(viewAttendanceBtn);

        add(panel);
        setVisible(true);
    }
}

// STUDENT CLASS
class Student {
    String name;
    String id;
    String section;

    public Student(String name, String id, String section) {
        this.name = name;
        this.id = id;
        this.section = section;
    }
}

// ATTENDANCE CLASS
class Attendance {
    String studentId;
    String date;
    String status;

    public Attendance(String studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }
}

// ADD STUDENT
class AddStudent extends JFrame {
    JTextField nameField;
    JTextField idField;
    JTextField sectionField;

    public AddStudent() {
        setTitle("Add Student");
        setSize(300, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Section:"));
        sectionField = new JTextField();
        panel.add(sectionField);

        JButton addBtn = new JButton("Add Student");
        panel.add(new JLabel());
        panel.add(addBtn);

        addBtn.addActionListener(e -> addStudent());

        add(panel);
        setVisible(true);
    }

    private void addStudent() {
        String name = nameField.getText();
        String id = idField.getText();
        String section = sectionField.getText();

        if (name.isEmpty() || id.isEmpty() || section.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Dashboard.students.add(new Student(name, id, section));
        JOptionPane.showMessageDialog(this, "Student added successfully!");
        dispose();
    }
}

// MARK ATTENDANCE
class MarkAttendance extends JFrame {
    JTextField idField;
    JTextField dateField;
    JTextField statusField;

    public MarkAttendance() {
        setTitle("Mark Attendance");
        setSize(300, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Date (DD-MM-YYYY):"));
        dateField = new JTextField();
        panel.add(dateField);

        panel.add(new JLabel("Status (Present/Absent):"));
        statusField = new JTextField();
        panel.add(statusField);

        JButton markBtn = new JButton("Mark Attendance");
        panel.add(new JLabel());
        panel.add(markBtn);

        markBtn.addActionListener(e -> markAttendance());

        add(panel);
        setVisible(true);
    }

    private void markAttendance() {
        String studentId = idField.getText();
        String date = dateField.getText();
        String status = statusField.getText();

        if (studentId.isEmpty() || date.isEmpty() || status.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if student exists
        boolean found = false;
        for (Student s : Dashboard.students) {
            if (s.id.equals(studentId)) {
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Student ID not found", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Dashboard.attendanceList.add(new Attendance(studentId, date, status));
        JOptionPane.showMessageDialog(this, "Attendance marked successfully!");
        dispose();
    }
}

// VIEW ATTENDANCE
class ViewAttendance extends JFrame {
    public ViewAttendance() {
        setTitle("View Attendance");
        setSize(500, 300);
        setLocationRelativeTo(null);

        String[] columns = {"Student ID", "Student Name", "Section", "Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Attendance a : Dashboard.attendanceList) {
            // Get student info
            String studentName = "";
            String section = "";
            for (Student s : Dashboard.students) {
                if (s.id.equals(a.studentId)) {
                    studentName = s.name;
                    section = s.section;
                    break;
                }
            }
            model.addRow(new Object[]{a.studentId, studentName, section, a.date, a.status});
        }

        JTable table = new JTable(model);
        add(new JScrollPane(table));
        setVisible(true);
    }
}
