package Minesweeper.src.model;

public class Cell {
    //Attributes
    private boolean isMine;
    private boolean isRevealed;
    private boolean isFlagged;
    private int neighborMines;

    //Constructure
    public Cell(){
        isMine = false;
        isRevealed = false;
        isFlagged = false;
        neighborMines = 0;
    }

    //Getters
    public boolean isMine(){
        return isMine;
    }

    public boolean isRevealed(){
        return isRevealed;
    }

    public boolean isFlagged(){
        return isFlagged;
    }
    public int neighborMines(){
        return neighborMines;
    }

    //Setters
    public void setMine(boolean mine){
        isMine = mine;
    }

    public void setNeighborMines(int cout){
        neighborMines = cout;
    }

    //Revel cell
    public void reveal(){
        if(!isFlagged){
            isRevealed = true;
        }
    }

    //Toggle flag
    public void toggleFlag(){
        if(!isRevealed){
            isFlagged = !isFlagged;
        }
    }

    
}
