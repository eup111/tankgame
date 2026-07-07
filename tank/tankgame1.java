package com.tank;
import javax.swing.*;

public class tankgame1 extends JFrame {
    mypanel mp = null;
    public tankgame1(){
        mp = new mypanel();
        Thread th = new Thread(mp);
        th.start();
        this.add(mp);
        this.setSize(700,650);
        this.addKeyListener(mp);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new tankgame1();
    }
}
