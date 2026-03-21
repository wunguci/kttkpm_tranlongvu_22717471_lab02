package iuh.fit.tax_calculation_system.state;

public class EssentialProductState implements ProductState{
    @Override
    public double applyStateTax(double price) {
        System.out.println("Sản phẩm thiết yếu (miễn thuế)");
        return price * 0.95;
    }
}
