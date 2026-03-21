package iuh.fit.payment_factorymethod.payment;

public class BankTransferProcessor implements PaymentProcessor {
    @Override
    public String process(double amount) {
        return "Bank Transfer: Processed " + amount + " VND";
    }

    @Override
    public String getType() {
        return "BANK";
    }
}
