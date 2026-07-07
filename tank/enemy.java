package com.tank;

public class enemy extends  tank implements  Runnable{
    tank t1 = null;
    public enemy(int x, int y) {
        super(x, y);
        super.setType(1);
    }
    @Override
    public void run() {
        while(true){
            switch (getDirect()){
                case 0:
                    for (int i = 0; i <(int)(Math.random()*10)+10; i++) {
                        if(getY()+50<600&&check()) {
                            moves();
                        }
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    break;
                case 1:
                    for (int i = 0; i <(int)(Math.random()*10)+10 ; i++) {
                        if(getX()+50<600&&check()) {
                            moved();
                        }
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    break;
                case 2:
                    for (int i = 0; i <(int)(Math.random()*10)+10; i++) {
                        if(getY()>0&&check()) {
                            movew();
                        }
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    };
                    break;
                case 3:
                    for (int i = 0; i <(int)(Math.random()*10)+10; i++) {
                        if(getX()>0&&check()) {
                            movea();
                        }
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    break;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            setDirect((int)(Math.random()*4));
            shoot();
            if(live==false){
                break;
            }
        }
    }
}
