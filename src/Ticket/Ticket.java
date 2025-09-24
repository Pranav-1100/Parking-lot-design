package Ticket;

import Vehicle.Vehicle;
import Slot.ParkingSlot;
import Gate.EntryGate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSlot assignedSlot;
    private LocalDateTime entryTime;
    private EntryGate entryGate;
    private boolean active;

    public Ticket(Vehicle vehicle, ParkingSlot assignedSlot, EntryGate entryGate) {
        this.ticketId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.vehicle = vehicle;
        this.assignedSlot = assignedSlot;
        this.entryTime = LocalDateTime.now();
        this.entryGate = entryGate;
        this.active = true;
    }

    public long getDurationInMinutes() {
        return ChronoUnit.MINUTES.between(entryTime, LocalDateTime.now());
    }

    public void markInactive() {
        this.active = false;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSlot getAssignedSlot() { return assignedSlot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public EntryGate getEntryGate() { return entryGate; }
    public boolean isActive() { return active; }
}