package Minesweeper.ui;

import javax.swing.*;
import java.awt.*;
import Minesweeper.logic.GameManager;
import Minesweeper.model.Difficulty;
import Minesweeper.model.Cell;
import Minesweeper.model.GameStatus;
import Minesweeper.logic.GameTimer;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame{
    //Components
    private JLabel titleLabel;
    private JLabel mineLabel;
    private JLabel timeLabel;
    private JButton newGameButton;
    private JPanel boardPanel;
    private CellButton[][] buttons;
    private GameManager gameManager;
    private JComboBox<Difficulty> difficultyBox;
    private GameTimer gameTimer;
    private javax.swing.Timer displayTimer;
    private boolean resultShown = false;
    private ImageIcon mineIcon;
    private ImageIcon flagIcon;

    //Constructor
    public MainFrame(){
        setTitle("Minesweeper");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        gameManager = new GameManager();
        gameManager.startNewGame(Difficulty.EASY);

        gameTimer = new GameTimer();

        mineIcon = new ImageIcon("Minesweeper/image/mine.png");
        flagIcon = new ImageIcon("Minesweeper/image/flag.png");

        resizeIcons(35, 35);

        displayTimer = new javax.swing.Timer(1000, e ->{
            timeLabel.setText("Time: " + gameTimer.getFormattedTime());
        });

        initializeComponents();

        setVisible(true);
    }

    //Initialize GUI components
    private void initializeComponents(){
        //Main container
        setLayout(new BorderLayout());

        //Top panel
        JPanel topPanel= new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );
        topPanel.setBackground(new Color(192, 192, 192));

        //Title
        titleLabel = new JLabel("MINESWEEPER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //Information panel
        JPanel infoPanel = new JPanel();

        mineLabel = new JLabel("Mines: 10");
        timeLabel = new JLabel("Time: 00:00");
        newGameButton = new JButton("New Game");
        difficultyBox = new JComboBox<>(Difficulty.values());

        newGameButton.addActionListener(e -> resetGame());

        mineLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        infoPanel.add(mineLabel);
        infoPanel.add(newGameButton);
        infoPanel.add(timeLabel);
        infoPanel.add(difficultyBox);

        topPanel.add(titleLabel, BorderLayout.NORTH);

        //Game board
        boardPanel = new JPanel();
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(boardPanel, BorderLayout.CENTER);

        buildBoard();

        // buttons = new CellButton[9][9];

        boardPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        topPanel.add(infoPanel, BorderLayout.SOUTH);

        //Add top panel to window
        add(topPanel, BorderLayout.NORTH);

    }

    private void updateBoard(){
        mineLabel.setText("Mine: " + gameManager.getRemainingMines());

        int rows = gameManager.getBoard().getRows();
        int columns = gameManager.getBoard().getColumns();

        for(int row=0; row<rows; row++){
            for(int column=0; column<columns; column++){
                Cell cell = gameManager.getBoard().getCell(row, column);
                CellButton button = buttons[row][column];

                if (gameManager.getStatus() == GameStatus.LOST && cell.isMine()) {

                    button.setText("");
                    button.setIcon(mineIcon);
                    button.setFont(new Font("Arial", Font.BOLD, 26));
                    button.setForeground(Color.BLACK);
                    button.setBackground(Color.RED);
                    button.setEnabled(true);

                    button.setBorder(
                        BorderFactory.createBevelBorder(
                            javax.swing.border.BevelBorder.LOWERED
                        )
                    );

                }
                
                else if(cell.isRevealed()){
                    button.setEnabled(false);

                    button.setBackground(new Color(220, 220, 220));

                    button.setBorder(
                        BorderFactory.createBevelBorder(
                            javax.swing.border.BevelBorder.LOWERED
                        )
                    );

                    if(cell.isMine()){
                        button.setText("");
                        button.setIcon(mineIcon);
                        button.setBackground(Color.RED);
                    }
                    else if(cell.getNeighborMines() > 0){

                        int number = cell.getNeighborMines();

                        button.setText(String.valueOf(number));

                        button.setForeground(getNumberColor(number));
                        button.setEnabled(true);
                        button.setFocusable(false);
                    }
                    else{
                        button.setText("");
                    }
                }
                else if(cell.isFlagged()){
                    button.setText("");
                    button.setIcon(flagIcon);
                    button.setEnabled(true);
                }
                else{
                    button.setText("");
                    button.setIcon(null);
                    button.setForeground(Color.BLACK);
                    button.setEnabled(true);
                }
            }
        }

        showGameResult();

    }

    //Reset method
    private void resetGame(){
        gameTimer.reset();
        displayTimer.stop();

        resultShown = false;

        Difficulty selectDifficulty = (Difficulty) difficultyBox.getSelectedItem();

        gameManager.startNewGame(selectDifficulty);

        buildBoard();

        mineLabel.setText("Mine: " + gameManager.getRemainingMines());

        timeLabel.setText("Time: 00:00");

        revalidate();
        repaint();
    }

    private void buildBoard(){
        int rows = gameManager.getBoard().getRows();
        int columns = gameManager.getBoard().getColumns();

        boardPanel.removeAll();

        boardPanel.setLayout(new GridLayout(rows, columns, 2, 2));

        buttons = new CellButton[rows][columns];

        for(int row = 0; row<rows; row++){
            for(int column = 0; column<columns; column++){
                int buttonRow = row;
                int buttonColumn = column;

                CellButton button = new CellButton(row, column);

                // Left-click: reveal
                button.addActionListener(e -> {
                    if(gameManager.getStatus() == GameStatus.READY){
                        gameTimer.start();
                        displayTimer.start();
                    }

                    gameManager.handleReveal(buttonRow, buttonColumn);

                    updateBoard();

                    if(gameManager.getStatus() == GameStatus.WON || gameManager.getStatus() == GameStatus.LOST){
                        gameTimer.stop();
                        displayTimer.stop();
                    }
                });

                // Right-click: flag
                button.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {

                        if (e.getButton() == MouseEvent.BUTTON3) {
                            gameManager.handleFlag(buttonRow, buttonColumn);
                            updateBoard();
                        }
                    }
                });

                buttons[row][column] = button;
                boardPanel.add(button);
            }
        }
        boardPanel.revalidate();
        boardPanel.repaint();

    }

    private void showGameResult(){
        if(resultShown){
            return;
        }

        GameStatus status = gameManager.getStatus();

        if(status!=GameStatus.WON && status!=GameStatus.LOST){
            return;
        }

        resultShown = true;

        gameTimer.stop();
        displayTimer.stop();

        String message;

        if(status==GameStatus.WON){
            message = "Congratulation! You cleared the minefield!";
        }
        else{
            message = "Game Over! Better luck next time!";
        }

        String detial = message + "\nDifficulty: " + gameManager.getDifficulty() + "\nTime: " + gameTimer.getFormattedTime();

        Object[] option = {"Play Again", "Close"};

        int choice = JOptionPane.showOptionDialog(
            this, 
            detial, 
            status==GameStatus.WON ? "YOU WIN!" : "GAME OVER!", 
            JOptionPane.DEFAULT_OPTION, 
            status==GameStatus.WON ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE, 
            null, 
            option, 
            option[0]
        );

        if(choice==0){
            resetGame();
        }

    }

    private void resizeIcons(int width, int height) {
        Image mineImage = mineIcon.getImage().getScaledInstance(
            width, height, Image.SCALE_SMOOTH
        );

        Image flagImage = flagIcon.getImage().getScaledInstance(
            width, height, Image.SCALE_SMOOTH
        );

        mineIcon = new ImageIcon(mineImage);
        flagIcon = new ImageIcon(flagImage);
    }

    private Color getNumberColor(int number) {

        switch (number) {
            case 1:
                return Color.BLUE;

            case 2:
                return new Color(0, 128, 0);

            case 3:
                return Color.RED;

            case 4:
                return new Color(0, 0, 128);

            case 5:
                return new Color(128, 0, 0);

            case 6:
                return Color.CYAN;

            case 7:
                return Color.BLACK;

            case 8:
                return Color.GRAY;

            default:
                return Color.BLACK;
        }
    }

}
