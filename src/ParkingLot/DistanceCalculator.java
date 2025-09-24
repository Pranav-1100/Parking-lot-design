package ParkingLot;

import Common.Position;

public class DistanceCalculator {

    private static final double FLOOR_CHANGE_DISTANCE = 50.0;

    public static double calculateRealDistance(Position from, Position to) {
        double horizontalDistance = from.calculateDistance(to);

        if (from.getFloor() == to.getFloor()) {
            return horizontalDistance;
        }

        int floorDifference = Math.abs(from.getFloor() - to.getFloor());
        double verticalDistance = floorDifference * FLOOR_CHANGE_DISTANCE;

        return horizontalDistance + verticalDistance;
    }
}