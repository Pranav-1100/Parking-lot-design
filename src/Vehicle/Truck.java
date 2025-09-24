package Vehicle;

public class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate, "TRUCK");
    }

    @Override
    public String getRequiredSlotSize() {
        return "LARGE";
    }

    @Override
    public boolean needsPower() {
        return false;
    }
}