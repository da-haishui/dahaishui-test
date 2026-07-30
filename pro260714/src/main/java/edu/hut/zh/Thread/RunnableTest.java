package edu.hut.zh.Thread;

public class RunnableTest implements Runnable {
    public static void main(String[] args) throws InterruptedException {
        RunnableTest rt1 = new RunnableTest();
        Thread t1 = new Thread(rt1, "线程A");
        RunnableTest rt2 = new RunnableTest();
        Thread t2 = new Thread(rt2, "线程B");
        System.out.println(t1.getState());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(t1.getState());
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "打印输出" + i + "  优先级" + Thread.currentThread().getPriority());
        }
    }
}
