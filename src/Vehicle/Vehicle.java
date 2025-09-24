package Vehicle;

public abstract class Vehicle {
    protected String licensePlate;
    protected String vehicleType;

    public Vehicle(String licensePlate, String vehicleType) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public abstract String getRequiredSlotSize();
    public abstract boolean needsPower();

    public String getLicensePlate() { return licensePlate; }
    public String getVehicleType() { return vehicleType; }
}