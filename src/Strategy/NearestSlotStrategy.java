package Strategy;

import ParkingLot.ParkingLot;
import ParkingLot.Floor;
import Vehicle.Vehicle;
import Gate.EntryGate;
import Slot.ParkingSlot;
import java.util.*;

public class NearestSlotStrategy implements SlotAssignmentStrategy {

    @Override
    public ParkingSlot assignSlot(ParkingLot parkingLot, Vehicle vehicle, EntryGate gate) {
        Floor gateFloor = gate.getFloor();

        if (gateFloor != null) {
            List<ParkingSlot> availableSlots = gateFloor.getAvailableSlots(vehicle);
            if (!availableSlots.isEmpty()) {
                return findNearestSlot(availableSlots, gate);
            }
        }

        for (Floor floor : parkingLot.getFloors()) {
            if (floor != gateFloor) {
                List<ParkingSlot> availableSlots = floor.getAvailableSlots(vehicle);
                if (!availableSlots.isEmpty()) {
                    return findNearestSlot(availableSlots, gate);
                }
            }
        }

        return null;
    }

    private ParkingSlot findNearestSlot(List<ParkingSlot> slots, EntryGate gate) {
        return slots.stream()
            .min((s1, s2) -> {
                double d1 = s1.getDistanceFromGate(gate);
                double d2 = s2.getDistanceFromGate(gate);
                return Double.compare(d1, d2);
            })
            .orElse(null);
    }
}