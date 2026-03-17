package iuh.fit.tax_calculation_system.state;

public class ProductContext {
    private ProductState state;

    public void setState(ProductState state) {
        this.state = state;
    }

    public double apply(double price) {
        return state.applyStateTax(price);
    }
}
