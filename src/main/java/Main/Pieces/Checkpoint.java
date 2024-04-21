package Main.Pieces;

import Main.double.double;

public class Checkpoint extends Piece {

    public Checkpoint(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public double[] hitByLaserStandard(double pieceOrientation, double laserOrientation) {
        boolean isAligned = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation == laserOrientation;

        if (!isAligned) return null;

        return new double[]{laserOrientation};
    }

    @Override
    public double[] hitByLaserSandbox(double pieceOrientation, double laserOrientation) {
        return new double[0];
    }
}
