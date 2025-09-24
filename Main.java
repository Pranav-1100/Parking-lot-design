import java.util.*;
import Gate.EntryGate;
import Gate.ExitGate;
import ParkingLot.Floor;
import ParkingLot.ParkingLot;
import Payment.PaymentFactory;
import Slot.ParkingSlot;
import Slot.PowerSlotDecorator;
import Slot.SizeDecorator;
import Strategy.NearestSlotStrategy;
import Strategy.HourlyPricingStrategy;
import Ticket.Ticket;
import Vehicle.*;
import Common.Position;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Multi-Level Parking Lot System ===");

        ParkingSlot bikeSlot1 = new ParkingSlot("F0-B1", new Position(10.0, 15.0, 0));
        bikeSlot1.addDecorator(new SizeDecorator("SMALL"));

        ParkingSlot bikeSlot2 = new ParkingSlot("F1-B1", new Position(20.0, 25.0, 1));
        bikeSlot2.addDecorator(new SizeDecorator("SMALL"));

        ParkingSlot carSlot1 = new ParkingSlot("F0-C1", new Position(30.0, 40.0, 0));
        carSlot1.addDecorator(new SizeDecorator("MEDIUM"));

        ParkingSlot carSlot2 = new ParkingSlot("F1-C1", new Position(15.0, 30.0, 1));
        carSlot2.addDecorator(new SizeDecorator("MEDIUM"));

        ParkingSlot poweredCarSlot = new ParkingSlot("F0-C2", new Position(45.0, 20.0, 0));
        poweredCarSlot.addDecorator(new SizeDecorator("MEDIUM"));
        poweredCarSlot.addDecorator(new PowerSlotDecorator());

        ParkingSlot truckSlot = new ParkingSlot("F0-T1", new Position(60.0, 70.0, 0));
        truckSlot.addDecorator(new SizeDecorator("LARGE"));

        List<ParkingSlot> groundFloorSlots = Arrays.asList(bikeSlot1, carSlot1, poweredCarSlot, truckSlot);
        List<ParkingSlot> firstFloorSlots = Arrays.asList(bikeSlot2, carSlot2);

        EntryGate entryGate1 = new EntryGate("G1", new Position(0.0, 0.0, 0));
        EntryGate entryGate2 = new EntryGate("G2", new Position(80.0, 80.0, 0));
        EntryGate entryGate3 = new EntryGate("G3", new Position(25.0, 35.0, 1));
        ExitGate exitGate1 = new ExitGate("E1", new Position(40.0, 0.0, 0));
        ExitGate exitGate2 = new ExitGate("E2", new Position(30.0, 50.0, 1));

        Floor groundFloor = new Floor(0, groundFloorSlots, Arrays.asList(entryGate1, entryGate2), Arrays.asList(exitGate1));
        Floor firstFloor = new Floor(1, firstFloorSlots, Arrays.asList(entryGate3), Arrays.asList(exitGate2));

        ParkingLot lot = new ParkingLot(
            Arrays.asList(groundFloor, firstFloor),
            new NearestSlotStrategy(),
            new HourlyPricingStrategy(),
            new PaymentFactory()
        );

        System.out.println("\n=== Vehicle Entry Test ===");

        Vehicle bike = new Bike("BIKE-001");
        Ticket t1 = lot.enter(bike, entryGate1);
        System.out.println("Bike (via G1) assigned: " + (t1 != null ? t1.getAssignedSlot().getId() : "DENIED"));

        Vehicle car = new Car("CAR-001");
        Ticket t2 = lot.enter(car, entryGate1);
        System.out.println("Car (via G1) assigned: " + (t2 != null ? t2.getAssignedSlot().getId() : "DENIED"));

        Vehicle electricCar = new PowerRequiredVehicle(new Car("CAR-E"));
        Ticket t3 = lot.enter(electricCar, entryGate2);
        System.out.println("Electric Car (via G2) assigned: " + (t3 != null ? t3.getAssignedSlot().getId() : "DENIED"));

        Vehicle bike2 = new Bike("BIKE-002");
        Ticket t4 = lot.enter(bike2, entryGate3);
        System.out.println("Bike2 (via G3-Floor1) assigned: " + (t4 != null ? t4.getAssignedSlot().getId() : "DENIED"));

        Vehicle truck = new Truck("TRUCK-001");
        Ticket t5 = lot.enter(truck, entryGate1);
        System.out.println("Truck (via G1) assigned: " + (t5 != null ? t5.getAssignedSlot().getId() : "DENIED"));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n=== Vehicle Exit Test ===");

        if (t1 != null) lot.exit(t1, exitGate1, "CASH");
        if (t2 != null) lot.exit(t2, exitGate1, "CARD");
        if (t3 != null) lot.exit(t3, exitGate1, "CASH");
        if (t4 != null) lot.exit(t4, exitGate2, "CARD");
        if (t5 != null) lot.exit(t5, exitGate1, "CASH");

        System.out.println("\n=== System Status ===");
        System.out.println("Ground Floor Available Slots: " + groundFloor.getAvailableSlotCount());
        System.out.println("First Floor Available Slots: " + firstFloor.getAvailableSlotCount());
    }
}