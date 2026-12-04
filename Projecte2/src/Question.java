public class Question {
    private String text;
    private Answer[] answers;

    public Question(String text, Answer[] answers) {
        this.text = text;
        this.answers = answers;
    }

    public String getText() {
        return text;
    }

    public Answer[] getAnswers() {
        return answers;
    }

    public boolean isCorrect(char userLetter) {
        char normalized = Character.toUpperCase(userLetter);
        for (Answer answer : answers) {
            if (answer.getLetter() == normalized) {
                return answer.isCorrect();
            }
        }
        return false;
    }

    public char getCorrectLetter() {
        for (Answer answer : answers) {
            if (answer.isCorrect()) {
                return answer.getLetter();
            }
        }
        return ' ';
    }
}

