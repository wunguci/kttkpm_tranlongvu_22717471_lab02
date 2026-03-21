package iuh.fit.tax_calculation_system.decorator;

public class VATDecorator extends TaxDecorator{
    public VATDecorator(TaxComponent component) {
        super(component);
    }

    @Override
    public double applyTax(double price) {
        double result = super.applyTax(price);
        System.out.println("Decorator VAT 10%");
        return result * 1.1;
    }
}
