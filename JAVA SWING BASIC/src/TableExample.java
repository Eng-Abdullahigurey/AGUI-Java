import javax.swing.*;

public class TableExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Table Example");

        String[][] data = { {"1", "Alice" ,"500 $" , "Software"}, {"2", "Bob" , "450 $" , "AI"}, {"3", "Charlie" , "200 $" , "DR"} , {"4" , "Abdullahi" , "5500 $" , "Engineer"} , {"5" , "Hafso" , "500 $" , "MidWafer"}};
        String[] column = { "ID", "Name" , "Salary" , "Job Title"};

        JTable table = new JTable(data, column);
        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane);
        frame.setSize(300, 200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
