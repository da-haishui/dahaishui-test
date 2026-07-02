package edu.hut.zh;

public class KitchenDemo {
    public static void main(String[] args) {
        System.out.println("=== 单线程模式（一个厨师干活）===");
        long start1 = System.currentTimeMillis();

        // 单线程：一个厨师串行做菜

        Thread chef1 = new Thread(
                () -> {
                    new CookingTask("煮饭", 3).execute();
                    new CookingTask("炒菜", 2).execute();
                    new CookingTask("炒饭", 4).execute();
                }, "厨师"

        );
        chef1.start();
        try {
            chef1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long end1 = System.currentTimeMillis();
        System.out.println("花费" + (end1 - start1) + "时间");

//        多线程
        long start2 = System.currentTimeMillis();
        Thread chef2 = new Thread(
                () -> {
                    new CookingTask("西红柿", 3).execute();
                }, "厨师1"
        );
        Thread chef3 = new Thread(
                () -> {
                    new CookingTask("鸡蛋", 4).execute();
                }, "厨师2"
        );
        Thread chef4 = new Thread(
                () -> {
                    new CookingTask("鸭蛋", 2).execute();
                }, "厨师3"
        );
        chef2.start();
        chef3.start();
        chef4.start();
        try {
            chef2.join();
            chef3.join();
            chef4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long end2 = System.currentTimeMillis();
        System.out.println("花费" + (end2 - start2) + "ms时间");


    }

    static class CookingTask {
        private String taskname;
        private int duration;

        public CookingTask(String taskname, int duration) {
            this.taskname = taskname;
            this.duration = duration;
        }

        public void execute() {
            try {
                System.out.println(Thread.currentThread().getName() + "开始执行" + taskname);
                Thread.sleep(duration * 1000);
                System.out.println(Thread.currentThread().getName() + "完成" + taskname);

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
