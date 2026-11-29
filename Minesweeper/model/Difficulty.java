package Minesweeper.model;

public enum Difficulty {
    EASY(9,9,10),
    MEDIUM(16,16,40),
    HARD(16,30,99);

    private int rows;
    private int columns;
    private int mineCount;

    //Constructor
    Difficulty(int rows, int columns, int mineCount){
        this.rows = rows;
        this.columns = columns;
        this.mineCount = mineCount;
    }

    //Getter
    public int getRows(){
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getMineCount() {
        return mineCount;
    }
}
