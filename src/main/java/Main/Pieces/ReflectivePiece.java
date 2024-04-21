package Main.Pieces;

import Main.double.double;

public abstract class ReflectivePiece extends Piece {
    public ReflectivePiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public ReflectivePiece() {
        super();
    }



    protected abstract double Reflect(double pieceOrientation, double laserOrientation);
}
