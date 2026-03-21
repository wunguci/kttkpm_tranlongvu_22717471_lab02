package iuh.fit.payment_factorymethod.payment;

public class VNPayProcessor implements PaymentProcessor {
    @Override
    public String process(double amount) {
        return "VNPay: Processed " + amount + " VND via QR Code";
    }

    @Override
    public String getType() {
        return "VNPAY";
    }
}
