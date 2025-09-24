package Ticket;

import java.time.LocalDateTime;
import java.util.UUID;

public class PaymentReceipt {
    private String receiptId;
    private double amountPaid;
    private String paymentMethod;
    private Ticket ticket;
    private LocalDateTime paymentTime;

    public PaymentReceipt(double amountPaid, String paymentMethod, Ticket ticket) {
        this.receiptId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.amountPaid = amountPaid;
        this.paymentMethod = paymentMethod;
        this.ticket = ticket;
        this.paymentTime = LocalDateTime.now();
    }

    public String getReceiptId() { return receiptId; }
    public double getAmountPaid() { return amountPaid; }
    public String getPaymentMethod() { return paymentMethod; }
    public Ticket getTicket() { return ticket; }
    public LocalDateTime getPaymentTime() { return paymentTime; }
}