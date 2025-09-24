package Slot;

import java.util.*;
import Vehicle.Vehicle;
import Common.Position;
import Gate.Gate;

public class ParkingSlot implements Comparable<ParkingSlot> {
    private String id;
    private boolean occupied;
    private Vehicle vehicle;
    private List<SlotDecorator> decorators;
    private Position position;
    private Gate nearestGate;

    public ParkingSlot(String id, Position position) {
        this.id = id;
        this.position = position;
        this.occupied = false;
        this.decorators = new ArrayList<>();
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean assignVehicle(Vehicle vehicle) {
        if (occupied) return false;
        this.vehicle = vehicle;
        this.occupied = true;
        return true;
    }

    public Vehicle freeSlot() {
        Vehicle temp = vehicle;
        vehicle = null;
        occupied = false;
        return temp;
    }

    public void addDecorator(SlotDecorator decorator) {
        decorators.add(decorator);
    }

    public boolean hasPower() {
        return decorators.stream()
            .anyMatch(d -> d instanceof PowerSlotDecorator);
    }

    public String getSize() {
        return decorators.stream()
            .filter(d -> d instanceof SizeDecorator)
            .map(d -> ((SizeDecorator) d).getSize())
            .findFirst()
            .orElse("MEDIUM");
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        String requiredSize = vehicle.getRequiredSlotSize();
        String slotSize = getSize();

        boolean sizeMatch = slotSize.equals(requiredSize);
        boolean powerMatch = !vehicle.needsPower() || hasPower();

        return sizeMatch && powerMatch;
    }

    public double getDistanceFromGate(Gate gate) {
        return ParkingLot.DistanceCalculator.calculateRealDistance(gate.getPosition(), position);
    }

    public void setNearestGate(Gate gate) {
        this.nearestGate = gate;
    }

    @Override
    public int compareTo(ParkingSlot other) {
        if (this.nearestGate != null) {
            double thisDistance = this.getDistanceFromGate(nearestGate);
            double otherDistance = other.getDistanceFromGate(nearestGate);
            int comparison = Double.compare(thisDistance, otherDistance);
            if (comparison != 0) return comparison;
        }
        return id.compareTo(other.id);
    }

    public String getId() { return id; }
    public Position getPosition() { return position; }
    public Vehicle getVehicle() { return vehicle; }
    public List<SlotDecorator> getDecorators() { return decorators; }
}