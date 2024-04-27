package Main.Boards.Verifier;

import Main.Boards.Board;
import Main.Boards.SandboxBoard;
import Main.Orientations.*;
import Main.Pieces.Piece;
import Main.Point;

import static Main.Settings.getSettings;


public class LaserShot {
    
    public LaserShot(double x, double y, int laserFragmentId, Orientation orientation) {
        this.x = x;
        this.y = y;
        this.laserFragmentId = laserFragmentId;
        this.orientation = orientation;
        this.isMoving = true;
    }

    public LaserShot(Point coordinates, Orientation orientation, int laserFragmentId) {
        this(coordinates.x, coordinates.y, laserFragmentId, orientation);
    }


    private Piece pieceThatWasJustHit;
    private double x;
    private double y;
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

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private Orientation orientation;

    public Orientation getOrientation() {
        return orientation;
    }

    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public void moveLaserShot(Board configuration) {

        if (configuration instanceof SandboxBoard) {
            x = x + getSettings().LASER_CHECKDISTANCE * Math.cos(Math.toRadians(orientation.degrees));
            y = y + getSettings().LASER_CHECKDISTANCE * Math.sin(Math.toRadians(orientation.degrees));

        } else {
            x = x + (int) Math.cos(Math.toRadians(orientation.degrees));
            y = y + (int) Math.sin(Math.toRadians(orientation.degrees));
        }
    }




    public Piece getPieceThatWasJustHit() {
        return pieceThatWasJustHit;
    }

    public void setPieceThatWasJustHit(Piece pieceThatWasJustHit) {
        this.pieceThatWasJustHit = pieceThatWasJustHit;
    }
}
