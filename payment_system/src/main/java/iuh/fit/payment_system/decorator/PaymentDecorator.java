package iuh.fit.payment_system.decorator;

public abstract class PaymentDecorator implements PaymentComponent{
    protected PaymentComponent component;

    public PaymentDecorator(PaymentComponent component) {
        this.component = component;
    }

    @Override
    public double process(double amount) {
        return component.process(amount);
    }
}
