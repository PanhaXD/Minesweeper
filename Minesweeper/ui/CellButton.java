package Minesweeper.ui;

import javax.swing.*;
import java.awt.*;

public class CellButton extends JButton{
    private int row;
    private int column;

    public CellButton(int row, int column) {
        this.row = row;
        this.column = column;

        setPreferredSize(new Dimension(35, 35));
        setFont(new Font("Arial", Font.BOLD, 16));
        setFocusPainted(false);
        setMargin(new Insets(0, 0, 0, 0));
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}
