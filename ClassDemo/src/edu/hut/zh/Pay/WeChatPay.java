package edu.hut.zh.Pay;

public class WeChatPay extends Payment implements Refundable {
    public WeChatPay() {
    }

    public WeChatPay(double amount) {
        super(amount);
    }

    @Override
    public void pay(double amount) {
        if (amount > super.getAmount()) {
            System.out.println("支付失败,余额不足");
        } else {
            super.setAmount(super.getAmount() - amount);
            System.out.println("使用微信支付:" + amount + "元" + ",当前余额为" + super.getAmount());
        }
    }

    @Override
    public void refund(double amount) {
        super.setAmount(super.getAmount() + amount);
        System.out.println("收到退款" + amount + "元,当前余额为" + super.getAmount());
    }


}
