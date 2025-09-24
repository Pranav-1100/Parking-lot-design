package Gate;

import Common.Position;
import ParkingLot.Floor;

public abstract class Gate {
    protected String id;
    protected String gateType;
    protected Floor floor;
    protected Position position;

    public Gate(String id, String gateType, Position position) {
        this.id = id;
        this.gateType = gateType;
        this.position = position;
    }

    public String getId() { return id; }
    public String getGateType() { return gateType; }
    public Floor getFloor() { return floor; }
    public Position getPosition() { return position; }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }
}