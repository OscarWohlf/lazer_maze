package Main.Boards;

import Main.MoveStatusCode;
import Main.double.double;
import Main.Pieces.Piece;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BoardStandard extends Board {

    private final PieceOnBoard[][] board;
    public final static double DEFAULT_ORIENTATION = double.DOWN;

    public boolean isOutOfBounds(int x, int y) {
        return x < 0 || x >= board[0].length || y < 0 || y >= board.length;
    }

    public boolean isOutOfBounds(Point point) {
        return isOutOfBounds(point.x, point.y);
    }

    public boolean isOccupied(int x, int y) {
        return getPieceOnBoard(x, y) != null;
    }

    public boolean isOccupied(Point point) {
        return isOccupied(point.x, point.y);
    }

    public List<Piece> getPiecesOnBoard() {
        List<Piece> pieces = new ArrayList<>();
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                Piece piece = getPiece(x, y);
                if (piece != null) pieces.add(piece);
            }
        }
        return pieces;
    }

    public BoardStandard() {
        int size = 5;
        board = new PieceOnBoard[size][size];
    }

    public MoveStatusCode placePiece(Piece piece, double orientation, int x, int y) {
        boolean isOutOfBounds = isOutOfBounds(x, y);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        boolean isPositionOccupied = getPieceOnBoard(x, y) != null;
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        Point point = positionOfPiece(piece);
        boolean isPieceOnBoard = (point != null);

        if (isPieceOnBoard) {
            if (!piece.isMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(point);
        }

        board[y][x] = new PieceOnBoard(piece, orientation);
        return MoveStatusCode.OK;
    }

    public MoveStatusCode rotatePiece(Piece piece, double orientation) {
        if (!piece.isRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = positionOfPiece(piece);
        if (point == null) return MoveStatusCode.PieceNotOnBoard;

        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        pieceOnBoard.orientation = orientation;

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, int x, int y) {
        return placePiece(piece, DEFAULT_ORIENTATION, x, y);
    }

    public Point positionOfPiece(Piece piece) {
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                PieceOnBoard pieceOnBoard = board[y][x];
                if (pieceOnBoard == null) continue;
                if (pieceOnBoard.piece == piece) {
                    return new Point(x, y);
                }
            }
        }
        return null;
    }

    public Piece findFirstPiece(Class<? extends Piece> pieceType) {
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                Piece piece = getPiece(x, y);
                if (piece != null && piece.getClass() == pieceType) return piece;
            }
        }
        return null;
    }

    private void removePieceAt(Point point) {
        board[point.y][point.x] = null;
    }

    public void removePiece(int row, int col) {
        board[row][col] = null;
    }

    public Piece getPiece(int x, int y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }

    private PieceOnBoard getPieceOnBoard(int x, int y) {
        return board[y][x];
    }

    private PieceOnBoard getPieceOnBoard(Point point) {
        return getPieceOnBoard(point.x, point.y);
    }

    public double getOrientationOf(Piece piece) {
        Point point = positionOfPiece(piece);
        return getPieceOnBoard(point).orientation;
    }

    private static class PieceOnBoard {

        private Piece piece;
        private double orientation;

        public PieceOnBoard(Piece piece, double orientation) {
            this.piece = piece;
            this.orientation = orientation;
        }

    }
}

