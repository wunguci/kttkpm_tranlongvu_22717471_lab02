package iuh.fit.tax_calculation_system.state;

public class NormalProductState implements ProductState{
    @Override
    public double applyStateTax(double price) {
        System.out.println("Sản phẩm thường");
        return price;
    }
}
