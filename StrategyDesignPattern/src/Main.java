import StrategyDesignPattern.MakePayment;
import StrategyDesignPattern.strategies.BharatPe;
import StrategyDesignPattern.strategies.GooglePay;
import StrategyDesignPattern.strategies.PhonePe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Select any payment method");
        System.out.println("1.GooglePay");
        System.out.println("2.PhonePe");
        System.out.println("3.BharatPe");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n==1){
            MakePayment m1 = new MakePayment(new GooglePay());
            m1.makePayment(100);
        }
        else if(n==2){
            MakePayment m1 = new MakePayment(new PhonePe());
            m1.makePayment(100);
        }
        else{
            MakePayment m1 = new MakePayment(new BharatPe());
            m1.makePayment(100);
        }
    }
}