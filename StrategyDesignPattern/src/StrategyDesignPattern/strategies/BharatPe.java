package StrategyDesignPattern.strategies;

import StrategyDesignPattern.PaymentStrategy;

public class BharatPe implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("BharatPe payment of Rs."+amount+" is successful");
    }
}
