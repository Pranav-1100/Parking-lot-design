package Gate;

import Common.Position;
import Ticket.PaymentReceipt;
import Ticket.Ticket;

public class ExitGate extends Gate {

    public ExitGate(String id, Position position) {
        super(id, "EXIT", position);
    }

    public PaymentReceipt processExit(Ticket ticket, double amount, String paymentMethod) {
        return new PaymentReceipt(amount, paymentMethod, ticket);
    }
}