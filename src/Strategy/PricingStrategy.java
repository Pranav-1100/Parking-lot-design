package Strategy;

import Ticket.Ticket;

public interface PricingStrategy {
    double calculateFee(Ticket ticket);
}