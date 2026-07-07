package com.tank;

import java.util.Vector;

public class tank {
    private int x;
    private int y;
    private int direct=2;
    private int speed = 2;
    private int type = 0;
    boolean live = true;
    shot s = null;
    Vector<shot> shots = new Vector<>();
    Vector<enemy> enemies = new Vector<>();


    public tank(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public void shoot(){
        if(live) {
            int x1 = 0;
            int y1 = 0;
            switch (direct) {
                case 0:
                    x1 = x + 15;
                    y1 = y + 50;
                    break;
                case 1:
                    x1 = x + 50;
                    y1 = y + 15;
                    break;
                case 2:
                    x1 = x + 15;
                    y1 = y;
                    break;
                case 3:
                    x1 = x;
                    y1 = y + 15;
                    break;
            }
            s = new shot(x1, y1, direct);
            if(type==0){
                s.label=0;
            }
            if(type==1){
                s.label=1;
            }
            if (s.live) {
                shots.add(s);
            }
            Thread th = new Thread(s);
            th.start();
        }
    }

    public boolean check(){
        switch(direct){
            case 2:
                for (int i = 0; i <enemies.size() ; i++) {
                    tank t = enemies.get(i);
                    int tx = t.getX();
                    int ty = t.getY();
                    if(t!=this){
                        if(t.getDirect()==0||t.getDirect()==2){
                            if(x>tx&&x<tx+30&&y>ty&&y<ty+50||x+30>tx&&x+30<tx+30&&y>ty&&y<ty+50){
                                return false;
                            }
                        } else if (t.getDirect()==1||t.getDirect()==3) {
                            if(x>tx&&x<tx+50&&y>ty&&y<ty+30||x+30>tx&&x+30<tx+50&&y>ty&&y<ty+30){
                                return false;
                            }
                        }
                    }
                }
                break;
            case 0:
                for (int i = 0; i <enemies.size() ; i++) {
                    tank t = enemies.get(i);
                    int tx = t.getX();
                    int ty = t.getY();
                    if(t!=this){
                        if(t.getDirect()==0||t.getDirect()==2){
                            if(x>tx&&x<tx+30&&y+50>ty&&y+50<ty+50||x+30>tx&&x+30<tx+30&&y+50>ty&&y+50<ty+50){
                                return false;
                            }
                        } else if (t.getDirect()==1||t.getDirect()==3) {
                            if(x>tx&&x<tx+50&&y+50>ty&&y+50<ty+30||x+30>tx&&x+30<tx+50&&y+50>ty&&y+50<ty+30){
                                return false;
                            }
                        }
                    }
                }
                break;
            case 3:
                for (int i = 0; i <enemies.size() ; i++) {
                    tank t = enemies.get(i);
                    int tx = t.getX();
                    int ty = t.getY();
                    if(t!=this){
                        if(t.getDirect()==0||t.getDirect()==2){
                            if(x>tx&&x<tx+30&&y+30>ty&&y+30<ty+50||x>tx&&x<tx+30&&y+30>ty&&y+30<ty+50){
                                return false;
                            }
                        } else if (t.getDirect()==1||t.getDirect()==3) {
                            if(x>tx&&x<tx+50&&y+30>ty&&y+30<ty+30||x>tx&&x<tx+50&&y+30>ty&&y+30<ty+30){
                                return false;
                            }
                        }
                    }
                }
                break;
            case 1:
                for (int i = 0; i <enemies.size() ; i++) {
                    tank t = enemies.get(i);
                    int tx = t.getX();
                    int ty = t.getY();
                    if(t!=this){
                        if(t.getDirect()==0||t.getDirect()==2){
                            if(x+50>tx&&x+50<tx+30&&y+30>ty&&y+30<ty+50||x+50>tx&&x+50<tx+30&&y+30>ty&&y+30<ty+50){
                                return false;
                            }
                        } else if (t.getDirect()==1||t.getDirect()==3) {
                            if(x+50>tx&&x+50<tx+50&&y+30>ty&&y+30<ty+30||x+50>tx&&x+50<tx+50&&y+30>ty&&y+30<ty+30){
                                return false;
                            }
                        }
                    }
                }
                break;
        }
        return true;
    }

    public void movew(){
        setDirect(2);
        y = y-speed;
    }
    public void movea(){
        setDirect(3);
        x = x-speed;
    }
    public void moves(){
        setDirect(0);
        y = y+speed;
    }
    public void moved(){
        setDirect(1);
        x = x+speed;
    }

    public void setEnemies(Vector<enemy> enemies) {
        this.enemies = enemies;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getDirect() {
        return direct;
    }

    public void setDirect(int direct) {
        this.direct = direct;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
