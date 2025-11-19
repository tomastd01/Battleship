package battleship;

public class Validator {

    // Checks is the input coordinate is in the range A1 to J10;
    public boolean isValidCoordinate(String coord) {
        return coord.matches("[A-J](10|[1-9])");
    }

    // Checks if input location is valid (only horizontal or vertical)
    public boolean isValidLocation(Coordinate bow, Coordinate stern) {
        return (bow.col == stern.col) ^ (bow.row == stern.row);
    }

    // Checks if the length formed by the coordinates is equal to the specific ship length
    public boolean isValidLength(Coordinate bow, Coordinate stern, Ship ship) {
        int delta = (isHorizontal(bow, stern))
                ? Math.abs(stern.col - bow.col)
                : Math.abs(stern.row - bow.row);

        return delta + 1 == ship.length;
    }

    private boolean isHorizontal(Coordinate bow, Coordinate stern) {
        return (bow.row == stern.row);
    }

    private boolean isVertical(Coordinate bow, Coordinate stern) {
        return (bow.col == stern.col);
    }

    // Checks if position of the ship is available on the board (no ship should be placed in or next to the coordinates passed)
    public boolean isValidPosition(Coordinate bow, Coordinate stern, Board board) {
        return board.areCellsEmpty(bow, stern);
    }

}
