package point;

public class Line {

    private Point p1;
    private Point p2;

    // Default Constructor
    public Line() {
        p1 = new Point(0, 0);
        p2 = new Point(0, 0);
    }

    // Parameterized Constructor
    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    // Getter for p1
    public Point getP1() {
        return p1;
    }

    // Setter for p1
    public void setP1(Point p1) {
        this.p1 = p1;
    }

    // Getter for p2
    public Point getP2() {
        return p2;
    }

    // Setter for p2
    public void setP2(Point p2) {
        this.p2 = p2;
    }

    // Calculate line length
    public double length() {
        return p1.distance(p2);
    }

    // Convert line to String
    @Override
    public String toString() {
        return "Line from " + p1 + " to " + p2;
    }
}