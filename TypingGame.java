import java.util.Random;
import java.util.Scanner;

public class TypingGame {
    private static final String[] WORDS = {"apple", "banana", "cherry", "date", "elderberry", "fig", "grape", "honeydew", "icecream", "jackfruit", "kiwi", "lemon", "mango", "nectarine", "orange", "pineapple", "quince", "raspberry", "strawberry", "tangerine", "ugli", "victoria", "watermelon", "xigua", "yellow", "zucchini"};

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String randomWord = WORDS[random.nextInt(WORDS.length)];
            System.out.println("Your word is: " + randomWord);

            long startTime = System.currentTimeMillis();
            String userInput = scanner.nextLine();
            long endTime = System.currentTimeMillis();

            if (randomWord.equals(userInput)) {
                System.out.println("Great! You typed in " + (endTime - startTime) / 1000 + " seconds.");
            } else {
                System.out.println("Oops! The correct word was " + randomWord + ".");
            }

            System.out.println("Do you want to play again? (yes/no)");
            String playAgain = scanner.nextLine();
            if (!playAgain.equalsIgnoreCase("yes")) {
                break;
            }
        }

        scanner.close();
    }
}
