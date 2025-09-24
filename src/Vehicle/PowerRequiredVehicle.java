package Vehicle;

public class PowerRequiredVehicle extends Vehicle {
    private Vehicle vehicle;

    public PowerRequiredVehicle(Vehicle vehicle) {
        super(vehicle.getLicensePlate(), "ELECTRIC_" + vehicle.getVehicleType());
        this.vehicle = vehicle;
    }

    @Override
    public String getRequiredSlotSize() {
        return vehicle.getRequiredSlotSize();
    }

    @Override
    public boolean needsPower() {
        return true;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}