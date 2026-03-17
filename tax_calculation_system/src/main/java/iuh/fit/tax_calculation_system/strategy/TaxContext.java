package iuh.fit.tax_calculation_system.strategy;

public class TaxContext {
    private TaxStrategy strategy;

    public void setStrategy(TaxStrategy strategy) {
        this.strategy = strategy;
    }

    public double execute(double price) {
        return strategy.calculate(price);
    }
}
