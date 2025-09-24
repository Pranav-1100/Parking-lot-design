package Payment;

public class PaymentFactory {

    public PaymentMethod createPaymentMethod(String type) {
        switch (type.toLowerCase()) {
            case "cash":
                return new CashPayment();
            case "card":
                return new CardPayment();
            default:
                throw new IllegalArgumentException("Unsupported payment method: " + type);
        }
    }
}