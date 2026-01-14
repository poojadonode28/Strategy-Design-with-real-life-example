package StrategyDesignPattern.strategies;

import StrategyDesignPattern.PaymentStrategy;

public class GooglePay implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("GooglePay payment of Rs."+ amount+ " is successful");
    }
}
