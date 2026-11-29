package Minesweeper;

import Minesweeper.model.Cell;
import Minesweeper.model.GameBoard;
import Minesweeper.logic.MineGenerator;

public class Main {
    public static void main(String[] args) {
        GameBoard board = new GameBoard(9, 9, 10);

        MineGenerator generator = new MineGenerator();

        // Generate mines
        generator.generateMines(board);

        // Calculate neighboring numbers
        generator.calculateNumbers(board);

        // Display board for testing
        System.out.println("Minesweeper Board:");

        for (int i = 0; i < board.getRows(); i++) {

            for (int j = 0; j < board.getColumns(); j++) {

                Cell cell = board.getCell(i, j);

                if (cell.isMine()) {
                    System.out.print("[*] ");
                } else {
                    System.out.print("[" +
                        cell.getNeighborMines() + "] ");
                }
            }

            System.out.println();
        }
    }
    
}
