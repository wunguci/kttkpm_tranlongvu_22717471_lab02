package iuh.fit.tax_calculation_system.decorator;

public class LuxuryTaxDecorator extends TaxDecorator{
    public LuxuryTaxDecorator(TaxComponent component) {
        super(component);
    }

    @Override
    public double applyTax(double price) {
        double result = super.applyTax(price);
        System.out.println("Decorator thuế xa xỉ 20%");
        return result * 1.2;
    }
}
