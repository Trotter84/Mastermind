import java.util.Scanner;


public class Player {

    private static int[] guess = new int[4];
    private Peg peg = new Peg();

    public Player() {
        setGuess(guess);
    }

    public void setGuess(int[] guess) {
        this.guess = guess;
    }

    public int[] getGuess() {
        return guess;
    }

    public String guessInColor() {
        String guessValue = "";
        for (int i : getGuess()) {
            guessValue += peg.getCodePeg(i - 1);
        }
        return guessValue;
    }

    public static int[] promptForGuess(String prompt, Peg pegs) {
        int num = 0;
        int index = 0;
        boolean isGuessIncomplete = true;
        boolean isInvalid = true;

        do {
            while (isGuessIncomplete) {
                System.out.println(pegs);
                System.out.println("|" + ColorList.BLACK_BG + " 1  2  3  4  5  6 " + ColorList.RESET + "|");
                String input = promptForInput(prompt);
                try {
                    num = Integer.parseInt(input);
                    isInvalid = num < 0 || num > 6;
                } catch (NumberFormatException nfe) {
                    System.out.println("Your input was not a valid whole number. Please, try again.");
                    continue;
                }
                if (isInvalid) {
                    System.out.println("Your input must be a number between 0 and 6 inclusive. Please, try again.");
                } else {
                    guess[index] = num;
                    index++;
                    isGuessIncomplete = index < guess.length;
                }
            }
        } while (isInvalid);
        return guess;
    }

    public static String promptForInput(String prompt) {
        Scanner scanDan = new Scanner(System.in);
        if (prompt == null || prompt.isBlank()) {
            throw new IllegalArgumentException("The prompt cannot be null, empty, or just whitespace. prompt: '" + prompt + "'");
        }
        String input = null;
        boolean isInvalid = true;

        do {
            System.out.println(prompt);
            System.out.print("> ");
            input = scanDan.nextLine();
            if (input.equalsIgnoreCase("help") || input.equalsIgnoreCase("h")) {
                Logic logic = new Logic();
                logic.showLegend();
                continue;
            }
            isInvalid = input == null || input.isBlank();
            if (isInvalid) {
                String error = "Your input cannot be ";
                error += input == null ? "null. " : "empty. ";
                error += "Please, try again.";
                System.out.println(error);
            }
        } while (isInvalid);
        return input;
    }

    @Override
    public String toString() {
        String num = "";
        for (int i : getGuess()) {
            num += i;
        }
        return "Your guess: " + num + "\n" + guessInColor();
//        return "Your guess: " + guessInColor();
    }
}
