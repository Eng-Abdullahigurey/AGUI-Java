import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class StudentGUI extends JFrame {

    JTable table;
    DefaultTableModel model;

    public StudentGUI() {

        setTitle("Student Dashboard");
        setSize(800, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Department");
        model.addColumn("Course");
        model.addColumn("Email");
        model.addColumn("Age");
        model.addColumn("Section");

        table = new JTable(model);

        JScrollPane pane =
                new JScrollPane(table);

        pane.setBounds(20, 20, 740, 320);

        add(pane);

        JButton loadBtn =
                new JButton("Load Data");

        loadBtn.setBounds(20, 360, 120, 30);

        add(loadBtn);

        loadBtn.addActionListener(
                e -> loadData()
        );

        setVisible(true);
    }

    public void loadData() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM students";

            assert con != null;
            PreparedStatement pst =
                    con.prepareStatement(sql);

            ResultSet rs =
                    pst.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dpt"),
                        rs.getString("course"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("section")
                });
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());

            e.printStackTrace();
        }
    }
}