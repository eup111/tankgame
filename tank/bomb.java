package com.tank;

public class bomb {
    int x;
    int y;
    int life = 5;
    boolean  live = true;

    public bomb(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public void lifedown(){
        if(life>0){
            life --;
        }
        else{
            live = false;
        }
    }
}
