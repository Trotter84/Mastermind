import java.util.Random;


public class Logic {

    private static int numOfRounds = 8;
    private Peg peg = new Peg();
    private int[] secretCode = new int[4];

    public void setSecretCode() {
        Random rand = new Random();
        for (int i = 0; i < secretCode.length; i++) {
            secretCode[i] = rand.nextInt(6);
        }
    }

    public int getNumOfRounds() {
        return numOfRounds;
    }

    public int[] getSecretCode() {
        return secretCode;
    }

    public void compareGuessToSecret(int[] secretCode, int[] playerGuess) {
//        TODO: Create targetVal from each index value and compare to that
        String guess = "";
        int currentIndex;
        String secret = "";
        for (int s : secretCode) {
            secret += s;
        }
        for (int g : playerGuess) {
            guess += g;
        }
        for (int p : playerGuess) {
            currentIndex = p;
            System.out.println();
            System.out.println("playerGuess: " + playerGuess[p]);
            for (int s = 0; s < secretCode.length; s++) {
                System.out.println("========================================================");
                System.out.println("playerGuess: " + playerGuess[p] + "\nsecretCode: " + secretCode[s]);
                if (p == s) {
                    System.out.println("They match!\n" + "p: " + p + "\ts: " + s);
                }
                System.out.println("They don't match\n" + "p: " + p + "\ts: " + s);
//                System.out.println(playerGuess[i]);
//                System.out.println(secretCode[i]);
            }

        }
        System.out.println("Player guess: " + guess);
        System.out.println("Secret code: " + secret);

    }

    public String secretInColor() {
        String guessValue = "";
        for (int i : getSecretCode()) {
            guessValue += peg.getCodePeg(i);
        }
        return guessValue;
    }

    public void showLegend() {
        System.out.println(peg.getKeyPegs(0) + ": Indicates a Code Peg of the right color and in the right position.");
        System.out.println(peg.getKeyPegs(1) + ": Indicates a Code Peg of the right color but in the wrong position.");
        System.out.println(peg.getKeyPegs(2) + ": Indicates a color that does not appear at all in the secret code.");
    }

    @Override
    public String toString() {
        return "Game has " + getNumOfRounds() + " rounds.\n" + "Secret Code: " + secretInColor();
    }

}
