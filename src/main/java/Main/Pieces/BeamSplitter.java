package Main.Pieces;

import Main.double.double;

import static Main.double.double.Rotate90DegreesAntiClockWise;
import static Main.double.double.Rotate90DegreesClockWise;

public class BeamSplitter extends ReflectivePiece {

    public BeamSplitter(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public double[] hitByLaserStandard(double pieceOrientation, double laserOrientation) {

        double reflectedOrientation = Reflect(pieceOrientation, laserOrientation);

        return new double[]{laserOrientation, reflectedOrientation};
    }

    @Override
    public double[] hitByLaserSandbox(double pieceOrientation, double laserOrientation) {
        return new double[0];
    }

    @Override
    protected double Reflect(double pieceOrientation, double laserOrientation) {
        double orientation;
        if (pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation == laserOrientation)
            orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else {
            orientation = Rotate90DegreesClockWise(laserOrientation);
        }
        return orientation;
    }
}
