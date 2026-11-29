package Minesweeper;

import Minesweeper.model.Cell;
import Minesweeper.model.Difficulty;
import Minesweeper.model.GameBoard;
import Minesweeper.model.GameStatus;
import Minesweeper.ui.MainFrame;

import javax.swing.SwingUtilities;

import Minesweeper.logic.GameManager;
import Minesweeper.logic.MineGenerator;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
    
}
