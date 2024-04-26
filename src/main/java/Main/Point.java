package Main;

import static Main.Constants.TOLERANCE;

public class Point {

    public double x;
    public double y;


    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point center) {
        if (center == null) {
            throw new IllegalArgumentException("Center point cannot be null");
        }

        double deltaX = x - center.x;
        double deltaY = y - center.y;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }


    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Point other = (Point) obj;

        double deltaX = Math.abs(x - other.x);
        double deltaY = Math.abs(y - other.y);

        return deltaX <= TOLERANCE.value && deltaY <= TOLERANCE.value;
    }
}


