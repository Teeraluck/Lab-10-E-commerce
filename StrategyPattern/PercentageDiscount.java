package StrategyPattern;
import DataModels.Order;

public class PercentageDiscount implements DiscountStrategy {
    private final double percentageDiscount;

    public PercentageDiscount(double percentageDiscount){
        this.percentageDiscount = percentageDiscount;
    }
    
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice() * (1-percentageDiscount / 100.0);
    }
    
}
