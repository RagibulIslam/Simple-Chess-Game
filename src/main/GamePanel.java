package main;

import piece.*;

import javax.swing.*;
import java.awt.*;
import java.security.PublicKey;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {
    public static final int WIDTH = 1100;
    public static final int HEIGHT = 800;
    final int FPS = 60;
    Thread gameThread;
    Board board=new Board();
    Mouse mouse= new Mouse();

    public static ArrayList<Piece>pieces =new ArrayList<>();
    public static ArrayList<Piece>simPieces=new ArrayList<>();
    Piece activeP;



    public static final int WHITE=0;
    public static final int BLACK= 1;
    int currentColor = WHITE;



    public GamePanel(){
        setPreferredSize(new Dimension(WIDTH,HEIGHT));
        setBackground(Color.GRAY);
        addMouseMotionListener(mouse);
        addMouseListener(mouse);
        setPieces();
        copyPrices(pieces, simPieces);

    }
    public void launchGame(){
        gameThread= new Thread(this);
        gameThread.start();
    }

    public static void setPieces() {
        pieces.add(new pawn(6,1,WHITE));
        pieces.add(new pawn(7,1,WHITE));
        pieces.add(new pawn(5,1,WHITE));
        pieces.add(new pawn(4,1,WHITE));
        pieces.add(new pawn(3,1,WHITE));
        pieces.add(new pawn(2,1,WHITE));
        pieces.add(new pawn(1,1,WHITE));
        pieces.add(new pawn(0,1,WHITE));
        pieces.add(new rook(7,0,WHITE));
        pieces.add(new rook(0,0,WHITE));
        pieces.add(new kinght(1,0,WHITE));
        pieces.add(new kinght(6,0,WHITE));
        pieces.add(new bishop(2,0,WHITE));
        pieces.add(new bishop(5,0,WHITE));
        pieces.add(new queen(4,0,WHITE));
        pieces.add(new king(3,0,WHITE));


        pieces.add(new pawn(6,6,BLACK));
        pieces.add(new pawn(7,6,BLACK));
        pieces.add(new pawn(5,6,BLACK));
        pieces.add(new pawn(4,6,BLACK));
        pieces.add(new pawn(3,6,BLACK));
        pieces.add(new pawn(2,6,BLACK));
        pieces.add(new pawn(1,6,BLACK));
        pieces.add(new pawn(0,6,BLACK));
        pieces.add(new rook(7,7,BLACK));
        pieces.add(new rook(0,7,BLACK));
        pieces.add(new kinght(1,7,BLACK));
        pieces.add(new kinght(6,7,BLACK));
        pieces.add(new bishop(2,7,BLACK));
        pieces.add(new bishop(5,7,BLACK));
        pieces.add(new queen(4,7,BLACK));
        pieces.add(new king(3,7,BLACK));


        //pieces.add(new pawn(BLACK,0,1));
        //pieces.add(new pawn(BLACK,1,1));
        //pieces.add(new pawn(BLACK,2,1));
        //pieces.add(new pawn(BLACK,3,1));
        //pieces.add(new pawn(BLACK,4,1));
        //pieces.add(new pawn(BLACK,5,1));
        //pieces.add(new pawn(BLACK,6,1));
        //pieces.add(new pawn(BLACK,7,1));
        //pieces.add(new rook(BLACK,0,0));
        //pieces.add(new rook(BLACK,7,0));
        //pieces.add(new kinght(BLACK,1,0));
        //pieces.add(new kinght(BLACK,6,0));
        //pieces.add(new bishop(BLACK,2,0));
        //pieces.add(new bishop(BLACK,5,0));
        //pieces.add(new queen(BLACK,3,0));
        //pieces.add(new king(BLACK,4,0));

    }

    private void copyPrices(ArrayList<Piece> source, ArrayList<Piece> target){
        target.clear();
        for(int i=0; i< source.size(); i++){
            target.add(source.get(i));

        }
    }

    @Override
    public void run() {
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;


        while(gameThread!= null){
            currentTime= System.nanoTime();
            delta+=(currentTime- lastTime)/drawInterval;
            lastTime=currentTime;

            if (delta >= 1){
                update();
                repaint();
                delta--;
            }
        }

    }


    private void update(){
        if (mouse.pressed){
            //mouse button pressed
            if (activeP==null){
                // if the activeP is null, check if you can pick a piece
                for (Piece piece:simPieces){
                    //if the mouse is on abn allay piece, pick it up as the activeP
                    if (piece.color== currentColor &&
                            piece.col== mouse.x/Board.SQUARE_SIZE &&
                            piece.row== mouse.y/Board.SQUARE_SIZE){
                        activeP=piece;
                    }
                }
            }
            else {
                simulate();

            }
        }
        if (mouse.pressed== false){
            if (activeP!=null){
                activeP.updatePosition();
                activeP= null;


            }
        }

    }
    private void simulate(){
        activeP.x= mouse.x - Board.HALF_SQUARE_SIZE;
        activeP.y= mouse.y - Board.HALF_SQUARE_SIZE;
        activeP.col= activeP.getCol(activeP.x);
        activeP.row=activeP.getRow(activeP.y);

    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D) g;
        //board
        board.draw(g2);

        for (Piece p: simPieces){
            p.draw(g2);
        }

        if (activeP!=null){
            g2.setColor(Color.white);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
            g2.fillRect(activeP.col*Board.SQUARE_SIZE, activeP.row*Board.SQUARE_SIZE,Board.SQUARE_SIZE,Board.SQUARE_SIZE);
            g2.fillRect(activeP.col*Board.SQUARE_SIZE,activeP.row*Board.SQUARE_SIZE, Board.SQUARE_SIZE, Board.SQUARE_SIZE);

            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            activeP.draw(g2);


        }


    }


}
