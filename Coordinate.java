package battleship;

public class Coordinate {
    public final int row;
    public final int col;

    public Coordinate(String coordinate) {
        this.row = coordinate.charAt(0) - 'A';
        this.col = Integer.parseInt(coordinate.substring(1)) - 1;
    }

    @Override
    public String toString() {
        return (char) (row + 'A') + String.valueOf(col + 1);
    }
}
