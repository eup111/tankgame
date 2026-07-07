package com.tank;

public class shot implements  Runnable{
    int x;
    int y;
    int direct =0;
    int speed = 10;
    boolean live = true;
    int label;
    @Override
    public void run() {
        while(true){
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            switch(direct){
                case 0:
                    y=y+speed;
                    break;
                case 1:
                    x = x+speed;
                    break;
                case 2:
                    y = y-speed;
                    break;
                case 3:
                    x = x-speed;
                    break;
            }
            if(x<=0||x>=600||y<=0||y>=600&&live){
                live = false;
                break;
            }
            //System.out.println(x+" "+y);
        }

    }

    public shot(int x,int y,int direct){
        this.x = x;
        this.y = y;
        this.direct = direct;
    }
}
