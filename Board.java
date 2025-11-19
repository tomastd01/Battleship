package battleship;

import java.util.Arrays;

public class Board {
    private final char[][] field;
    private final char[][] foggedField;
    private int shipCellsLeft;

    public Board() {
        field = new char[10][10];
        foggedField = new char[10][10];
        initField(field);
        initField(foggedField);
        shipCellsLeft = 0;
    }

    private void initField(char[][] field) {
        for (char[] chars : field) {
            Arrays.fill(chars, '~');
        }
    }

    public void setCell(int x, int y, char c) {
        field[x][y] = c;
        foggedField[x][y] = c;
    }

    public void placeShipCell(int x, int y) {
        field[x][y] = 'O';
        shipCellsLeft++;
    }

    public char getCell(int x, int y) {
        return field[x][y];
    }

    public boolean isCellEmpty(int x, int y) {
        return field[x][y] == '~' || field[x][y] == 'M';
    }

    public char[][] getField() {
        return field;
    }

    public char[][] getFoggedField() {
        return foggedField;
    }

    public void decrementShipCellsLeft() {
        shipCellsLeft--;
    }

    public int getShipCellsLeft() {
        return shipCellsLeft;
    }

    public boolean isShipCellAround(int x, int y) {
        return field[Math.max(x - 1, 0)][y] == 'O'
                || field[Math.min(x + 1, 9)][y] == 'O'
                || field[x][Math.max(y - 1, 0)] == 'O'
                || field[x][Math.min(y + 1, 9)] == 'O';
    }

    /*  Run and checks the surrounding cells of the coordinates.
            For the input (C6, F6) will check that cells marked by X are empty
        *     1 2 3 4 5 6 7 8 9 10
            A ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
            B ~ ~ ~ ~ X X X ~ ~ ~
            C ~ ~ ~ ~ X S X ~ ~ ~
            D ~ ~ ~ ~ X S X ~ ~ ~
            E ~ ~ ~ ~ X S X ~ ~ ~
            F ~ ~ ~ ~ X S X ~ ~ ~
            G ~ ~ ~ ~ X X X ~ ~ ~
            H ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
            I ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
            J ~ ~ ~ ~ ~ ~ ~ ~ ~ ~
        * */
    public boolean areCellsEmpty(Coordinate bow, Coordinate stern) {
        if (bow.row == stern.row) { // horizontal
            int row = bow.row;
            int startCol = Math.min(bow.col, stern.col);
            int endCol = Math.max(bow.col, stern.col);

            for (int i = Math.max(row - 1, 0); i <= Math.min(row + 1, 9); i++) {
                for (int j = Math.max(startCol - 1, 0); j <= Math.min(endCol + 1, 9); j++) {
                    if (field[i][j] == 'O') return false;
                }
            }
        } else { // vertical
            int col = bow.col;
            int startRow = Math.min(bow.row, stern.row);
            int endRow = Math.max(bow.row, stern.row);

            for (int i = Math.max(startRow - 1, 0); i <= Math.min(endRow + 1, 9); i++) {
                for (int j = Math.max(col - 1, 0); j <= Math.min(col + 1, 9); j++) {
                    if (field[i][j] == 'O') return false;
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return Arrays.deepToString(field);
    }
}
