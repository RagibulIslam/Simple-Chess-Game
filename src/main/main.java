package main;

import javax.swing.*;

public class main  {
    public static void main(String[] args){
        JFrame window = new JFrame("Simple Chess");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        //ADD GamePanel TO THE WINDOW
        GamePanel gp =new GamePanel();
        window.add(gp);
        window.pack();

        window.setVisible(true);

        gp.launchGame();


    }
}
