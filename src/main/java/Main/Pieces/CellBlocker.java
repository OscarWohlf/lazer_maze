package Main.Pieces;

import Main.LaserShot;

public class CellBlocker extends Piece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(double pieceOrientation, LaserShot laser) {
        return null;
    }
}
