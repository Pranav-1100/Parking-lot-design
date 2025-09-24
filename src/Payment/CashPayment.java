package Payment;

public class CashPayment implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        return true;
    }
}