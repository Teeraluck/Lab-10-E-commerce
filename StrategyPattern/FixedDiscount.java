package StrategyPattern;
import DataModels.*;

public class FixedDiscount implements DiscountStrategy {
    private final double fixedDiscount;

    public FixedDiscount(double fixedDiscount){
        this.fixedDiscount = fixedDiscount;
    }

    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice() + fixedDiscount*0.10;
    }
    
}
