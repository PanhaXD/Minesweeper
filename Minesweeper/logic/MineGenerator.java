package Minesweeper.logic;

import java.util.Random;

import Minesweeper.model.Cell;
import Minesweeper.model.GameBoard;

public class MineGenerator {
    //Generate random mines
    public void generateMines(GameBoard board, int safeRow, int safeColumn){
        Random random = new Random();

        int minePlaced = 0;

        while(minePlaced < board.getMineCount()){
            int row = random.nextInt(board.getRows());
            int column = random.nextInt(board.getColumns());

            //Skip the first clicked cell
            if(row == safeRow && column == safeColumn){
                continue;
            }

            Cell cell = board.getCell(row, column);

            //Check if this cell already contains a mine
            if(!cell.isMine()){
                cell.setMine(true);

                minePlaced++;
            }
        }
    }

    //Calculate neighboring mine numbers
    public void calculateNumbers(GameBoard board){
        for(int i=0; i < board.getRows(); i++){
            for(int j = 0; j < board.getColumns(); j++){
                Cell cell = board.getCell(i, j);

                if(!cell.isMine()){
                    int count = board.countNeighborMine(i, j);
                    
                    cell.setNeighborMines(count);
                }
            }
        }
    }


}
