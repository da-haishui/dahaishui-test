package edu.hut.zh.Pay;

public class PaymentProcessor {
    public static void main(String[] args) {
        Payment[] payments = new Payment[]{
                new Alipay(1000),
                new WeChatPay(2000),
                new CashPayment(200)

        };
//        使用支付宝支付
        payments[0].pay(1100);
        payments[0].pay(200);
        Alipay alipay = (Alipay) payments[0];
//        支付宝收到退款100,需要转子类调用特有方法
        alipay.refund(100);
        System.out.println("当前支付宝余额为:" + payments[0].getAmount());

//        使用微信支付
        payments[1].pay(200);
        WeChatPay wechatpay = (WeChatPay) payments[1];
//        微信收到退款100,需要转子类调用特有方法
        wechatpay.refund(100);
        System.out.println("当前微信余额为:" + payments[0].getAmount());
//        使用现金支付
        payments[2].pay(200);
        System.out.println("当前现金余额为:" + payments[0].getAmount());


    }
}
