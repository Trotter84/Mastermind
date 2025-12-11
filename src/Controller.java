public class Controller {

    private static Logic logic = new Logic();
    private static Board board = new Board();
    private static Peg peg = new Peg();
    private static Player player = new Player();

    public static void run() {
        startGame();
    }

    public static void startGame() {
        setColorBlindMode();

        logic.setSecretCode();
        System.out.println(logic);
        startRound();
    }

    public static void startRound() {
        for (int i = 0; i < logic.getNumOfRounds(); i++) {
            Player.promptForGuess("Choose a peg..", peg);
            System.out.println(player);
            logic.compareGuessToSecret(logic.getSecretCode(), player.getGuess());
        }

    }

    public static void setColorBlindMode() {
        boolean isInvalid = true;

        do {
            String choice = player.promptForInput("Activate Color Blind Mode? y/n");
            switch (choice.toLowerCase()) {
                case "y", "yes":
                    logic.setColorBlind(true);
                    isInvalid = false;
                    break;
                case "n", "no":
                    logic.setColorBlind(false);
                    isInvalid = false;
                    break;
                case "dev":
                    devTesting();
                    isInvalid = false;
                    break;
                default:
                    System.out.println("Please input a valid response.");
            }
        } while (isInvalid);
    }

    public static void devTesting() {
        String choice = player.promptForInput("Testing mode: 1. Random guess. 2. Choose guess.");
        switch (choice) {
            case "1":
                player.setGuess();
                player.getGuess();
                break;
            case "2":
                Player.promptForGuess("Choose a peg..", peg);
                break;
        }
    }
}
