package iuh.fit.payment_system.decorator;

public class FeeDecorator extends PaymentDecorator{

    public FeeDecorator(PaymentComponent component) {
        super(component);
    }

    @Override
    public double process(double amount) {
        double result = super.process(amount);
        System.out.println("Phí xử lý +5%");
        return result * 1.05;
    }
}
