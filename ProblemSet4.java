import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ProblemSet4 {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Would you like to encrypt or decrypt? (e/d): ");
        String choice = in.nextLine().trim().toLowerCase();
        System.out.print("Enter the shift value (number): ");
        int shift = in.nextInt();
        in.nextLine();
        System.out.print("Enter your message: ");
        String message = in.nextLine();

        if (choice.equals("d")) {
            shift = -shift;
        }

        String result = caesarCipher(message, shift);
        System.out.println("Result: " + result);

        password();
        GAN();
        DAO();

        in.close();
    }

    public static String caesarCipher(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int shifted = (c - base + shift) % 26;
                if (shifted < 0) shifted += 26;
                result.append((char) (base + shifted));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static void password() {
        ArrayList<String> passwords = new ArrayList<>();
        Random random = new Random();

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{};:,.<>?/";
        String allChars = upper + lower + digits + special;

        System.out.println("Type 'generate' to create a password or 'quit' to exit.");

        while (true) {
            System.out.print("Command: ");
            String command = in.nextLine().trim().toLowerCase();
            if (command.equals("quit")) {
                System.out.println("\nGenerated Passwords:");
                for (int i = 0; i < passwords.size(); i++) {
                    System.out.println((i + 1) + ": " + passwords.get(i));
                }
                System.out.println("Goodbye!");
                break;
            } else if (command.equals("generate")) {
                String password = generatePassword(random, upper, lower, digits, special, allChars);
                passwords.add(password);
                System.out.println("Generated Password: " + password);
            } else {
                System.out.println("Invalid command. Type 'generate' or 'quit'.");
            }
        }
    }

    private static String generatePassword(Random random, String upper, String lower, String digits, String special, String allChars) {
        StringBuilder password = new StringBuilder();
        password.append(upper.charAt(random.nextInt(upper.length())));
        password.append(lower.charAt(random.nextInt(lower.length())));
        password.append(special.charAt(random.nextInt(special.length())));
        while (password.length() < 8) {
            password.append(allChars.charAt(random.nextInt(allChars.length())));
        }
        return shuffleString(password.toString(), random);
    }

    private static String shuffleString(String input, Random random) {
        char[] array = input.toCharArray();
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
        return new String(array);
    }

    public static void GAN() {
        System.out.println("Choose a mode:");
        System.out.println("1. Player guesses the number");
        System.out.println("2. Computer guesses the number");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = in.nextInt();
        in.nextLine();

        if (choice == 1) {
            playerGuessesTheNumber();
        } else if (choice == 2) {
            computerGuessesTheNumber();
        } else {
            System.out.println("Invalid choice. Exiting program.");
        }
    }

    public static void playerGuessesTheNumber() {
        Random random = new Random();
        int secret = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;
        ArrayList<Integer> guesses = new ArrayList<>();

        System.out.println("I'm thinking of a number between 1 and 100...");

        while (true) {
            guess = userGuess();
            attempts++;
            guesses.add(guess);

            if (guess < secret) {
                System.out.println("Too low!");
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! The number was " + secret + ".");
                System.out.println("You guessed it in " + attempts + " tries.");
                System.out.println("Your guesses: " + guesses);
                break;
            }
        }
    }

    public static void computerGuessesTheNumber() {
        int low = 1;
        int high = 100;
        int attempts = 0;
        String feedback;

        System.out.println("Think of a number between 1 and 100.");
        System.out.println("The computer will try to guess it.");

        while (low <= high) {
            int guess = computerGuess(low, high);
            attempts++;
            System.out.println("Computer guesses: " + guess);
            System.out.print("Is it correct, too high, or too low? (c/h/l): ");
            feedback = in.nextLine().trim().toLowerCase();

            if (feedback.equals("c")) {
                System.out.println("The computer guessed your number in " + attempts + " tries!");
                break;
            } else if (feedback.equals("h")) {
                high = guess - 1;
            } else if (feedback.equals("l")) {
                low = guess + 1;
            } else {
                System.out.println("Invalid input. Please enter c, h, or l.");
            }
        }
    }

    public static int userGuess() {
        while (true) {
            System.out.print("Enter your guess (1-100): ");
            if (in.hasNextInt()) {
                int guess = in.nextInt();
                in.nextLine();
                if (guess >= 1 && guess <= 100) {
                    return guess;
                } else {
                    System.out.println("Number must be between 1 and 100.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                in.nextLine();
            }
        }
    }

    public static int computerGuess(int low, int high) {
        return low + (high - low) / 2;
    }

    public static void DAO() {
        System.out.print("Enter sensitive data: ");
        String data = in.nextLine();
        System.out.print("Enter number of characters to reveal: ");
        int revealedLength = in.nextInt();
        in.nextLine();

        if (isValidInput(data, revealedLength)) {
            String result = obfuscateData(data, revealedLength);
            System.out.println("Obfuscated Data: " + result);
        } else {
            System.out.println("Invalid input. Data must be longer than the number of revealed characters.");
        }
    }

    public static String obfuscateData(String data, int revealedLength) {
        StringBuilder obfuscated = new StringBuilder();
        for (int i = 0; i < data.length(); i++) {
            if (i < data.length() - revealedLength) {
                if (Character.isDigit(data.charAt(i)) || Character.isLetter(data.charAt(i))) {
                    obfuscated.append('*');
                } else {
                    obfuscated.append(data.charAt(i));
                }
            } else {
                obfuscated.append(data.charAt(i));
            }
        }
        return obfuscated.toString();
    }

    public static boolean isValidInput(String data, int revealedLength) {
        return data.length() > revealedLength && revealedLength >= 0;
    }
}
