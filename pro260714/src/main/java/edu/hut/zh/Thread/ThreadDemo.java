package edu.hut.zh.Thread;

public class ThreadDemo implements Runnable {
    public static void main(String[] args) {
        Thread thread = new Thread(new ThreadDemo());
        thread.start();
        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + "打印输出:" + i);
        }

    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + "打印输出:" + i);
            if (i % 5 == 0) {
//                Thread.yield();

            }
        }
    }
}
