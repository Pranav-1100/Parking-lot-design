package Strategy;

import ParkingLot.ParkingLot;
import ParkingLot.Floor;
import Vehicle.Vehicle;
import Gate.EntryGate;
import Slot.ParkingSlot;
import java.util.*;

public class RandomSlotStrategy implements SlotAssignmentStrategy {
    private Random random = new Random();

    @Override
    public ParkingSlot assignSlot(ParkingLot parkingLot, Vehicle vehicle, EntryGate gate) {
        List<ParkingSlot> allAvailableSlots = new ArrayList<>();

        for (Floor floor : parkingLot.getFloors()) {
            allAvailableSlots.addAll(floor.getAvailableSlots(vehicle));
        }

        if (allAvailableSlots.isEmpty()) {
            return null;
        }

        int randomIndex = random.nextInt(allAvailableSlots.size());
        return allAvailableSlots.get(randomIndex);
    }
}