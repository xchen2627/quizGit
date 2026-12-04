import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String username;
    private String endDateTime;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord(String username, int correct, int incorrect) {
        this.username = username;
        this.correctAnswers = correct;
        this.incorrectAnswers = incorrect;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        this.endDateTime = LocalDateTime.now().format(formatter);
    }

    @Override
    public String toString() {
        return String.format("Player: %-15s | Ended: %s | Correct: %2d | Incorrect: %2d",
                username, endDateTime, correctAnswers, incorrectAnswers);
    }
}

