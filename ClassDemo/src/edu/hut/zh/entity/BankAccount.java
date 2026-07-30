package edu.hut.zh.entity;

public class BankAccount {
    private double balance;
    private String username;
    private String password;

    public BankAccount() {
    }

    public BankAccount(double balance, String username, String password) {
        this.balance = balance;
        this.username = username;
        this.password = password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void withdraw(double amount) {
        if (balance < amount) {
            System.out.println("余额不足");
        } else {
            balance -= amount;
            System.out.println("成功取出:" + amount + "元,剩余余额为:" + balance);
        }
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("存款成功,当前余额为:" + balance);
    }
}
