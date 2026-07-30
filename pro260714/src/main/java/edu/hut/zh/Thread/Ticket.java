package edu.hut.zh.Thread;

public class Ticket implements Runnable {
    private int ticket = 1000;

    @Override
    public void run() {

        while (true) {
            synchronized (this) {
                if (ticket > 0) {

                    System.out.println(Thread.currentThread().getName() + "售出第" + ticket + "张票");
                    ticket--;

                } else {
                    break;
                }
            }


        }


    }
}
