import java.util.Random;


public class Logic {

    private static int numOfRounds = 8;
    private Peg peg = new Peg();
    private int[] secretCode = new int[4];

    private static boolean[] usedGuess = new boolean[4];
    private static boolean[] usedSecret = new boolean[4];
    private static int posColMatch = 0, colMatch = 0;
    private static String[] keyCode = new String[4];
    private static boolean isCodeBroken = false;
    private static boolean isColorBlind = false;

    public Logic() {
        setSecretCode();
        setKeyCode(keyCode);
    }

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

    private void setKeyCode(String[] keyCode) {
        for (int i = 0; i < keyCode.length; i++) {
            keyCode[i] = peg.getKeyPegs(2);
        }
    }

    public String getKeyCode() {
        String keyCodeString = "";
        for (String k : keyCode) {
            keyCodeString += k;
        }
        return "|" + keyCodeString + "|";
    }

    public boolean getIsCodeBroken() {
        return isCodeBroken;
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

    public String compareGuessToSecret(int[] playerGuess) {
        setKeyCode(keyCode);
        posColMatch = 0;
        colMatch = 0;
        checkPosAndColorMatch(playerGuess);
        checkColorMatch(playerGuess);
        return getKeyCode();

    }

    public void checkPosAndColorMatch(int[] playerGuess) {
        for (int i = 0; i < secretCode.length; i++) {
            if (playerGuess[i] == secretCode[i]) {
                keyCode[posColMatch + colMatch] = peg.getKeyPegs(0);
                posColMatch++;
                usedGuess[i] = true;
                usedSecret[i] = true;
                if (posColMatch == 4) {
                    isCodeBroken = true;
                }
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
                    break;
                }
            }
        }
    }

//    public boolean checkIfCodeBroke(int[] playerGuess) {
//        for (String i : keyCode) {
//            if (playerGuess)
//                if (i.equals(peg.getCodePeg(0))) {
//                    return true;
//                }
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
