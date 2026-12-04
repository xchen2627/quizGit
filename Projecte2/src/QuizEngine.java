import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    private int min_preguntas;
    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameHistory;
    private Scanner scanner;

    public QuizEngine() {
        this.min_preguntas = 5;
        this.questionBank = new QuestionBank();
        this.gameHistory = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== QUIZ DE PREGUNTAS SOBRE MASCOTAS ===");
            System.out.println("1. Jugar una partida");
            System.out.println("2. Ver estadísticas");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("Introduce tu nombre de usuario: ");
                    String username = scanner.nextLine().trim();
                    if (username.isEmpty()) {
                        username = "Jugador";
                    }
                    int category = selectCategory();
                    int count = selectQuestionCount();
                    playRound(username, category, count);
                    break;
                case "2":
                    printStatistics();
                    break;
                case "3":
                    running = false;
                    System.out.println("¡Gracias por jugar!");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }
    }

    private int selectCategory() {
        int category = 0;
        while (category != 1 && category != 2) {
            System.out.println("\nSelecciona una categoría:");
            System.out.println("1. Cuidados diarios");
            System.out.println("2. Adopción");
            System.out.print("Categoría (1 o 2): ");
            try {
                category = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                category = 0;
            }
            if (category != 1 && category != 2) {
                System.out.println("Por favor, introduce 1 o 2.");
            }
        }
        return category;
    }

    private int selectQuestionCount() {
        int count = 0;
        while (count < min_preguntas || count > 20) {
            System.out.print("¿Cuántas preguntas quieres responder? (" + min_preguntas + "-20): ");
            try {
                count = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                count = 0;
            }
            if (count < min_preguntas || count > 20) {
                System.out.println("Introduce un número válido entre " + min_preguntas + " y 20.");
            }
        }
        return count;
    }

    private void playRound(String username, int category, int count) {
        Question[] questions = questionBank.getRandomQuestions(category, count);
        int correct = 0;

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            System.out.println("\nPregunta " + (i + 1) + ": " + q.getText());

            for (Answer ans : q.getAnswers()) {
                System.out.println("  " + ans.getLetter() + ") " + ans.getText());
            }

            char userLetter = ' ';
            while (userLetter != 'A' && userLetter != 'B' && userLetter != 'C') {
                System.out.print("Tu respuesta (A, B o C): ");
                String input = scanner.nextLine().trim().toUpperCase();
                if (input.length() == 1) {
                    userLetter = input.charAt(0);
                }
                if (userLetter != 'A' && userLetter != 'B' && userLetter != 'C') {
                    System.out.println("Entrada inválida. Escribe A, B o C.");
                }
            }

            if (q.isCorrect(userLetter)) {
                System.out.println("¡Correcto!");
                correct++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta era: " + q.getCorrectLetter());
            }
        }

        int incorrect = questions.length - correct;
        gameHistory.add(new GameRecord(username, correct, incorrect));
        showResults(username, correct, questions.length);
    }

    private void showResults(String username, int correct, int total) {
        System.out.println("\n--- RESULTADOS DE LA PARTIDA ---");
        System.out.println("Jugador: " + username);
        System.out.println("Aciertos: " + correct + " de " + total);
        System.out.println("Fallos: " + (total - correct));
    }

    public void printStatistics() {
        System.out.println("\n--- HISTORIAL DE PARTIDAS ---");
        if (gameHistory.isEmpty()) {
            System.out.println("Aún no se ha jugado ninguna partida.");
        } else {
            for (GameRecord record : gameHistory) {
                System.out.println(record);
            }
        }
    }
}

