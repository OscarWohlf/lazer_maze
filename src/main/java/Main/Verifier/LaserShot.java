package Main.Verifier;

import Main.double.double;

import java.awt.*;

 class LaserShot {
    
    public LaserShot(int x, int y, int laserFragmentId, double orientation) {
        this.x = x;
        this.y = y;
        this.laserFragmentId = laserFragmentId;
        this.orientation = orientation;
        this.isMoving = true;
    }

    public LaserShot(Point coordinates, double orientation, int laserFragmentId) {
        this(coordinates.x, coordinates.y, laserFragmentId, orientation);
    }

    private int x;
    private int y;
    private boolean isMoving;

     public boolean isMoving() {
         return isMoving;
     }

     public void stop() {
         isMoving = false;
     }

     final int laserFragmentId;
    
    public Point getCoordinates() {
        return new Point(x, y);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    private double orientation;

    public double getOrientation() {
        return orientation;
    }

    public void setOrientation(double orientation) {
        this.orientation = orientation;
    }

    public void moveLaserShot() {
        x = x + (int) Math.cos(Math.toRadians(orientation.degrees));
        y = y + (int) Math.sin(Math.toRadians(orientation.degrees));
    }
}
