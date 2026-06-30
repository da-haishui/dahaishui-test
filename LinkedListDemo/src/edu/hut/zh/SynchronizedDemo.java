package edu.hut.zh;

public class SynchronizedDemo {
    public static void main(String[] args) throws InterruptedException {
        Counter count = new Counter();
        Counter count1 = new Counter();
//          单线程调用add10000次
//        for (int i = 0; i < 10000; i++) {
//            count1.add();
//            count.add();
//        }

        Thread th1 = new Thread(
                () -> {
                    for (int i = 0; i < 10000; i++) {
                        count.add();
                    }
                }
        );
        Thread th2 = new Thread(
                () -> {
                    for (int i = 0; i < 10000; i++) {
                        count.add();
                    }
                }
        );
        th1.start();
        th2.start();
        th1.join();
        th2.join();
        System.out.println(count.count);
//        System.out.println(count1.count);
    }
}

class Counter {
    int count = 0;

    //解决方法 加synchronized
    public void add() {
        count++;  // 这行代码其实分三步：读 → 加1 → 写
    }
}
