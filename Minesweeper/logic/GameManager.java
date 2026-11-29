package Minesweeper.logic;

import Minesweeper.model.Cell;
import Minesweeper.model.Difficulty;
import Minesweeper.model.GameBoard;
import Minesweeper.model.GameStatus;

public class GameManager {
    //Attributes
    private GameBoard board;
    private Difficulty difficulty;
    private GameStatus status;

    private int flagsUsed;
    private boolean minesGenerated;

    private MineGenerator generator;

    //Constructor
    public GameManager(){
        generator = new MineGenerator();

        status = GameStatus.READY;
    }

    //Start a new game
    public void startNewGame(Difficulty difficulty){
        this.difficulty = difficulty;

        board = new GameBoard(difficulty.getRows(), difficulty.getColumns(), difficulty.getMineCount());

        flagsUsed = 0;
        minesGenerated = false;
        status = GameStatus.READY;
    }

    //Handle left-click
    public void handleReveal(int row, int column){
        if(status == GameStatus.WON || status == GameStatus.LOST){
            return;
        };

        Cell cell = board.getCell(row, column);

        if(cell == null || cell.isRevealed()){
            cell.isFlagged();
            return;
        }

        //Generator mines after first click
        if(!minesGenerated){
            generator.generateMines(board, row, column);
            generator.calculateNumbers(board);

            minesGenerated = true;
        }

        status = GameStatus.PLAYING;

        //Check if player clicked a mine
        if(cell.isMine()){
            cell.reveal();

            status = GameStatus.LOST;

            return;
        }

        revealEmptyCells(row, column);

        //Check winning condition
        if(checkWin()){
            status = GameStatus.WON;
        }
    }

    //Automatically reveal empty neighboring cell
    private void revealEmptyCells(int row, int column){
        Cell cell = board.getCell(row, column);

        if(cell == null || cell.isRevealed() || cell.isFlagged() || cell.isMine()){
            return;
        }

        cell.reveal();

        //Stop if the cell has neighboring mines
        if(cell.getNeighborMines() != 0){
            return;
        }

        //Check all eight neighboring cells
        for(int i = -1; i<=1; i++){
            for(int j = -1; j<=1; j++){
                if(i == 0 && j == 0){
                    continue;
                }

                revealEmptyCells(row + i, column + j);
            }
        }
    }

    //Handle right-click
    public void handleFlag(int row, int column){
        if(status == GameStatus.WON || status == GameStatus.LOST){
            return;
        }

        Cell cell = board.getCell(row, column);

        if(cell == null || cell.isRevealed()){
            return;
        }

        //Toggle flag
        cell.toggleFlag();

        if(cell.isFlagged()){
            flagsUsed++;
        }
        else{
            flagsUsed--;
        }
    }

    //Check winning condition
    public boolean checkWin(){
        for(int i = 0; i < board.getRows(); i++){
            for(int j = 0; j < board.getColumns(); j++){
                Cell cell = board.getCell(i, j);

                if(!cell.isMine() && !cell.isRevealed()){
                    return false;
                }
            }
        }
        return true;
    }

    // Getters
    public GameBoard getBoard() {
        return board;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public GameStatus getStatus() {
        return status;
    }

    public int getFlagsUsed() {
        return flagsUsed;
    }

    public int getRemainingMines() {
        return board.getMineCount() - flagsUsed;
    }

    
    
}
