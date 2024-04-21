package Main.Shapes;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import static Main.Constants.*;

public class SegmentedShape extends Shape {

    List<LineSegment> segments;


    public SegmentedShape(List<LineSegment> segments) {

        this.segments=segments;



    }



    @Override
    public List<Point2D.Double> findIntersections(double angle, Point2D.Double startingPoint) {

        ArrayList<Point2D.Double> intersections= new ArrayList<>(){};

        for (LineSegment segment : segments) {

            List<Point2D.Double> intersection = segment.findIntersections(angle,startingPoint);


            if (intersection != null) {
                intersections.add(intersection.getFirst());
            }

        }

        if (intersections.isEmpty()) {
            return null;
        }

        return intersections;
    }

    @Override
    public void rotateShape(double angdeg, Point2D.Double centerOfRotation) {
        for(LineSegment lineSegment:segments) {
            lineSegment.rotateShape(angdeg,centerOfRotation);
        }
    }




    public List<LineSegment> getSegments() {
        return segments;
    }




    public static SegmentedShape createSegmentedShapeFromPoints(Point2D.Double center, double orientation, int points) {

        return switch (points) {
            case 3 -> createTriangle(center);
            case 4 -> createSquare(center);
            default -> throw new IllegalArgumentException("Only triangle and squares can be made atm");
        };


    }

    public static Point2D.Double[] findCornerCoordinates(Point2D.Double center) {


        double r = SITBOX_RADIUS.value;
        double orientation = DEFAULT_ORIENTATION_HITBOX.value;

        double x = center.x + r * Math.cos(Math.toRadians(orientation));
        double y = center.y + r * Math.sin(Math.toRadians(orientation));
        Point2D.Double upper = new Point2D.Double(x,y);

        double x1 = center.x + r * Math.cos(Math.toRadians(orientation-180));
        double y1 = center.y + r * Math.sin(Math.toRadians(orientation-180));

        Point2D.Double lower = new Point2D.Double(x1,y1);


        return new Point2D.Double[]{lower,upper};

    }


    private void setCenter(Point2D.Double pointA, Point2D.Double pointB){

        // Find the center of the segment
        double centerX = (pointA.x + pointB.x) / 2;
        double centerY = (pointA.y + pointB.y) / 2;

        this.center=new Point2D.Double(centerX,centerY);

    }

    public static SegmentedShape createTriangle(Point2D.Double center) {

        Point2D.Double[] cornerPoints =  findCornerCoordinates(center);
        Point2D.Double A = cornerPoints[0];
        Point2D.Double B = cornerPoints[1];
        Point2D.Double C = new Point2D.Double(cornerPoints[1].x,cornerPoints[0].y);


        return createSegmentedShapeFromPoints(A,B,C);
    }

    public static SegmentedShape createSquare(Point2D.Double center) {

        Point2D.Double[] cornerPoints =  findCornerCoordinates(center);
        Point2D.Double A = cornerPoints[0];
        Point2D.Double C = cornerPoints[1];
        Point2D.Double B = new Point2D.Double(cornerPoints[0].x,cornerPoints[1].y);
        Point2D.Double D = new Point2D.Double(cornerPoints[1].x,cornerPoints[0].y);

        return createSegmentedShapeFromPoints(A,B,C,D);
    }

    public static SegmentedShape RotateSegmentedShape(Point2D.Double center) {

        Point2D.Double[] cornerPoints =  findCornerCoordinates(center);
        Point2D.Double A = cornerPoints[0];
        Point2D.Double C = cornerPoints[1];
        Point2D.Double B = new Point2D.Double(cornerPoints[0].x,cornerPoints[1].y);
        Point2D.Double D = new Point2D.Double(cornerPoints[1].x,cornerPoints[0].y);

        return createSegmentedShapeFromPoints(A,B,C,D);
    }





    public static SegmentedShape createSquareFromLength(double boardLength) {

        Point2D.Double A = new Point2D.Double(0, 0);
        Point2D.Double B = new Point2D.Double(0, boardLength);
        Point2D.Double C = new Point2D.Double(boardLength, boardLength);
        Point2D.Double D = new Point2D.Double(boardLength, 0);

        return createSegmentedShapeFromPoints(A,B,C,D);
    }


    public static SegmentedShape createSegmentedShapeFromPoints(Point2D.Double... points) {
        
        List<LineSegment> segments = new ArrayList<>();
        for (int i = 0; i < points.length; i++) {


            Point2D.Double startPoint = points[i];
            Point2D.Double endPoint = points[(i + 1) % points.length]; // Wrap around for the last point
            segments.add(new LineSegment(startPoint, endPoint));
        }

        return new SegmentedShape(segments);
    }
}




