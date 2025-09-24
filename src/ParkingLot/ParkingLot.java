package ParkingLot;

import java.util.*;
import Gate.EntryGate;
import Gate.ExitGate;
import Strategy.SlotAssignmentStrategy;
import Strategy.PricingStrategy;
import Payment.PaymentFactory;
import Payment.PaymentMethod;
import Ticket.Ticket;
import Ticket.PaymentReceipt;
import Vehicle.Vehicle;
import Slot.ParkingSlot;

public class ParkingLot {
    private List<Floor> floors;
    private SlotAssignmentStrategy slotStrategy;
    private PricingStrategy pricingStrategy;
    private PaymentFactory paymentFactory;

    public ParkingLot(List<Floor> floors, SlotAssignmentStrategy slotStrategy,
                     PricingStrategy pricingStrategy, PaymentFactory paymentFactory) {
        this.floors = floors;
        this.slotStrategy = slotStrategy;
        this.pricingStrategy = pricingStrategy;
        this.paymentFactory = paymentFactory;
    }

    public Ticket enter(Vehicle vehicle, EntryGate gate) {
        ParkingSlot assignedSlot = slotStrategy.assignSlot(this, vehicle, gate);

        if (assignedSlot != null && assignedSlot.assignVehicle(vehicle)) {
            return gate.generateTicket(vehicle, assignedSlot);
        }

        return null;
    }

    public PaymentReceipt exit(Ticket ticket, ExitGate gate, String paymentMethodType) {
        if (ticket == null || !ticket.isActive()) {
            return null;
        }

        double fee = pricingStrategy.calculateFee(ticket);
        PaymentMethod paymentMethod = paymentFactory.createPaymentMethod(paymentMethodType);

        if (paymentMethod.pay(fee)) {
            ticket.getAssignedSlot().freeSlot();
            ticket.markInactive();

            PaymentReceipt receipt = gate.processExit(ticket, fee, paymentMethodType);
            System.out.println("Paid ₹" + fee + " via " + paymentMethodType);
            return receipt;
        }

        return null;
    }

    public void setSlotStrategy(SlotAssignmentStrategy strategy) {
        this.slotStrategy = strategy;
    }

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public List<Floor> getFloors() { return floors; }
}