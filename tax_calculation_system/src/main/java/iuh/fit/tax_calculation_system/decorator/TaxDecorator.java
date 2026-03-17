package iuh.fit.tax_calculation_system.decorator;

public abstract class TaxDecorator implements TaxComponent {
    protected TaxComponent component;

    public TaxDecorator(TaxComponent component) {
        this.component = component;
    }

    @Override
    public double applyTax(double price) {
        return component.applyTax(price);
    }
}
