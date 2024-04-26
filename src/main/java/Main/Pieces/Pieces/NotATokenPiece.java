package Main.Pieces.Pieces;

import Main.Pieces.Piece;

public abstract class NotATokenPiece extends Piece {
    public NotATokenPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public NotATokenPiece() {
        super();
    }


}
