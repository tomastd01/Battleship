package battleship;

import java.util.Scanner;

public class BattleshipUI {
    Validator validator = new Validator();
    Scanner input = new Scanner(System.in);

    BattleshipController player1 = new BattleshipController();
    BattleshipController player2 = new BattleshipController();

    public void start() {
        char[][] fieldP1 = player1.getBoard().getField();
        char[][] fieldP2 = player2.getBoard().getField();

        System.out.println("Player 1, place your ships on the game field\n");
        print(fieldP1);
        System.out.println();
        placeShips(player1);
        pass();
        System.out.println("Player 2, place your ships to the game field\n");
        print(fieldP2);
        System.out.println();
        placeShips(player2);
        pass();

        while(true) {
            printBoards(player1.getBoard(),  player2.getBoard());
            System.out.println("Player 1, it's your turn:\n");
            shotShip(player2);

            if (!player2.hasShips()) {
                break;
            }
            pass();

            printBoards(player2.getBoard(), player1.getBoard());
            System.out.println("Player 2, it's your turn:\n");
            shotShip(player1);

            if (!player1.hasShips()) {
                break;
            }
            pass();
        }

        System.out.println("You sank the last ship. You won. Congratulations!");
    }

    private void placeShips(BattleshipController player) {
        for (Ship ship : Ship.values()) {
            System.out.printf("Enter the coordinates of the %s (%d cells): \n", ship.label, ship.length);

            while (true) {
                String coordinatesLine = input.nextLine();
                String[] coordinates = coordinatesLine.split(" ");

                if (!validator.isValidCoordinate(coordinates[0])
                        || !validator.isValidCoordinate(coordinates[1])) {
                    System.out.println("Error! Invalid coordinates! Try again:");
                    continue;
                }

                Coordinate bow = new Coordinate(coordinates[0]);
                Coordinate stern = new Coordinate(coordinates[1]);

                if (!validator.isValidLocation(bow, stern)) {
                    System.out.println("Error! Wrong ship location! Try again:");
                    continue;
                }

                if (!validator.isValidLength(bow, stern, ship)) {
                    System.out.println("Error! Wrong ship length! Try again:");
                    continue;
                }

                if (!validator.isValidPosition(bow, stern, player.getBoard())) {
                    System.out.println("Error! You placed it too close to another one. Try again:");
                    continue;
                }

                player.place(bow, stern);
                print(player.getBoard().getField());
                break;
            }
        }
    }

    private void shotShip(BattleshipController player) {
        String inputCoord = input.nextLine().trim();

        while (!validator.isValidCoordinate(inputCoord)) {
            System.out.println("Error! You entered the wrong coordinates! Try again:");
            inputCoord = input.next().trim();
        }

        Coordinate coord = new Coordinate(inputCoord);
        boolean res = player.shot(coord);

        if (res && player.hasShips()) {
            if (player.isShipSunk(coord)) {
                System.out.println("You sank a ship!\n");
            } else System.out.println("You hit a ship!\n");
        } else {
            System.out.println("You missed!\n");
        }
    }

    public void print(char[][] board) {
        System.out.println("  1 2 3 4 5 6 7 8 9 10");
        char letterIndex = 'A';
        for (char[] chars : board) {
            System.out.print(letterIndex++ + " ");
            for (char aChar : chars) {
                System.out.print(" " + aChar);
            }
            System.out.println();
        }
    }

    public void printBoards(Board shootingPlayer, Board defendingPlayer) {
        print(defendingPlayer.getFoggedField());
        System.out.println("---------------------");
        print(shootingPlayer.getField());
        System.out.println();
    }

    public void pass() {
        System.out.println("Press Enter and pass the move to another player\n");
        input.nextLine();
    }

}
