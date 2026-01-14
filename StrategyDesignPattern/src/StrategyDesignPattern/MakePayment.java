package StrategyDesignPattern;

public class MakePayment {
    PaymentStrategy paymentStrategy;
    public MakePayment(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }

    public void makePayment(int amount){
        paymentStrategy.pay(amount);
    }
}
