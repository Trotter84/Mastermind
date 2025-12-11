import java.util.Random;


public class Logic {

    private static int numOfRounds = 8;
    private Peg peg = new Peg();
    private int[] secretCode = new int[4];

    private boolean[] usedGuess = new boolean[4];
    private boolean[] usedSecret = new boolean[4];
    private int posColMatch = 0, colMatch = 0;
    private String[] keyCode = new String[]{peg.getKeyPegs(2), peg.getKeyPegs(2), peg.getKeyPegs(2), peg.getKeyPegs(2)};

    private static boolean isColorBlind = false;

    public void setSecretCode() {
        Random rand = new Random();
        for (int i = 0; i < secretCode.length; i++) {
            secretCode[i] = rand.nextInt(1, 7);
        }
    }

    public String secretInColor() {
        String value = "";
        for (int i : getSecretCode()) {
            value += peg.getCodePeg(i - 1);
        }
        return value;
    }

    public String[] getKeyCode() {
        return keyCode;
    }

    public void setColorBlind(boolean isColorBlind) {
        this.isColorBlind = isColorBlind;
    }

    public int getNumOfRounds() {
        return numOfRounds;
    }

    public int[] getSecretCode() {
        return secretCode;
    }

    public boolean getColorBlind() {
        return isColorBlind;
    }

    public void compareGuessToSecret(int[] secretCode, int[] playerGuess) {
//        TODO: Create targetVal from each index value and compare to that
        checkPosAndColorMatch(playerGuess);
        checkColorMatch(playerGuess);
        String keyCodeString = "";
        for (String k : keyCode) {
            keyCodeString += k;
        }
        System.out.println("KeyCode: " + keyCodeString);
        System.out.println("___________________________________________________________________");
//        String guess = "";
//        int currentIndex;
//        String secret = "";
//        int targetVal;
//        for (int s : secretCode) {
//            secret += s;
//        }
//        for (int g : playerGuess) {
//            guess += g;
//        }
//        for (int p : playerGuess) {
//            currentIndex = p;
////            hasItem(currentIndex);
//            System.out.println();
//            for (int s : secretCode) {
//                targetVal = s;
//                System.out.println("========================================================");
//                System.out.println("playerGuess: " + playerGuess + "\nsecretCode: " + secretCode);
//                if (currentIndex == targetVal) {
//                    System.out.println("They match!\n" + "p: " + p + "\ts: " + s);
//                }
//                System.out.println("They don't match\n" + "p: " + p + "\ts: " + s);
//                System.out.println(playerGuess[i]);
//                System.out.println(secretCode[i]);
//            }
//        }
//        System.out.println("Player guess: " + guess);
//        System.out.println("Secret code: " + secret);
    }

    public void checkPosAndColorMatch(int[] playerGuess) {
        for (int i = 0; i < secretCode.length; i++) {
            if (playerGuess[i] == secretCode[i]) {
                keyCode[posColMatch + colMatch] = peg.getKeyPegs(0);
                posColMatch++;
                usedGuess[i] = true;
                usedSecret[i] = true;
            }
        }
    }

    public void checkColorMatch(int[] playerGuess) {
        for (int i = 0; i < secretCode.length; i++) {
            if (usedGuess[i])
                continue;
            for (int x = 0; x < secretCode.length; x++) {
                if (usedSecret[x])
                    continue;
                if (playerGuess[i] == secretCode[x]) {
                    keyCode[posColMatch + colMatch] = peg.getKeyPegs(1);
                    colMatch++;
                    usedSecret[x] = true;
//                    TODO: Come back here
                    break;
                }
            }
        }
    }

//    public boolean hasItem(int currentIndex) {
//        for (int i = 0; i <secretCode.length; i++) {
//            if (secretCode[i] == currentIndex) {
//                if (i == )
//                return true;
//            }
//        }
//        return false;
//    }

    public void showLegend() {
        System.out.println(peg.getKeyPegs(0) + ": Indicates a Code Peg of the right color and in the right position.");
        System.out.println(peg.getKeyPegs(1) + ": Indicates a Code Peg of the right color but in the wrong position.");
        System.out.println(peg.getKeyPegs(2) + ": Indicates a color that does not appear at all in the secret code.");
    }

    @Override
    public String toString() {
        String secretNum = "";
        for (int i : getSecretCode()) {
            secretNum += "\u001B[40m" + " " + i + " " + "\u001B[0m";
        }

        return "Game has " + getNumOfRounds() + " rounds.\n" + "Secret Code: " + (isColorBlind ? secretNum : secretInColor());
    }

}
