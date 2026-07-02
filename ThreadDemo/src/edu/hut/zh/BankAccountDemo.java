package edu.hut.zh;

public class BankAccountDemo {

    public static void main(String[] args) {
        System.out.println("=== 场景1：超额取款问题 ===");
        BankAccount account1 = new BankAccount("张三", 1000);

        Thread th1 = new Thread(() ->
        {
            account1.withdrawUnsafe(1000);
        }, "取款机A"
        );
        Thread th2 = new Thread(() ->
        {
            account1.withdrawUnsafe(1000);
        }, "取款机B"
        );
        th1.start();
        th2.start();
        try {
            th1.join();
            th2.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        account1.getBalance();


        // 场景2：存款覆盖问题
        System.out.println("=== 场景2：存款丢失问题 ===");
        BankAccount account2 = new BankAccount("李四", 1000);
        Thread th3 = new Thread(() -> {
            account2.depositUnsafe(1000);
        }, "存款机A");
        Thread th4 = new Thread(() -> {
            account2.depositUnsafe(1000);
        }, "存款机B");
        th3.start();
        th4.start();
        try {
            th3.join();
            th4.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        account2.getBalance();


    }

    static class BankAccount {
        private int balance;
        private String accountName;

        public BankAccount() {
        }

        public BankAccount(String accountName, int balance) {
            this.balance = balance;
            this.accountName = accountName;
        }

        public void withdrawUnsafe(int amount) {
            if (amount <= balance) {
                System.out.println(Thread.currentThread().getName() + "准备取款" + amount + "元");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                this.balance -= amount;
                System.out.println("取款成功:" + amount + "元," + "剩余:" + this.balance + "元");
            } else {
                System.out.println("取款失败,余额不足");
            }

        }

        public void depositUnsafe(int amount) {
            int temp = balance;
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.balance = temp + amount;
//            balance += amount;
            System.out.println(Thread.currentThread().getName() + "存款:" + amount + "元,当前余额为:" + this.balance + "元");
        }

        public void getBalance() {
            System.out.println("当前余额为:" + this.balance + "元");
        }

    }

}
