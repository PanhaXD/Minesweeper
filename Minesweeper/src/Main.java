package Minesweeper.src;

import Minesweeper.src.model.Cell;

public class Main {
    public static void main(String[] args) {
        Cell cell = new Cell();

        System.out.println("Mine: " + cell.isMine());
        System.out.println("Revealed: " + cell.isRevealed());
        System.out.println("Flagged: " + cell.isFlagged());

        //Place a flag
        cell.toggleFlag();
        System.out.println("After flag: " + cell.isFlagged());

        //Remove flag
        cell.toggleFlag();
        System.out.println("After remove flag: " + cell.isFlagged());

        //Reveal cell
        cell.reveal();
        System.out.println("After reveal: " + cell.isRevealed());
    }
    
}
