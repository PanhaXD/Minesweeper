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
        setFont(new Font("Arial", Font.BOLD, 17));
        setBackground(new Color(192, 192, 192));
        setBorder(BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        setFocusPainted(false);
        setMargin(new Insets(0, 0, 0, 0));
        setIconTextGap(0);
        setOpaque(true);
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}
