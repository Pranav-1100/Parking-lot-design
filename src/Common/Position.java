package Common;

public class Position {
    private double x;
    private double y;
    private int floor;

    public Position(double x, double y, int floor) {
        this.x = x;
        this.y = y;
        this.floor = floor;
    }

    public double calculateDistance(Position other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getFloor() { return floor; }
}