package Main.Pieces;

import Main.Orientations.*;



public abstract class ReflectivePiece extends Piece {

    public ReflectivePiece (boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }
    protected abstract Orientation Reflect(Orientation sideOrPieceOrientation, Orientation laserOrientation);
}

