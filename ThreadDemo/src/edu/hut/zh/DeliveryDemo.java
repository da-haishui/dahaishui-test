package edu.hut.zh;


import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class DeliveryDemo {
    public static void main(String[] args) {
        System.out.println("快递开始配送");

        try {
            DeliveryByBike deliveryByBike = new DeliveryByBike(new Package("phone", 1));
            deliveryByBike.start();
            deliveryByBike.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        try {
            Thread deliveryByCar = new Thread(new DeliveryByCar(new Package("food", 2)));
            deliveryByCar.start();
            deliveryByCar.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> future = executor.submit(
                new DeliveryByDrone(new Package("computer", 3))
        );
        try {
            String result = future.get();
            System.out.println("配送结果:" + result);
        } catch (Exception e) {
            System.out.println("配送失败");
        } finally {
            executor.shutdown();
        }

    }

    //创建一个包裹类
    static class Package {
        private int id;
        private String content;

        public Package(String content, int id) {
            this.content = content;
            this.id = id;
        }
    }

    //创建一个配送类,,继承Thread
    static class DeliveryByBike extends Thread {
        private Package pkg;

        public DeliveryByBike(Package pkg) {
            super("骑手-" + pkg.id);
            this.pkg = pkg;
        }

        @Override
        public void run() {
            System.out.println(getName() + "正在骑电动车配送" + pkg.content + "(编号:" + pkg.id + ")");
            try {
                sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(getName() + "骑车配送完成");
        }
    }

    static class DeliveryByCar implements Runnable {
        private Package pkg;

        DeliveryByCar(Package pkg) {
            this.pkg = pkg;
        }


        @Override
        public void run() {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + "正在开车配送" + pkg.content + "(编号:" + pkg.id + ")");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(threadName + "开车配送完成");

        }


    }

    static class DeliveryByDrone implements Callable<String> {
        Package pkg;

        public DeliveryByDrone(Package pkg) {
            this.pkg = pkg;
        }

        @Override
        public String call() throws Exception {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + "正在用无人机配送" + pkg.content + "(编号:" + pkg.id + ")");
            Thread.sleep(500);
            return "包裹" + pkg.id + "配送成功";
        }
    }

}
