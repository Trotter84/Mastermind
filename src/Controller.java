public class Controller {

    private static Logic logic = new Logic();
    private static Board board = new Board();
    private static Peg peg = new Peg();
    private static Player player = new Player();

    public static void run() {
        startGame();
    }

    public static void startGame() {
//        String choice = Player.promptForInput("Choose a mode: 1. Player v CPU 2. Player v Player:");
//        switch (choice) {
//            case 1:
//                logic.setSecretCode(isCPU);
//                break;
//            case 2:
//                logic.setSecretCode(!isCPU);
//                player.promptForGuess("Enter your secret code...\nKEEP IT SECRET AND DON'T FORGET!", peg);
//                break;
//            default:
        
        logic.setSecretCode();

        System.out.println(logic);
        System.out.println();
        Player.promptForGuess("Enter your guess...", peg);
        System.out.println(player);
        startRound();
    }

    public static void startRound() {
        logic.compareGuessToSecret(logic.getSecretCode(), player.getGuess());
    }

}
