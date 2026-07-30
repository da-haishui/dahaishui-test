package edu.hut.zh.Example;

public class InterruptFlag {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            // 检查中断标志

            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("线程运行中...");
                System.out.println(Thread.currentThread().getName() + " is interrupted :" + Thread.currentThread().isInterrupted());
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    // 异常抛出时，中断标志被清除
                    System.out.println("中断标志被清除: " + Thread.currentThread().isInterrupted());
                    // 重新设置中断标志
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("检测到中断，线程退出");
        });

        t.start();
        Thread.sleep(2000);

        // 设置中断标志为 true
        t.interrupt();
        System.out.println("中断标志已设置");

        t.join();
    }
}