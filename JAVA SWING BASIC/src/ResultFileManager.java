import java.io.FileWriter;
import java.time.LocalDate;

public class ResultFileManager {

    public static void save(Result result) {
        try (FileWriter fw = new FileWriter("results.csv", true)) {
            fw.write(
                    result.getStudentName() + "," +
                            result.getScore() + "," +
                            result.getPercentage() + "," +
                            result.getGrade() + "," +
                            LocalDate.now() + "\n"
            );
        } catch (Exception e) {
            System.out.println("File Error!");
        }
    }
}
