package Main.Shapes;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import static Main.Constants.*;

public class LineSegment extends Shape {

    Point2D.Double point1;
    Point2D.Double point2;



    public LineSegment(Point2D.Double point1,Point2D.Double point2){
        this.point1=point1;
        this.point2=point2;


        // Find the center of the segment
        double centerX = (point1.x + point2.x) / 2;
        double centerY = (point1.y + point2.y) / 2;

        this.center=new Point2D.Double(centerX,centerY);

    }





    public Point2D.Double getPoint1() {
        return point1;
    }

    public Point2D.Double getPoint2() {
        return point2;
    }


    public List<Point2D.Double> findIntersections(double angdeg, Point2D.Double startingPoint) {


        double slopeLine;
        double interceptLine;

        double slopeSegment;
        double interceptSegment;

        Point2D.Double intersection;

        boolean isSegmentVertical = Math.abs(point1.x - point2.x) < TOLERANCE.value;
        boolean isLineVertical = Math.abs(angdeg-90) < TOLERANCE.value || Math.abs(angdeg-270) < TOLERANCE.value;


        if (isSegmentVertical && isLineVertical) {
            return null;
        }

        if (isSegmentVertical) {
            slopeLine = Math.tan(Math.toRadians(angdeg));
            interceptLine = startingPoint.y - slopeLine * startingPoint.x;

            double y = slopeLine * point1.x + interceptLine;

            intersection = new Point2D.Double(point1.x, y);


        } else if (isLineVertical) {
            slopeSegment = (point2.y - point1.y) / (point2.x - point1.x);
            interceptSegment = point1.y - slopeSegment * point1.x;

            double y = slopeSegment * startingPoint.x + interceptSegment;

            intersection = new Point2D.Double(startingPoint.x, y);

        } else {

            slopeLine = Math.tan(Math.toRadians(angdeg));
            interceptLine = startingPoint.y - slopeLine * startingPoint.x;

            slopeSegment = (point2.y - point1.y) / (point2.x - point1.x);
            interceptSegment = point1.y - slopeSegment * point1.x;

            boolean isSlopesParallel = Math.abs(slopeSegment-slopeLine) < TOLERANCE.value;
            if (isSlopesParallel){
                return null;
            }

            double x = -((interceptLine - interceptSegment) / (slopeLine - slopeSegment));
            double y = slopeSegment * x + interceptSegment;

            intersection = new Point2D.Double(x, y);

        }


        if (isIntersectionOnLineSegment(intersection)) {

            //line and segment only intersects on place
            List<Point2D.Double> intersections = new ArrayList<>();
            intersections.add(intersection);

            return intersections;

        }


        return null;
    }



    public static Point2D.Double rotatePoint(Point2D.Double center, Point2D.Double point, double angleDegrees) {
        // Convert angle from degrees to radians
        double angleRadians = Math.toRadians(angleDegrees);

        // Calculate the coordinates of the rotated point
        double rotatedX = center.getX() + (point.getX() - center.getX()) * Math.cos(angleRadians) - (point.getY() - center.getY()) * Math.sin(angleRadians);
        double rotatedY = center.getY() + (point.getX() - center.getX()) * Math.sin(angleRadians) + (point.getY() - center.getY()) * Math.cos(angleRadians);

        return new Point2D.Double(rotatedX, rotatedY);
    }
    @Override
    public void rotateShape(double angle, Point2D.Double centerOfRotation) {

        point1 = rotatePoint(centerOfRotation,point1,angle);
        point2 = rotatePoint(centerOfRotation,point2,angle);



    }



    public static LineSegment createLineSegment(Point2D.Double center) {

        double r = SITBOX_RADIUS.value;
        double orientation = DEFAULT_ORIENTATION_HITBOX.value;

        double x1 = center.x + r * Math.cos(Math.toRadians(orientation));
        double y1 = center.y + r * Math.sin(Math.toRadians(orientation));

        double x2 = center.x + r * Math.cos(Math.toRadians(orientation - 180));
        double y2 = center.y + r * Math.sin(Math.toRadians(orientation - 180));

        return new LineSegment(new Point2D.Double(x2, y2), new Point2D.Double(x1, y1));
    }




    public boolean isIntersectionOnLineSegment(Point2D.Double intersection) {

        double minX = Math.min(point1.x, point2.x);
        double maxX = Math.max(point1.x, point2.x);
        double minY = Math.min(point1.y, point2.y);
        double maxY = Math.max(point1.y, point2.y);


        boolean isInterSectionOnLineSegment =
                intersection.x >= minX - TOLERANCE.value && intersection.x <= maxX + TOLERANCE.value &&
                intersection.y >= minY - TOLERANCE.value && intersection.y <= maxY + TOLERANCE.value;

        boolean isStartingPointOnLineSegment =
                intersection.x >= minX - TOLERANCE.value && intersection.x <= maxX + TOLERANCE.value &&
                        intersection.y >= minY - TOLERANCE.value && intersection.y <= maxY + TOLERANCE.value;



        return (isInterSectionOnLineSegment);
    }
}
