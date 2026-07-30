package edu.hut.zh.Pay;

public class CashPayment extends Payment {
    public CashPayment() {
    }

    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay(double amount) {
        if (amount > super.getAmount()) {
            System.out.println("支付失败,余额不足");
        } else {
            super.setAmount(super.getAmount() - amount);
            System.out.println("使用现金支付:" + amount + "元" + ",当前余额为" + super.getAmount());
        }
    }
}
