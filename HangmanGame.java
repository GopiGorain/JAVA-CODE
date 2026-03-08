import java.util.Scanner;

public class HangmanGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the secret word: ");
        String secretWord = scanner.nextLine().toLowerCase();
        int attempts = 6; // Set maximum attempts
        StringBuilder guessedLetters = new StringBuilder();
        char[] wordToGuess = new char[secretWord.length()];

        for (int i = 0; i < secretWord.length(); i++) {
            wordToGuess[i] = '_'; // Initialize wordToGuess with underscores
        }

        boolean gameWon = false;
        while (attempts > 0 && !gameWon) {
            System.out.println("Word to guess: " + String.valueOf(wordToGuess));
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if (guessedLetters.toString().indexOf(guess) != -1) {
                System.out.println("You already guessed that letter!");
                continue;
            }

            guessedLetters.append(guess);
            boolean letterFound = false;
            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == guess) {
                    wordToGuess[i] = guess;
                    letterFound = true;
                }
            }

            if (!letterFound) {
                attempts--;
            }

            if (String.valueOf(wordToGuess).equals(secretWord)) {
                gameWon = true;
            }
        }

        if (gameWon) {
            System.out.println("Congratulations! You guessed the word: " + secretWord);
        } else {
            System.out.println("Sorry, you're out of attempts. The word was: " + secretWord);
        }
    }
}
