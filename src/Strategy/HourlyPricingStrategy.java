package Strategy;

import Ticket.Ticket;
import java.util.Map;

public class HourlyPricingStrategy implements PricingStrategy {
    private Map<String, Double> hourlyRates = Map.of(
        "BIKE", 20.0,
        "CAR", 40.0,
        "TRUCK", 60.0,
        "ELECTRIC_BIKE", 25.0,
        "ELECTRIC_CAR", 50.0,
        "ELECTRIC_TRUCK", 70.0
    );

    private double chargingFeePerHour = 10.0;

    @Override
    public double calculateFee(Ticket ticket) {
        long durationInMinutes = ticket.getDurationInMinutes();
        double durationInHours = Math.ceil(durationInMinutes / 60.0);

        String vehicleType = ticket.getVehicle().getVehicleType();
        double hourlyRate = hourlyRates.getOrDefault(vehicleType, 40.0);

        double baseFee = durationInHours * hourlyRate;

        if (ticket.getVehicle().needsPower()) {
            baseFee += durationInHours * chargingFeePerHour;
        }

        return Math.max(baseFee, hourlyRate);
    }
}