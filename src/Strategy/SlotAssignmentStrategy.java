package Strategy;

import ParkingLot.ParkingLot;
import Vehicle.Vehicle;
import Gate.EntryGate;
import Slot.ParkingSlot;

public interface SlotAssignmentStrategy {
    ParkingSlot assignSlot(ParkingLot parkingLot, Vehicle vehicle, EntryGate gate);
}