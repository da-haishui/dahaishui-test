package edu.hut.zh.Thread;

public class ThreadTest extends Thread {
    public static void main(String[] args) throws Exception {

        ThreadTest threadTest = new ThreadTest();
        threadTest.start();
        ThreadTest tt2 = new ThreadTest();
        tt2.start();
        System.out.println(tt2.getThreadGroup());


    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("线程" + Thread.currentThread().getName() + "打印输出" + i);
        }
    }
}
