package piece;

import main.GamePanel;

public class bishop extends Piece{
    public bishop(int col, int row, int color) {
        super(col, row, color);
        if(color == GamePanel.WHITE){
            image=getImage("/piece/w-bishop");
        }
        else {
            image = getImage("/piece/b-bishop");
        }
    }
}
