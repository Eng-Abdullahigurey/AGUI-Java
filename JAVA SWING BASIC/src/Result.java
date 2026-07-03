public class Result {

    private String studentName;
    private int score;
    private int totalQuestions;

    public Result(String studentName, int score, int totalQuestions) {
        this.studentName = studentName;
        this.score = score;
        this.totalQuestions = totalQuestions;
    }

    public int getPercentage() {
        return (score * 100) / totalQuestions;
    }

    public char getGrade() {
        int p = getPercentage();
        if (p >= 85) return 'A';
        else if (p >= 75) return 'B';
        else if (p >= 65) return 'C';
        else if (p >= 50) return 'D';
        else return 'F';
    }

    public String getStudentName() {
        return studentName;
    }

    public int getScore() {
        return score;
    }
}
