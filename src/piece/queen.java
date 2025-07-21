package piece;

import main.GamePanel;

public class queen extends Piece{
    public queen(int col, int row, int color) {
        super(col, row, color);
        if(color == GamePanel.WHITE){
            image=getImage("/piece/w-queen");
        }
        else {
            image = getImage("/piece/b-queen");
        }
    }
}
