package ParkingLot;

import java.util.*;
import Slot.ParkingSlot;
import Gate.EntryGate;
import Gate.ExitGate;
import Vehicle.Vehicle;

public class Floor {
    private int floorNumber;
    private Map<EntryGate, TreeSet<ParkingSlot>> slotsByGate;
    private List<ParkingSlot> allSlots;
    private List<EntryGate> entryGates;
    private List<ExitGate> exitGates;

    public Floor(int floorNumber, List<ParkingSlot> slots, List<EntryGate> entryGates, List<ExitGate> exitGates) {
        this.floorNumber = floorNumber;
        this.allSlots = new ArrayList<>(slots);
        this.entryGates = entryGates;
        this.exitGates = exitGates;
        this.slotsByGate = new HashMap<>();

        for (EntryGate gate : entryGates) {
            gate.setFloor(this);
            TreeSet<ParkingSlot> gateSlots = new TreeSet<>();
            for (ParkingSlot slot : slots) {
                slot.setNearestGate(gate);
                gateSlots.add(slot);
            }
            slotsByGate.put(gate, gateSlots);
        }

        for (ExitGate gate : exitGates) {
            gate.setFloor(this);
        }
    }

    public TreeSet<ParkingSlot> getSlotsNearGate(EntryGate gate) {
        return slotsByGate.get(gate);
    }

    public List<ParkingSlot> getAvailableSlots(Vehicle vehicle) {
        return allSlots.stream()
            .filter(slot -> !slot.isOccupied() && slot.canFitVehicle(vehicle))
            .toList();
    }

    public boolean isFull() {
        return allSlots.stream().allMatch(ParkingSlot::isOccupied);
    }

    public int getAvailableSlotCount() {
        return (int) allSlots.stream().filter(slot -> !slot.isOccupied()).count();
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSlot> getAllSlots() { return allSlots; }
    public List<EntryGate> getEntryGates() { return entryGates; }
    public List<ExitGate> getExitGates() { return exitGates; }
}