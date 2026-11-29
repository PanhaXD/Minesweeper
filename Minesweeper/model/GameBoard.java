package Minesweeper.model;

public class GameBoard {
    //Attribute
    private int rows;
    private int columns;
    private int mineCount;
    private Cell[][] grid;

    //Constructor
    public GameBoard(int rows, int columns, int mineCount){
        this.rows = rows;
        this.columns = columns;
        this.mineCount = mineCount;

        initializedBoard();
    }

    //Initialized board
    public void initializedBoard(){
        grid = new Cell[rows][columns];

        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                grid[i][j] = new Cell();
            }
        }

    }

    //Getters
    public int getRows(){
        return rows;
    }

    public int getColumns(){
        return columns;
    }

    public int getMineCount(){
        return mineCount;
    }

    public Cell getCell(int row, int column){
        if(row >= 0 && row < rows && column >= 0 && column < columns){
            return grid[row][column];
        }

        return null;
    }

    //Count neighboring mines
    public int countNeighborMine(int row, int column){
        int count = 0;

        for(int i = -1; i <= 1; i++){
            for(int j = -1; j <= 1; j++){
                if(i==0 && j==0){
                    continue;
                }

                int newRow = row + i;
                int newColumn = column + j;

                if(newRow >= 0 && newRow < rows && newColumn >= 0 && newColumn < columns){
                    if(grid[newRow][newColumn].isMine()){
                        count++;
                    }
                }
            }
        }

        return count;
    }

    //Display board(FOR TESTING)
    public void displayBoard(){
        for(int i=0; i < rows; i++){
            for(int j=0; j < columns; j++){
                System.out.print("[] ");
            }
            System.out.println();
        }
    }

}
