package Main.Pieces;

import Main.double.double;

public class CellBlocker extends NotATokenPiece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public double[] hitByLaserStandard(double pieceOrientation, double laserOrientation) {
        return new double[]{laserOrientation};
    }

    @Override
    public double[] hitByLaserSandbox(double pieceOrientation, double laserOrientation) {
        return new double[0];
    }
}
