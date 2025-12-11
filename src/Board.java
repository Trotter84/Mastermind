import java.util.ArrayList;


public class Board {

    private final String[] blankRow = new String[4];
    private ArrayList<String> fullBoard = new ArrayList<>();

    public Board() {
        setBlankRow(blankRow);
    }

    private void setBlankRow(String[] blankRow) {
        for (int i = 0; i < blankRow.length; i++) {
            blankRow[i] = ColorList.BLACK_BG + " ○ " + ColorList.RESET;
        }
    }

    public String[] getBlankRow() {
        return blankRow;
    }

    public String getFullBoard() {
        String board = "";
        for (String i : fullBoard) {
            board += i;
        }
        return board;
    }

    public void addRow(String guessRow, String keyRow) {
        fullBoard.removeFirst();
        fullBoard.addLast(guessRow + "\t" + keyRow + "\n");
    }

    public String buildBoard(int rowCount) {
        String row = "";
        String board = "";

        for (String cell : getBlankRow()) {
            row += cell;
        }
        for (int i = 0; i < rowCount; i++) {
            fullBoard.add("|" + row + "|" + "\n");
            board += fullBoard.get(i);
        }
        return board;
    }

    @Override
    public String toString() {
        return buildBoard(1);
    }
}

