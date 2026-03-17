package iuh.fit.tax_calculation_system.strategy;

public class VATStrategy implements TaxStrategy{
    @Override
    public double calculate(double price) {
        System.out.println("VAT 10%");
        return price * 1.1;
    }
}
