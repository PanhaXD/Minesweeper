package Minesweeper;

import Minesweeper.model.Cell;
import Minesweeper.model.GameBoard;

public class Main {
    public static void main(String[] args) {
        GameBoard board = new GameBoard(9, 9, 10);

        System.out.println("Rows: " + board.getRows());
        System.out.println("Columns: " + board.getColumns());
        System.out.println("Mines: " + board.getMineCount());

        System.out.println("\nGame Board:");

        board.displayBoard();

        System.out.println("\nChecking cell:");

        if (board.getCell(0, 0) != null) {
            System.out.println("Cell exists!");
        }
    }
    
}
