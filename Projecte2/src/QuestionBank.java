import java.util.Random;

public class QuestionBank {
    private static final int QUESTIONS_PER_CATEGORY = 20;

    private int max_preguntas;
    private Question[] dailyCareQuestions;
    private Question[] adoptionQuestions;

    public QuestionBank() {
        this.max_preguntas = 20;
        this.dailyCareQuestions = new Question[max_preguntas];
        this.adoptionQuestions = new Question[max_preguntas];
        iniciQuestions();
    }

    public void iniciQuestions() {
        // Categoría 1: Cuidados diarios (Daily Care)
        dailyCareQuestions[0] = new Question(
                "¿Cada cuánto tiempo se debe renovar el agua fresca de una mascota?",
                new Answer[]{
                        new Answer('A', "Una vez a la semana", false),
                        new Answer('B', "Todos los días", true),
                        new Answer('C', "Solo cuando se termina por completo", false)
                }
        );
        dailyCareQuestions[1] = new Question(
                "¿Cuál de estos alimentos es tóxico para los perros?",
                new Answer[]{
                        new Answer('A', "Zanahoria cocida", false),
                        new Answer('B', "Arroz blanco", false),
                        new Answer('C', "Chocolate", true)
                }
        );
        dailyCareQuestions[2] = new Question(
                "¿Por qué es importante cepillar el pelaje con regularidad?",
                new Answer[]{
                        new Answer('A', "Evita nudos y elimina pelo muerto", true),
                        new Answer('B', "Cambia el color del pelaje", false),
                        new Answer('C', "Sustituye por completo el baño", false)
                }
        );
        dailyCareQuestions[3] = new Question(
                "¿Qué revisión veterinaria básica se recomienda anualmente?",
                new Answer[]{
                        new Answer('A', "Vacunación y desparasitación", true),
                        new Answer('B', "Corte de bigotes", false),
                        new Answer('C', "Radiografía dental mensual", false)
                }
        );
        dailyCareQuestions[4] = new Question(
                "¿Qué necesita un gato en casa para cuidar sus uñas de forma natural?",
                new Answer[]{
                        new Answer('A', "Un rascador adecuado", true),
                        new Answer('B', "Zapatos de goma", false),
                        new Answer('C', "Agua caliente diaria", false)
                }
        );

        // Categoría 2: Adopción (Adoption)
        adoptionQuestions[0] = new Question(
                "¿Qué es lo más importante antes de adoptar un animal?",
                new Answer[]{
                        new Answer('A', "Evaluar tiempo, espacio y presupuesto disponible", true),
                        new Answer('B', "Elegirlo solo por su apariencia en fotos", false),
                        new Answer('C', "Adoptar sin consultar al resto de la familia", false)
                }
        );
        adoptionQuestions[1] = new Question(
                "¿Qué documento suele firmarse al adoptar en una protectora?",
                new Answer[]{
                        new Answer('A', "Un contrato de adopción responsable", true),
                        new Answer('B', "Una licencia de comercio", false),
                        new Answer('C', "Un permiso de caza", false)
                }
        );
        adoptionQuestions[2] = new Question(
                "¿Cómo debe ser la adaptación de un animal recién adoptado?",
                new Answer[]{
                        new Answer('A', "Progresiva, tranquila y con paciencia", true),
                        new Answer('B', "Con muchas visitas el primer día", false),
                        new Answer('C', "Dejándolo solo todo el día desde el inicio", false)
                }
        );
        adoptionQuestions[3] = new Question(
                "¿Qué identificación obligatoria suele llevar un animal adoptado?",
                new Answer[]{
                        new Answer('A', "Microchip registrado", true),
                        new Answer('B', "Solo un collar de tela sin datos", false),
                        new Answer('C', "Ninguna identificación", false)
                }
        );
        adoptionQuestions[4] = new Question(
                "¿Qué ventaja tiene adoptar un animal adulto?",
                new Answer[]{
                        new Answer('A', "Su carácter y tamaño ya están definidos", true),
                        new Answer('B', "No necesita paseos ni atención", false),
                        new Answer('C', "No requiere alimentación especial", false)
                }
        );
    }

    public Question[] getRandomQuestions(int category, int count) {
        Question[] source = (category == 1) ? dailyCareQuestions : adoptionQuestions;
        int totalAvailable = source.length;
        int finalCount = Math.min(count, totalAvailable);

        // Copia temporal para mezclar sin alterar el array original
        Question[] copy = new Question[totalAvailable];
        for (int i = 0; i < totalAvailable; i++) {
            copy[i] = source[i];
        }

        Random rand = new Random();
        for (int i = totalAvailable - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Question temp = copy[i];
            copy[i] = copy[j];
            copy[j] = temp;
        }

        Question[] selected = new Question[finalCount];
        for (int i = 0; i < finalCount; i++) {
            selected[i] = copy[i];
        }
        return selected;
    }
}

