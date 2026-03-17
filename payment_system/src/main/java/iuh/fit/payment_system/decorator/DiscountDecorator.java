package iuh.fit.payment_system.decorator;

public class DiscountDecorator extends PaymentDecorator{

    public DiscountDecorator(PaymentComponent component) {
        super(component);
    }

    @Override
    public double process(double amount) {
        double result = super.process(amount);
        System.out.println("Giảm giá -10%");
        return result * 0.9;
    }
}
