package Vehicle;

public class Bike extends Vehicle {
    public Bike(String licensePlate) {
        super(licensePlate, "BIKE");
    }

    @Override
    public String getRequiredSlotSize() {
        return "SMALL";
    }

    @Override
    public boolean needsPower() {
        return false;
    }
}