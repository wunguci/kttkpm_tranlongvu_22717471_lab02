package iuh.fit.payment_factorymethod.payment;

public class MomoProsessor implements PaymentProcessor {
    @Override
    public String process(double amount) {
        return "MoMo: Processed " + amount + " VND via wallet";
    }

    @Override
    public String getType() {
        return "MOMO";
    }
}
