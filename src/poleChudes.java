import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class poleChudes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean playAgain = true;

        while (playAgain) {

            //НАЧАЛО ИГРЫ

            //Создаем список слов
            ArrayList<String> words = new ArrayList<>();
            fillWords(words);

            //Берем случайное слово
            String word = pickRandomWord(words).toLowerCase();

            //Создаем скрытое слово "___"
            StringBuilder hidden = createHidden(word.length());

            //Переменные
            int score = 0;
            int misses = 0;
            int limit = 7;

            ArrayList<Character> guesses = new ArrayList<>();

            //Основной цикл
            while (!isWon(hidden) && misses < limit) {

                status(hidden, score, misses, limit, guesses);

                char letter = readLetter(sc);

                if (guesses.contains(letter)) {
                    System.out.println("Вы уже вводили эту букву!");
                    continue;
                }

                guesses.add(letter);

                int foundCount = processGuess(word, hidden, letter);

                if (foundCount > 0) {
                    System.out.println("Откройте букву " + letter + " !");
                    score += foundCount * 10;
                } else {
                    misses++;
                    System.out.println("Такой буквы нет!");
                }
            }

            // КОНЕЦ ИГРЫ

            if (isWon(hidden)) {
                System.out.println("\nПобеда! Слово: " + word);
                System.out.println("Ваши очки: " + score);
            } else {
                System.out.println("\nПоражение! Загаданное слово: " + word);
            }

            //Спросить о продолжении

            System.out.println("\n Хотите сыграть еще раз? (да/нет)");
            String answer = sc.nextLine().toLowerCase().trim();

            if (!answer.equals("да")) {
                playAgain = false;
                System.out.println("Спасибо за игру!");
            }

        }
    }

    //Методы:

    //Список слов
    public static void fillWords(ArrayList<String> words) {
        words.add("computer");
        words.add("java");
        words.add("programming");
        words.add("student");
        words.add("keyboard");
        words.add("university");
    }

    //Выбор рандомного
    public static String pickRandomWord(ArrayList<String> words) {
        Random rand = new Random();
        int index = rand.nextInt(words.size());
        return words.get(index);
    }

    //Создаем скрытое слово из '_'
    public static StringBuilder createHidden(int length) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append("_");
        }

        return sb;
    }

    //Проверка выигрыша
    public static boolean isWon(StringBuilder hidden) {
        return hidden.indexOf("_") == -1;
    }

    //Состояние игры
    public static void status(StringBuilder hidden, int score, int misses, int limit, ArrayList<Character> guesses) {
        System.out.println("\n Слово: "+hidden);
        System.out.println("Очки: " + score);
        System.out.println("Ошибки: " + misses + " из " + limit);
        System.out.println("Введенные буквы: " + guesses);
    }

    //Чтение буквы пользователя
    public static char readLetter(Scanner sc) {
        System.out.println("Введите букву: ");
        String input = sc.nextLine().toLowerCase();

        while (input.length() == 0 || !Character.isLetter(input.charAt(0))) {
            System.out.println("Введите еще раз корректно - ОДНУ букву: ");
            input = sc.nextLine().toLowerCase();
        }

        return input.charAt(0);
    }

    //Проверка буквы
    public static int processGuess(String word, StringBuilder hidden, char letter) {
        int count = 0;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter && hidden.charAt(i) == '_') {
                hidden.setCharAt(i, letter);
                count++;
            }
        }

        return count;
    }
}
