import java.util.ArrayList;
import java.util.List;
public class Quiz {
    private List<Question> questions;
    private int currentIndex;
    private int score;
    public Quiz(List<Question> questions) {
        this.questions = questions;
        this.currentIndex = 0;
        this.score = 0;
    }
    public Question getCurrentQuestion() {
        return questions.get(currentIndex);
    }
    public void submitAnswer(int selectedIndex) {
        if (getCurrentQuestion().isCorrect(selectedIndex)) {
            score++;
        }
    }
    public boolean hasNextQuestion() {
        return currentIndex < questions.size() - 1;
    }

    public void nextQuestion() {
        currentIndex++;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    // Sample Quiz Data
    public static Quiz createSampleQuiz() {
        List<Question> list = new ArrayList<>();

        list.add(new Question(
                "What is Java?",
                new String[]{"Programming Language", "Operating System", "Browser", "Game"},
                0
        ));

        list.add(new Question(
                "Which keyword creates an object?",
                new String[]{"class", "new", "static", "void"},
                1
        ));

        list.add(new Question(
                "Which company owns Java?",
                new String[]{"Google", "Microsoft", "Oracle", "Apple"},
                2
        ));

        list.add(new Question(
                "What does AWT stand for?",
                new String[]{"Abstract Window Tool", "Abstract Window Toolkit", "Window", "Window Toolkit"},
                1
        ));

        return new Quiz(list);
    }
}
