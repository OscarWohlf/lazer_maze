package Main.Shapes;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import static Main.Constants.SITBOX_RADIUS;
import static Main.Constants.TOLERANCE;

public class Circle extends Shape {

    private final double radius;

    public Circle(Point2D.Double center) {
        super.center = center;
        this.radius = SITBOX_RADIUS.value;
    }

    public Point2D.Double findPointOnCircle(double orientation){

        double x = center.x + radius * Math.cos(Math.toRadians(orientation));
        double y = center.y + radius * Math.sin(Math.toRadians(orientation));

        return new Point2D.Double(x,y);

    }



    public List<Point2D.Double> findIntersections(double angdeg, Point2D.Double start) {
        boolean isLineVertical = Math.abs(angdeg-90) < TOLERANCE.value || Math.abs(angdeg-270) < TOLERANCE.value;

        if (isLineVertical) {
            return verticalLineAndIntersection(start);
        }

        double slope = Math.tan(Math.toRadians(angdeg));
        double b = start.y - slope * start.x;

        // Inserting linear function into circle equation gives quadratic.
        // Finding equation coefficients.
        double A = Math.pow(slope, 2) + 1;
        double B = 2 * b * slope - 2 * slope * center.y - 2 * center.x;
        double C = Math.pow(b, 2) - 2 * b * center.y + Math.pow(center.x, 2) + Math.pow(center.y, 2) - Math.pow(radius, 2);

        double discriminant = Math.pow(B, 2) - (4 * A * C);

        if (discriminant <= 0) {
            return null;
        }

        double x1 = (-B + Math.sqrt(discriminant)) / (2 * A);
        double x2 = (-B - Math.sqrt(discriminant)) / (2 * A);

        double y1 = slope * x1 + b;
        double y2 = slope * x2 + b;


        Point2D.Double intersection1 = new Point2D.Double(x1, y1);
        Point2D.Double intersection2 = new Point2D.Double(x2, y2);

        List<Point2D.Double> intersections = new ArrayList<>();
        intersections.add(intersection1);
        intersections.add(intersection2);

        return intersections;
    }

    @Override
    public void rotateShape(double angdeg, Point2D.Double startingPoint) {
        //doesent make much sence for circle :)
    }

    private List<Point2D.Double> verticalLineAndIntersection(Point2D.Double start) {
        double a = start.x;

        double sqrt = Math.sqrt(Math.pow(radius, 2) - Math.pow(a - center.x, 2));

        double y1 = center.y + sqrt;
        double y2 = center.y - sqrt;

        boolean noIntersect = Double.isNaN(sqrt);
        boolean onePointIntersect = Math.abs(y1-y2) < TOLERANCE.value;

        if (noIntersect || onePointIntersect) {
            return null;
        }


        Point2D.Double intersection1 = new Point2D.Double(start.x, y1);
        Point2D.Double intersection2 = new Point2D.Double(start.x, y2);

        ArrayList<Point2D.Double> intersections = new ArrayList<>();
        intersections.add(intersection1);
        intersections.add(intersection2);


        return intersections;
    }

    public boolean intersects(Circle other) {
        double distance = center.distance(other.center);
        double sumOfRadii = radius + other.radius;
        return distance <= sumOfRadii;
    }
}
