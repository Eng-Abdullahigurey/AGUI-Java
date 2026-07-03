import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizFrame extends JFrame implements ActionListener {

    private Quiz quiz;

    private JLabel lblTitle, lblQuestion;
    private JTextField txtName;
    private JRadioButton[] options;
    private ButtonGroup group;
    private JButton btnNext, btnSubmit;

    public QuizFrame(Quiz quiz) {
        this.quiz = quiz;

        setTitle("Smart Exam & Quiz Simulator");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createTopPanel();
        createCenterPanel();
        createBottomPanel();
        loadQuestion();

        setVisible(true);
    }

    private void createTopPanel() {
        JPanel top = new JPanel(new GridLayout(2, 1));

        lblTitle = new JLabel("Smart Exam & Quiz Simulator", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));

        txtName = new JTextField();
        txtName.setBorder(BorderFactory.createTitledBorder("Student Name"));

        top.add(lblTitle);
        top.add(txtName);
        add(top, BorderLayout.NORTH);
    }

    private void createCenterPanel() {
        JPanel center = new JPanel(new GridLayout(5, 1));

        lblQuestion = new JLabel();
        options = new JRadioButton[4];
        group = new ButtonGroup();

        center.add(lblQuestion);

        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            group.add(options[i]);
            center.add(options[i]);
        }

        add(center, BorderLayout.CENTER);
    }

    private void createBottomPanel() {
        JPanel bottom = new JPanel();

        btnNext = new JButton("Next");
        btnSubmit = new JButton("Submit");

        btnNext.addActionListener(this);
        btnSubmit.addActionListener(this);

        bottom.add(btnNext);
        bottom.add(btnSubmit);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadQuestion() {
        Question q = quiz.getCurrentQuestion();
        lblQuestion.setText(q.getQuestionText());

        String[] opts = q.getOptions();
        for (int i = 0; i < opts.length; i++) {
            options[i].setText(opts[i]);
        }

        group.clearSelection();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int selected = getSelectedOption();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Select an option!");
            return;
        }

        quiz.submitAnswer(selected);

        if (e.getSource() == btnNext && quiz.hasNextQuestion()) {
            quiz.nextQuestion();
            loadQuestion();
        } else {
            showResult();
        }
    }

    private int getSelectedOption() {
        for (int i = 0; i < options.length; i++) {
            if (options[i].isSelected()) return i;
        }
        return -1;
    }

    private void showResult() {
        Result result = new Result(
                txtName.getText(),
                quiz.getScore(),
                quiz.getTotalQuestions()
        );

        ResultFileManager.save(result);

        JOptionPane.showMessageDialog(this,
                "Name: " + result.getStudentName() +
                        "\nScore: " + result.getScore() +
                        "\nPercentage: " + result.getPercentage() + "%" +
                        "\nGrade: " + result.getGrade()
        );

        System.exit(0);
    }
}
