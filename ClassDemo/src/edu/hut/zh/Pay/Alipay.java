package edu.hut.zh.Pay;

public class Alipay extends Payment implements Refundable {

    public Alipay() {
    }

    public Alipay(double amount) {
        super(amount);
    }

    @Override
    public void pay(double amount) {
        if (amount > super.getAmount()) {
            System.out.println("支付失败,余额不足");
        } else {
            super.setAmount(super.getAmount() - amount);
            System.out.println("使用支付宝支付:" + amount + "元" + ",当前余额为" + super.getAmount());
        }

    }

    @Override
    public void refund(double amount) {
        super.setAmount(super.getAmount() + amount);
        System.out.println("收到退款" + amount + "元,当前余额为" + super.getAmount());

    }
}

