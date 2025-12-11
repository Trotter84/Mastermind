public class Controller {

    private static Logic logic = new Logic();
    public static Board board = new Board();
    public static Peg peg = new Peg();
    public static Player player = new Player();

    public static void run() {
        System.out.println("""
                                   
                                   
                                    ██████   ██████                    █████                                        ███                 █████
                                   ░░██████ ██████                    ░░███                                        ░░░                 ░░███\s
                                    ░███░█████░███   ██████    █████  ███████    ██████  ████████  █████████████   ████  ████████    ███████\s
                                    ░███░░███ ░███  ░░░░░███  ███░░  ░░░███░    ███░░███░░███░░███░░███░░███░░███ ░░███ ░░███░░███  ███░░███\s
                                    ░███ ░░░  ░███   ███████ ░░█████   ░███    ░███████  ░███ ░░░  ░███ ░███ ░███  ░███  ░███ ░███ ░███ ░███\s
                                    ░███      ░███  ███░░███  ░░░░███  ░███ ███░███░░░   ░███      ░███ ░███ ░███  ░███  ░███ ░███ ░███ ░███\s
                                    █████     █████░░████████ ██████   ░░█████ ░░██████  █████     █████░███ █████ █████ ████ █████░░████████
                                   ░░░░░     ░░░░░  ░░░░░░░░ ░░░░░░     ░░░░░   ░░░░░░  ░░░░░     ░░░░░ ░░░ ░░░░░ ░░░░░ ░░░░ ░░░░░  ░░░░░░░░\s
                                   
                                   
                                   """);
        System.out.println("type 'help' or 'h' anytime for key peg hints..");
        startGame();
    }

    public static void startGame() {

        setColorBlindMode();

        System.out.println(board.buildBoard(logic.getNumOfRounds()));
        startRound();
    }

    public static void startRound() {
        boolean isWinner = false;
        for (int i = 0; i < logic.getNumOfRounds(); i++) {

            Player.promptForGuess("Choose a peg..", peg);
            System.out.println();

            board.addRow(String.valueOf(player), logic.compareGuessToSecret(player.getGuess()));
            System.out.print(board.getFullBoard());
            System.out.println("\n\n");
            if (logic.getIsCodeBroken()) {
                i = logic.getNumOfRounds();
                isWinner = true;
            }
        }
        endingResults(isWinner);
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
        String choice = player.promptForInput("Testing mode: 1. Random guess. 2. Choose guess. 3. Show Secret Code.");
        switch (choice) {
            case "1":
                player.setRandomGuess();
                player.getGuess();
                break;
            case "2":
                break;
            case "3":
                System.out.println(logic);
                break;

        }
    }

    private static void endingResults(boolean isWinner) {
        if (isWinner) {
            System.out.println("""
                                       ░██       ░██ ░██                                          ░██\s
                                       ░██       ░██                                              ░██\s
                                       ░██  ░██  ░██ ░██░████████  ░████████   ░███████  ░██░████ ░██\s
                                       ░██ ░████ ░██ ░██░██    ░██ ░██    ░██ ░██    ░██ ░███     ░██\s
                                       ░██░██ ░██░██ ░██░██    ░██ ░██    ░██ ░█████████ ░██      ░██\s
                                       ░████   ░████ ░██░██    ░██ ░██    ░██ ░██        ░██         \s
                                       ░███     ░███ ░██░██    ░██ ░██    ░██  ░███████  ░██      ░██\s
                                       
                                       
                                       """);
        } else {
            System.out.println("""
                                       ░▒▓█▓▒░      ░▒▓██████▓▒░ ░▒▓███████▓▒░▒▓███████▓▒░▒▓████████▓▒░▒▓███████▓▒░ \s
                                       ░▒▓█▓▒░     ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░     ░▒▓█▓▒░      ░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░\s
                                       ░▒▓█▓▒░     ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░     ░▒▓█▓▒░      ░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░\s
                                       ░▒▓█▓▒░     ░▒▓█▓▒░░▒▓█▓▒░░▒▓██████▓▒░░▒▓██████▓▒░░▒▓██████▓▒░ ░▒▓███████▓▒░ \s
                                       ░▒▓█▓▒░     ░▒▓█▓▒░░▒▓█▓▒░      ░▒▓█▓▒░     ░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░\s
                                       ░▒▓█▓▒░     ░▒▓█▓▒░░▒▓█▓▒░      ░▒▓█▓▒░     ░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░\s
                                       ░▒▓████████▓▒░▒▓██████▓▒░░▒▓███████▓▒░▒▓███████▓▒░░▒▓████████▓▒░▒▓█▓▒░░▒▓█▓▒░\s
                                       
                                       """);
        }

    }
}
