package point;

public class Point {
    private double x;
    private double y;

    // Constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Getter for x
    public double getX() {
        return x;
    }

    // Setter for x
    public void setX(double x) {
        this.x = x;
    }

    // Getter for y
    public double getY() {
        return y;
    }

    // Setter for y
    public void setY(double y) {
        this.y = y;
    }
    // Calculate distance from origin (0,0)
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
    // Move the point
    public void translate(int dx, int dy) {
        x = x + dx;
        y = y + dy;
    }
    // Display point location
    @Override
    public String toString() {
        return "[" + x + ";" + y + "]";
    }
    // Calculate distance between two points
    public double distance(Point p) {
        double dx = this.x - p.x;
        double dy = this.y - p.y;

        return Math.sqrt(dx * dx + dy * dy);
    }
    // Update point location
    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }
}