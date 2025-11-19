package battleship;


public class BattleshipController {
    private final Board board;

    public BattleshipController(){
        board = new Board();
    }

    public void place(Coordinate bow, Coordinate stern) {
        int startRow = Math.min(bow.row, stern.row);
        int endRow   = Math.max(bow.row, stern.row);
        int startCol = Math.min(bow.col, stern.col);
        int endCol   = Math.max(bow.col, stern.col);

        if (startRow == endRow) {
            for (int col = startCol; col <= endCol; col++) {
                board.placeShipCell(startRow, col);
            }
        } else {
            for (int row = startRow; row <= endRow; row++) {
                board.placeShipCell(row, startCol);
            }
        }
    }

    public boolean shot(Coordinate coord) {
        if(board.isCellEmpty(coord.row,  coord.col)) {
            board.setCell(coord.row, coord.col, 'M');
            return false;
        } else {
            if (board.getCell(coord.row, coord.col) == 'O') {
                board.decrementShipCellsLeft();
                board.setCell(coord.row, coord.col, 'X');
            }
            return true;
        }
    }

    public boolean hasShips() {
        return board.getShipCellsLeft() > 0;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isShipSunk(Coordinate coord) {
        return !board.isShipCellAround(coord.row, coord.col);
    }
}
