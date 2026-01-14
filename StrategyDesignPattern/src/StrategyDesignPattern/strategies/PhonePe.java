package StrategyDesignPattern.strategies;

import StrategyDesignPattern.PaymentStrategy;

public class PhonePe implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("PhonePay payment of Rs."+amount+ " is successful");
    }
}
