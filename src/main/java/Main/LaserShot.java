package Main;

import jdk.internal.util.xml.impl.Pair;

import java.awt.*;
import java.security.cert.PolicyNode;
import java.util.ArrayList;

public class LaserShot {
    public LaserShot(Point coordinates, Orientation orientation) {
        this.coordinates = coordinates;
        this.orientation = orientation;
        hasCrashed = false;
    }

    private Point coordinates;
    
    private Orientation orientation;

    private boolean hasCrashed;
    private final ArrayList<CustomPair<Integer, Point>> laserPointsAndCounter = new ArrayList<>();
    public void setHasCrashed(boolean b) {
        this.hasCrashed = b;
    }

    public boolean getHasCrashed(){
        return hasCrashed;
    }

    public Orientation getOrientation() {
        return orientation;
    }
    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public Point getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Point coordinates) {
        this.coordinates = coordinates;
    }
    
    public void moveToNextPosition(int counter) {
        laserPointsAndCounter.add(new CustomPair<>(counter, new Point(coordinates.x, coordinates.y)));
        coordinates.x = coordinates.x + (int) Math.cos(Math.toRadians(orientation.degrees));
        coordinates.y = coordinates.y + (int) Math.sin(Math.toRadians(orientation.degrees));
    }
}
