package Minesweeper.ui;

import javax.swing.*;
import java.awt.*;
import Minesweeper.logic.GameManager;
import Minesweeper.model.Difficulty;
import Minesweeper.model.Cell;
import Minesweeper.model.GameStatus;

public class MainFrame extends JFrame{
    // Components
    private JLabel titleLabel;
    private JLabel mineLabel;
    private JLabel timerLabel;
    private JButton newGameButton;
    private JPanel boardPanel;
    private CellButton[][] buttons;
    private GameManager gameManager;

    // Constructor
    public MainFrame() {
        setTitle("Minesweeper");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        gameManager = new GameManager();
        gameManager.startNewGame(Difficulty.EASY);

        initializeComponents();

        setVisible(true);
    }

    // Initialize GUI components
    private void initializeComponents() {

        // Main container
        setLayout(new BorderLayout());

        // Top panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Title
        titleLabel = new JLabel("MINESWEEPER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Information panel
        JPanel infoPanel = new JPanel();

        mineLabel = new JLabel("Mines: 10");
        timerLabel = new JLabel("Time: 00:00");
        newGameButton = new JButton("New Game");

        mineLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));

        infoPanel.add(mineLabel);
        infoPanel.add(newGameButton);
        infoPanel.add(timerLabel);

        topPanel.add(titleLabel, BorderLayout.NORTH);

        // Game board
        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(9, 9, 2, 2));

        buttons = new CellButton[9][9];

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {

                CellButton button = new CellButton(row, column);

                // Store the current position
                int buttonRow = row;
                int buttonColumn = column;

                button.addActionListener(e -> {
                    gameManager.handleReveal(buttonRow, buttonColumn);
                    updateBoard();
                });

                buttons[row][column] = button;
                boardPanel.add(button);
            }
        }

        boardPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        add(boardPanel, BorderLayout.CENTER);

        topPanel.add(infoPanel, BorderLayout.SOUTH);

        // Add top panel to window
        add(topPanel, BorderLayout.NORTH);
    }

    private void updateBoard() {

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {

                Cell cell = gameManager.getBoard().getCell(row, column);
                CellButton button = buttons[row][column];

                if (cell.isRevealed()) {

                    button.setEnabled(false);

                    if (cell.isMine()) {
                        button.setText("*");
                        button.setBackground(Color.RED);
                    } 
                    else if (cell.getNeighborMines() > 0) {
                        button.setText(
                            String.valueOf(cell.getNeighborMines())
                        );
                    } 
                    else {
                        button.setText("");
                    }

                } else if (cell.isFlagged()) {
                    button.setText("F");
                } else {
                    button.setText("");
                }
            }
        }

        if (gameManager.getStatus() == GameStatus.LOST) {
            JOptionPane.showMessageDialog(
                this,
                "Game Over! You hit a mine."
            );
        }

        if (gameManager.getStatus() == GameStatus.WON) {
            JOptionPane.showMessageDialog(
                this,
                "Congratulations! You Win!"
            );
        }
    }
}
