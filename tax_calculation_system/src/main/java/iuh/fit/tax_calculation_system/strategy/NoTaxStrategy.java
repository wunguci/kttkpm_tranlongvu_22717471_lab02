package iuh.fit.tax_calculation_system.strategy;

public class NoTaxStrategy implements TaxStrategy{
    @Override
    public double calculate(double price) {
        System.out.println("Không áp thuế");
        return price;
    }
}
