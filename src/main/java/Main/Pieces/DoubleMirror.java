package Main.Pieces;

import Main.double.double;

import static Main.double.double.Rotate90DegreesAntiClockWise;
import static Main.double.double.Rotate90DegreesClockWise;

public class DoubleMirror extends ReflectivePiece {

    public DoubleMirror(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public double[] hitByLaserStandard(double pieceOrientation, double laserOrientation) {
        return new double[]{Reflect(pieceOrientation, laserOrientation)};
    }

    @Override
    public double[] hitByLaserSandbox(double pieceOrientation, double laserOrientation) {
        return new double[0];
    }

    @Override
    protected double Reflect(double pieceOrientation, double laserOrientation) {
        boolean shouldReflectAntiClockwise = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation == laserOrientation;

        double reflectedOrientation;

        if (shouldReflectAntiClockwise)
            reflectedOrientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else
            reflectedOrientation = Rotate90DegreesClockWise(laserOrientation);

        return reflectedOrientation;
    }
}
