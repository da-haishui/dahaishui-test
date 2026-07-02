package edu.hut.zh;

import java.util.LinkedList;
import java.util.Queue;

public class RestaurantDemo {
    public static void main(String[] args) {
        OrderSystem orderSystem = new OrderSystem();
        Thread chef1 = new Thread(() -> {
            try {
                while (true) {
                    orderSystem.cookOrder();
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("厨师张三下班了");
            }
        }, "张三");
        Thread chef2 = new Thread(() -> {
            try {
                while (true) {
                    orderSystem.cookOrder();
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("厨师李四下班了");
            }
        }, "李四");

        Thread customer1 = new Thread(() -> {
            String[] dishes = {"宫保鸡丁", "鱼香肉丝", "麻婆豆腐"};
            try {
                for (String dish : dishes) {
                    orderSystem.placeOrder(dish);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "顾客A");

        Thread customer2 = new Thread(() -> {
            String[] dishes = {"番茄炒蛋", "青椒肉丝", "糖醋里脊"};
            try {
                for (String dish : dishes) {
                    orderSystem.placeOrder(dish);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "顾客B");

        chef1.start();
        chef2.start();
        customer1.start();
        customer2.start();
        try {
            Thread.sleep(15000);
            chef1.interrupt();
            chef2.interrupt();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("关门");
    }


    static class Order {
        private int orderId;
        private String dishName;

        public Order(int orderId, String dishName) {
            this.orderId = orderId;
            this.dishName = dishName;
        }

        @Override
        public String toString() {
            return "Order{" +
                    "订单" + orderId +
                    ":" + dishName + "}";
        }
    }

    static class OrderSystem {
        Queue<Order> orders = new LinkedList<Order>();
        private int capacity = 5;
        private int orderCount = 0;

        public synchronized void placeOrder(String dishName) throws InterruptedException {
            while (orders.size() >= capacity) {
                System.out.println("订单已满");
                wait();
            }
            Order order = new Order(orderCount++, dishName);
            orders.offer(order);
            System.out.println(Thread.currentThread().getName() + "下单了" + order);
            notifyAll();
        }

        public synchronized Order cookOrder() throws InterruptedException {
            while (orders.size() == 0) {
                System.out.println("等待订单中...");
                wait();
            }

            Order order = orders.poll();
            System.out.println(Thread.currentThread().getName() + "正在烹饪" + order);
            Thread.sleep(1000);
            System.out.println(Thread.currentThread().getName() + "烹饪完成" + order);
            notifyAll();
            return order;
        }
    }
}
