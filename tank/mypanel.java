package com.tank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Vector;

public class mypanel extends JPanel implements KeyListener,Runnable {
    tank1 t1 = null;
    Vector<enemy> enemies = new Vector<>();
    Vector<bomb> bombs = new Vector<>();
    int enemysize = 3;
    int count = 0;

    Image im1 = null;
    public mypanel() {
        t1 = new tank1(100, 100);
        for (int i = 0; i < enemysize; i++) {
            enemy enemyy = new enemy(200, 100 * (i + 1));
            Thread thread = new Thread(enemyy);
            thread.start();
            enemies.add(enemyy);
        }
        for (int i = 0; i < enemies.size(); i++) {
            enemies.get(i).enemies = enemies;
        }

        im1 = Toolkit.getDefaultToolkit().getImage(mypanel.class.getResource("/im1.png"));

    }

    public void paint(Graphics g) {
        super.paint(g);
        g.fillRect(0, 0, 600, 600);//默认black
       // g.setFont(new Font("隶书",Font.BOLD,10));
        g.drawString(String.format("count:%d", count), 610, 10);

        if(t1.live) {
            drawtank(t1.getX(), t1.getY(), g, t1.getDirect(), 0);
        }



        for (int i = 0; i < enemies.size(); i++) {
            enemy enemy = enemies.get(i);
            //enemy shot
            for (int j = 0; j <enemy.shots.size() ; j++) {
                if (enemy != null && enemy.shots.get(j).live) {
                    g.setColor(Color.red);
                    g.fillOval(enemy.shots.get(j).x, enemy.shots.get(j).y, 2, 2);
                }
                else if(!enemy.shots.get(j).live){
                    enemy.shots.remove(enemy.shots.get(j));
                }
            }

            //enemy
            if(enemy.live) {
                drawtank(enemy.getX(), enemy.getY(), g, enemy.getDirect(), 1);
            }
            else{
                enemies.remove(enemy);
                count++;
            }
        }

        for (int i = 0; i < t1.shots.size(); i++) {
            if (t1.shots.get(i) != null && t1.shots.get(i).live) {
                g.setColor(Color.cyan);
                g.fillOval(t1.shots.get(i).x, t1.shots.get(i).y, 2, 2);
            }
            if(!t1.shots.get(i).live){
                t1.shots.remove(t1.shots.get(i));
            }
        }
        for (int i = 0; i <bombs.size() ; i++) {
            if(bombs.get(i).life>0){
                g.drawImage(im1,bombs.get(i).x, bombs.get(i).y, 22,22,this);
            }
            bombs.get(i).lifedown();
            if(bombs.get(i).life==0){
                bombs.remove(bombs.get(i));
            }
        }

    }

    public void drawtank(int x, int y, Graphics g, int direct, int type) {
        switch (type) {
            case 0:
                g.setColor(Color.cyan);
                break;
            case 1:
                g.setColor(Color.red);
                break;
        }
        switch (direct) {
            case 0:
                g.fill3DRect(x, y, 10, 50, false);
                g.fill3DRect(x + 20, y, 10, 50, false);
                g.fill3DRect(x + 10, y + 5, 10, 30, false);
                g.fillOval(x + 10, y + 10, 10, 10);
                g.drawLine(x + 15, y + 20, x + 15, y + 50);
                break;
            case 1:
                g.fill3DRect(x, y, 50, 10, false);
                g.fill3DRect(x, y + 20, 50, 10, false);
                g.fill3DRect(x + 5, y + 10, 30, 10, false);
                g.fillOval(x + 10, y + 10, 10, 10);
                g.drawLine(x + 20, y + 15, x + 50, y + 15);
                break;
            case 2:
                g.fill3DRect(x, y, 10, 50, false);
                g.fill3DRect(x + 20, y, 10, 50, false);
                g.fill3DRect(x + 10, y + 15, 10, 30, false);
                g.fillOval(x + 10, y + 30, 10, 10);
                g.drawLine(x + 15, y + 30, x + 15, y);
                break;
            case 3:
                g.fill3DRect(x, y, 50, 10, false);
                g.fill3DRect(x, y + 20, 50, 10, false);
                g.fill3DRect(x + 15, y + 10, 30, 10, false);
                g.fillOval(x + 30, y + 10, 10, 10);
                g.drawLine(x + 30, y + 15, x, y + 15);
                break;
        }

    }

    public void hit(shot s,tank t){
        switch(t.getDirect()){
            case 0:
            case 2:
                if(s.x>t.getX()&&s.x<t.getX()+30&&s.y>t.getY()&&s.y<t.getY()+50&&s.label!=t.getType()){
                    s.live =false;
                    t.live = false;
                    bombs.add(new bomb(t.getX(), t.getY()));
                }
                break;
            case 1:
            case 3:
                if(s.x>t.getX()&&s.x<t.getX()+50&&s.y>t.getY()&&s.y<t.getY()+30&&s.label!=t.getType()){
                    s.live =false;
                    t.live = false;
                    bombs.add(new bomb(t.getX(), t.getY()));

                }
                break;

        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        char r2 = e.getKeyChar();
        switch (r2) {
            case 'w':
                if(t1.getY()>0) {
                    t1.movew();
                }
                break;
            case 'a':
                if(t1.getX()>0) {
                    t1.movea();
                }
                break;
            case 's':
                if(t1.getY()+50<600) {
                    t1.moves();
                }
                break;
            case 'd':
                if(t1.getX()+50<600) {
                    t1.moved();
                }
                break;
            case 'j':
                t1.shoot();
        }
        this.repaint();

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void run() {
        while(true){
            if(!t1.live){
                System.out.println("die");
                break;
            }
            for (shot shot : t1.shots) {
                if(shot.live){
                    for (enemy enemy : enemies) {
                        hit(shot,enemy);
                    }
                }
            }

            for (enemy enemy : enemies) {
                for (shot shot : enemy.shots) {
                   // hit(shot,t1);
                }
            }
            this.repaint();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
