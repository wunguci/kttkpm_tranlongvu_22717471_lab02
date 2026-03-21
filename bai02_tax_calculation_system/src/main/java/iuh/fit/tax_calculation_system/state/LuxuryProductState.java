package iuh.fit.tax_calculation_system.state;

public class LuxuryProductState implements ProductState{
    @Override
    public double applyStateTax(double price) {
        System.out.println("Sản phẩm xa xỉ (thuế 10%)");
        return price * 1.1;
    }
}
