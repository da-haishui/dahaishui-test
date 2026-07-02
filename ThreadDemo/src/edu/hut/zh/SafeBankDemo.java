package edu.hut.zh;

public class SafeBankDemo {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("张三", 1000);
        Thread[] threads = new Thread[10];

        for (int i = 0; i < 4; i++) {
            threads[i] = new Thread(() -> {
                account.withdrawsafe(200);

            }, "取款人" + i);


        }
        for (int i = 4; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                account.depositsafe(200);
            }, "存款人" + i);
        }
        for (int i = 0; i < threads.length; i++) {
            threads[i].start();
        }
        try {
            for (int i = 0; i < threads.length; i++) {
                threads[i].join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        account.getBalance();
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

        public synchronized void withdrawsafe(int amount) {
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

        public void depositsafe(int amount) {
            System.out.println("准备存款");
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            synchronized (this) {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                int temp = balance;
                this.balance = temp + amount;
            }
//            balance += amount;
            System.out.println(Thread.currentThread().getName() + "存款:" + amount + "元,当前余额为:" + this.balance + "元");
        }

        public void getBalance() {
            System.out.println("当前余额为:" + this.balance + "元");
        }

    }


}
