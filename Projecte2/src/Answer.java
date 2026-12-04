public class Answer {
    private char letter;
    private String text;
    private boolean isCorrect;

    public Answer(char letter, String text, boolean isCorrect) {
        this.letter = Character.toUpperCase(letter);
        this.text = text;
        this.isCorrect = isCorrect;
    }

    public char getLetter() {
        return letter;
    }

    public String getText() {
        return text;
    }

    public boolean isCorrect() {
        return isCorrect;
    }
}
