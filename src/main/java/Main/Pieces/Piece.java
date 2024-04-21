package Main.Pieces;

import Main.Mode;

import java.awt.geom.Point2D;

public abstract class Piece {

    protected boolean isMovable;

    protected boolean isRotatable;

    public Piece() {
        this(true, true);
    }

    public Piece(boolean isMovable, boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
    }

    public double[] hitByLaser(Mode mode, double pieceOrientation, double laserOrientation) {

        if (mode == Mode.SANDBOX) return hitByLaserSandbox(pieceOrientation, laserOrientation);


        return hitByLaserStandard((pieceOrientation), (laserOrientation));


    }

    public abstract double[] hitByLaserStandard(double pieceOrientation, double laserOrientation);

    public abstract double[] hitByLaserSandbox(double pieceOrientation, double  laserOrientation);

    public abstract Hitbox createHitBox(Point2D.Double center, double orientation);


    public boolean isMovable() {
        return isMovable;
    }

    public boolean isRotatable() {
        return isRotatable;
    }

}
