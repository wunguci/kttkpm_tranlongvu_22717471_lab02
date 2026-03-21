package iuh.fit.tax_calculation_system.strategy;

public class ConsumptionTaxStrategy implements TaxStrategy {
    @Override
    public double calculate(double price) {
        System.out.println("Thuế tiêu thụ 5%");
        return price * 1.05;
    }
}
