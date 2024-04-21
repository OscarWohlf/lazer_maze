package Main.Boards;

import Main.MoveStatusCode;
import Main.Pieces.Piece;

import java.awt.*;
import java.util.List;

public abstract class Board {

    public abstract boolean isOutOfBounds(int x, int y);

    public abstract boolean isOutOfBounds(Point point);


    public abstract boolean isOccupied(int x, int y);

    public abstract boolean isOccupied(Point point);

    public abstract List<Piece> getPiecesOnBoard();

    public abstract MoveStatusCode placePiece(Piece piece, double orientation, int x, int y);

    public abstract MoveStatusCode rotatePiece(Piece piece, double orientation);

    public abstract MoveStatusCode placePiece(Piece piece, int x, int y);
    public abstract Point positionOfPiece(Piece piece);

    public abstract Piece findFirstPiece(Class<? extends Piece> pieceType);

    public abstract void removePiece(int row, int col);

    public abstract Piece getPiece(int x, int y);

    public abstract Piece getPiece(Point point);

    public abstract double getOrientationOf(Piece piece);


}
