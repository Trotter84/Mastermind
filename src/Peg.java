public class Peg {

    private final String[] codePegs = new String[]{
            CodePeg.RED.getColor(),
            CodePeg.BLUE.getColor(),
            CodePeg.GREEN.getColor(),
            CodePeg.PURPLE.getColor(),
            CodePeg.CYAN.getColor(),
            CodePeg.YELLOW.getColor()
    };
    private final String[] keyPegs = new String[]{
            KeyPeg.RED.getColor(), KeyPeg.WHITE.getColor(), KeyPeg.BLANK.getColor()
    };

    // TODO: Overload

    /**
     * Use this method to retrieve items from CodePeg array.
     *
     * @return The CodePeg array as a String
     */
    public String getCodePegs() {
        String pegs = "";
//    TODO: foreach loop
        for (String color : codePegs) {
            pegs += color;
        }
        return pegs;
    }

    /**
     * Use this method to retrieve a single item from CodePeg array.
     *
     * @param index - Determines which element in array to return
     * @return The selected index from the CodePeg array as a String
     */
    public String getCodePeg(int index) {
        if (index >= 0 && index <= codePegs.length) {
            return codePegs[index];
        }
        return null;
    }

    /**
     * Use this method to retrieve items from KeyPeg array.
     *
     * @return The KeyPeg array as a String
     */
    public String getKeyPegs() {
        String pegs = "";
        for (String color : keyPegs) {
            pegs += color;
        }
        return pegs;
    }

    /**
     * Use this method to retrieve a single item from KeyPeg array.
     *
     * @param index - Determines which element in array to return
     * @return The selected index from the KeyPeg array as a String
     */
    public String getKeyPegs(int index) {
        if (index >= 0 && index <= keyPegs.length) {
            return keyPegs[index];
        }
        return null;
    }

    @Override
    public String toString() {
        return "|" + getCodePegs() + "|";
    }
}
