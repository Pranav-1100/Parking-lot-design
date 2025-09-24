package Vehicle;

public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, "CAR");
    }

    @Override
    public String getRequiredSlotSize() {
        return "MEDIUM";
    }

    @Override
    public boolean needsPower() {
        return false;
    }
}