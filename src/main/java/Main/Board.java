package Main;
import Main.Pieces.Piece;


import java.util.ArrayList;
import java.util.List;

public class Board {

    private ArrayList<PieceOnBoard> board;
    private final double boardLength=100;
    public final static double DEFAULT_ORIENTATION = 270;
    
    public boolean isOutOfBounds(double x, double y) {
        return x < 0 || x >= 100 || y < 0 || y >= 100;
    }
    
    public boolean isOutOfBounds(Point point) {
        return isOutOfBounds(point.x, point.y);
    }



    public List<Piece> getPiecesOnBoard() {
        ArrayList<Piece> pieceList=new ArrayList<Piece>();
        for (PieceOnBoard pieceOnBoard:board) {
            pieceList.add(pieceOnBoard.piece);
        }
        return pieceList;
    }


    public MoveStatusCode placePiece(Piece piece, double x, double y) {
        boolean isOutOfBounds = isOutOfBounds(x, y);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        boolean isPositionOccupied = getPieceOnBoard(x,y) != null;
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        Point point = positionOfPiece(piece);
        boolean isPieceOnBoard = (point != null);

        if (isPieceOnBoard) {
            if (!piece.isMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(point);
        }

        board.add(new PieceOnBoard(piece, DEFAULT_ORIENTATION, new Point(x,y)));

        return MoveStatusCode.OK;
    }

    public MoveStatusCode rotatePiece(Piece piece, double orientation) {
        if (!piece.isRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = positionOfPiece(piece);
        if (point == null) return MoveStatusCode.PieceNotOnBoard;

        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        pieceOnBoard.orientation=orientation;

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, double orientation, double x, double y) {
        MoveStatusCode response = placePiece(piece, x, y);
        if (response != MoveStatusCode.OK)
            return response;

        return rotatePiece(piece, orientation);
    }

    public Point positionOfPiece(Piece piece) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard == null) continue;
            if (pieceOnBoard.piece == piece) {
                return pieceOnBoard.position;
            }
        }
        return null;
    }

    public Piece findFirstPiece(Class<? extends Piece> PieceType) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard == null) continue;
            if (pieceOnBoard.piece.getClass().isAssignableFrom(PieceType)) {
                return pieceOnBoard.piece;
            }
        }
        return null;
    }

    private void removePieceAt(Point point) {

        for (int i = 0; i < board.size(); i++) {
            PieceOnBoard pieceOnBoard = board.get(i);
            if (pieceOnBoard == null) continue;
            if (pieceOnBoard.position == point) {
                board.remove(i);
            }
        }
    }

    public Piece getPiece(double x, double y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x,y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }

    private PieceOnBoard getPieceOnBoard(Point point) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard == null) continue;
            if (pieceOnBoard.position == point) {
                return pieceOnBoard;
            }

        }
        return null;
    }

    private PieceOnBoard getPieceOnBoard(double x, double y) {

        Point point = new Point(x,y);
        return getPieceOnBoard(point);
    }
    public double getOrientationOf(Piece piece) {
        Point point = positionOfPiece(piece);
        return getPieceOnBoard(point).orientation;
    }

    private static class PieceOnBoard {

        private Piece piece;
        private double orientation;
        private Point position;
        private Pair x_range;
        private Pair y_range;

        public PieceOnBoard(Piece piece, double orientation, Point point) {
            this.piece = piece;
            this.orientation = orientation;
            this.position = point;

            this.x_range = new Pair(position.x-5,position.x+5);
            this.y_range = new Pair(position.x-5,position.y+5);
        }
    }


}




