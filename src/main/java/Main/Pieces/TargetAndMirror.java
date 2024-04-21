package Main.Pieces;

import Main.double.double;

import static Main.double.double.Rotate90DegreesAntiClockWise;
import static Main.double.double.Rotate90DegreesClockWise;

public class TargetAndMirror extends ReflectivePiece {

    private boolean isATarget;

    public void resetIsTargetHitByLaser() {
        isTargetHitByLaser = false;
    }

    public boolean isTargetHitByLaser() {
        return isTargetHitByLaser;
    }

    public boolean isTarget() {
        return isATarget;
    }

    private boolean isTargetHitByLaser;

    public TargetAndMirror() {
        super();
    }

    public TargetAndMirror(boolean isMovable, boolean isRotatable) {
        this(isMovable, isRotatable, false);
    }

    public TargetAndMirror(boolean isMovable, boolean isRotatable, boolean isATarget) {
        super(isMovable, isRotatable);
        this.isATarget = isATarget;
        isTargetHitByLaser = false;
    }

    @Override
    public double[] hitByLaserStandard(double pieceOrientation, double laserOrientation) {
        isTargetHitByLaser = pieceOrientation == laserOrientation;
        
        boolean laserHitCrashSite = pieceOrientation.degrees == laserOrientation.degrees + 90;

        if (laserHitCrashSite) return null;
        
        if (isTargetHitByLaser) return new double[0];
        
        return new double[]{Reflect(pieceOrientation, laserOrientation)};
    }

    @Override
    public double[] hitByLaserSandbox(double pieceOrientation, double laserOrientation) {
        return new double[0];
    }

    @Override
    public double Reflect(double pieceOrientation, double laserOrientation) {
        boolean rotateAntiClockWise = pieceOrientation.isOppositeTo(laserOrientation);

        double orientation;

        if (rotateAntiClockWise) orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else orientation = Rotate90DegreesClockWise(laserOrientation);

        return orientation;
    }
}

