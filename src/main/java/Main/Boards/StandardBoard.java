package Main.Boards;

import Main.MoveStatusCode;
import Main.Orientations.*;
import Main.Pieces.Piece;
import Main.Pieces.Pieces.LaserPiece;
import Main.Point;
import Main.Verifier.LaserShot;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static Main.GameMode.StandardMode;

public class StandardBoard extends Board {

    private final List<PieceOnBoard> board = new ArrayList<>();
    private final int size = 5;
    public final static Orientation DEFAULT_ORIENTATION = new Orientation(OrientationENUM.DOWN.degrees);



    public boolean isOutOfBounds(double x, double y) {
        return x < 0 || x >= size || y < 0 || y >= size;
    }

    public boolean isOutOfBounds(Point point) {
        return isOutOfBounds(point.x, point.y);
    }

    public boolean isOccupied(double x, double y) {
        return getPieceOnBoard(x, y) != null;
    }

    public boolean isOccupied(Point point) {
        return isOccupied(point.x, point.y);
    }

    public List<Piece> getPiecesOnBoard() {

        return board.stream().map(pieceOnBoard -> pieceOnBoard.piece).collect(Collectors.toList());
    }

    public MoveStatusCode placePiece(Piece piece, Orientation orientation, double x, double y) {
        boolean isOutOfBounds = isOutOfBounds(x, y);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        boolean isPositionOccupied = getPieceOnBoard(x, y) != null;
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        Point point = getPositionOfPiece(piece);
        boolean isPieceOnBoard = (point != null);

        if (isPieceOnBoard) {
            if (!piece.getIsMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(point);
        }

        PieceOnBoard pieceOnBoard = new PieceOnBoard(x, y, piece, orientation);
        board.add(pieceOnBoard);
        return MoveStatusCode.OK;
    }

    public MoveStatusCode rotatePiece(Piece piece, Orientation orientation) {
        if (!piece.getIsRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = getPositionOfPiece(piece);
        if (point == null) return MoveStatusCode.PieceNotOnBoard;

        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        pieceOnBoard.orientation = orientation;

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, double x, double y) {
        return placePiece(piece, DEFAULT_ORIENTATION, x, y);
    }

    public Point getPositionOfPiece(Piece piece) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard.piece == piece) return pieceOnBoard.getPosition();
        }
        return null;
    }

    public Piece findFirstPiece(Class<? extends Piece> pieceType) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard.piece.getClass() == pieceType) return pieceOnBoard.piece;
        }
        return null;
    }

    public void removePieceAt(Point point) {
        board.removeIf(pieceOnBoard -> pieceOnBoard.getPosition().equals(point));
    }

    public void removePieceAt(double x, double y) {
        removePieceAt(new Point(x, y));
    }

    public Piece getPiece(double x, double y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }

    private PieceOnBoard getPieceOnBoard(double x, double y) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard.x == x && pieceOnBoard.y == y) return pieceOnBoard;
        }
        return null;
    }

    private PieceOnBoard getPieceOnBoard(Point point) {
        return getPieceOnBoard(point.x, point.y);
    }

    public Orientation getOrientationOf(Piece piece) {
        Point point = getPositionOfPiece(piece);
        return getPieceOnBoard(point).orientation;
    }

    @Override
    public Orientation[] getOrientationsAfterPieceIsHit(Piece piece, LaserShot laserShot) {
        return piece.hitByLaser(StandardMode, getOrientationOf(piece), laserShot.getOrientation());
    }

    @Override
    public Point getLasersFirstPosition(LaserPiece laserPiece) {
        return getPositionOfPiece(laserPiece);
    }

    @Override
    public String toString() {
        PieceOnBoard[][] boardArray = new PieceOnBoard[size][size];
        for (PieceOnBoard pieceOnBoard : board) {
            boardArray[4-(int) pieceOnBoard.y][(int) pieceOnBoard.x] = pieceOnBoard;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Board:\n");
        for (double y = 0; y < size; y++) {
            sb.append(4-y).append(" ");
            for (double x = 0; x < size; x++) {
                PieceOnBoard pieceOnBoard = boardArray[(int) y][(int) x];
                sb.append(pieceOnBoard == null ? " " : pieceOnBoard.piece.getClass().getSimpleName().charAt(0));
                sb.append(" ");
            }
            sb.append("\n");
        }
        sb.append("  0 1 2 3 4\n");
        return sb.toString();
    }









    static class PieceOnBoard {

        Piece piece;
        private Orientation orientation;

        private double x;
        private double y;

        public Point getPosition() {
            return new Point(x, y);
        }

        @Override
        public String toString() {
            return
                    "PieceOnBoard: " + piece.getClass();
        }

        public PieceOnBoard(double x, double y, Piece piece, Orientation orientation) {
            this.x = x;
            this.y = y;
            this.piece = piece;
            this.orientation = orientation;
        }
    }


}

