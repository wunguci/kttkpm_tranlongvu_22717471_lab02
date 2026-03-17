package iuh.fit.tax_calculation_system.decorator;

public class BasePrice implements TaxComponent{
    @Override
    public double applyTax(double price) {
        return price;
    }
}
