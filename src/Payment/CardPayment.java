package Payment;

public class CardPayment implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        return true;
    }
}