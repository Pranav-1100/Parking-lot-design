package Gate;

import Common.Position;
import Ticket.Ticket;
import Vehicle.Vehicle;
import Slot.ParkingSlot;

public class EntryGate extends Gate {

    public EntryGate(String id, Position position) {
        super(id, "ENTRY", position);
    }

    public Ticket generateTicket(Vehicle vehicle, ParkingSlot slot) {
        return new Ticket(vehicle, slot, this);
    }
}