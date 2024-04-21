package Main.Shapes;
import java.awt.geom.Point2D;
import java.util.List;

public abstract class Shape {

    public Point2D.Double center;

    public abstract List<Point2D.Double> findIntersections(double angle, Point2D.Double startingPoint);

    public abstract void rotateShape(double angle,Point2D.Double centerOfRotation);

    public Point2D.Double getCenter() {
        return center;
    }
}
