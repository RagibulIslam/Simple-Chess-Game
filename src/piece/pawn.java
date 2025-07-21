package piece;

import main.GamePanel;

import java.awt.*;

public class pawn extends Piece{

    public pawn(int col, int row, int color) {
        super(col, row, color);
        if(color == GamePanel.WHITE){
            image=getImage("/piece/w-pawn");
        }
        else {
            image = getImage("/piece/b-pawn");
        }


    }
}
