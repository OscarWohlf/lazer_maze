package Main.Boards;


import Main.MoveStatusCode;
import Main.Orientations.Orientation;
import Main.Pieces.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.PieceHitbox;
import Main.Point;
import Main.Shapes.Circle;
import Main.Shapes.LineSegment;
import Main.Shapes.SegmentedShape;
import Main.Verifier.LaserShot;

import java.util.ArrayList;
import java.util.List;

import static Main.Constants.*;
import static Main.GameMode.SandboxMode;


public class SandboxBoard extends Board {


    public static double sitbox_radius= SITBOX_RADIUS.value;
    private final ArrayList<PieceOnBoard> piecesOnBoard;


    public SandboxBoard() {

        this.piecesOnBoard = new ArrayList<>();

    }

    public MoveStatusCode rotatePiece(Piece piece, Orientation orientation) {
        if (!piece.getIsRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = getPositionOfPiece(piece);
        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        if (pieceOnBoard == null) return MoveStatusCode.PieceNotOnBoard;

        pieceOnBoard.rotatePiecesOnBoard(orientation);

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, Orientation orientation, Point coordinate) {
        Point old_coordinates = getPositionOfPiece(piece);

        boolean isPieceOnBoard = (old_coordinates != null);


        boolean isOutOfBounds = isOutOfBounds(coordinate);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;



        Circle sitbox = new Circle(coordinate);
        boolean isPositionOccupied = isPositionOccupied(sitbox);
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;


        if (isPieceOnBoard) {
            if (!piece.isMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(old_coordinates);
        }


        piecesOnBoard.add(new PieceOnBoard(piece, orientation, coordinate));
        return MoveStatusCode.OK;
    }
    public MoveStatusCode placePiece(Piece piece, Point coordinate) {
        return placePiece(piece, new Orientation(DEFAULT_ORIENTATION_OF_PIECE.value),coordinate);
    }
    public MoveStatusCode placePiece(Piece piece, Orientation orientation, double x, double y) {
        return placePiece(piece,orientation ,new Point(x,y));

    }
    public MoveStatusCode placePiece(Piece piece, double x, double y) {
        return placePiece(piece, new Orientation(DEFAULT_ORIENTATION_OF_PIECE.value), new Point(x,y));
    }



    public boolean isOccupied(double x, double y) {
        return getPieceOnBoard(x, y) != null;
    }
    public boolean isOccupied(Point point) {
        return isOccupied(point.x, point.y);
    }


    public boolean isOutOfBounds(double x, double y) {
        return x < 0  || x >= BOARD_HEIGHT.value || y < 0  || y >= BOARD_HEIGHT.value;
    }
    public boolean isOutOfBounds(Point point) {
        return isOutOfBounds(point.x, point.y);
    }


    private boolean isPositionOccupied(Circle sitbox) {

        for (PieceOnBoard pieceOnBoard: piecesOnBoard) {
            if (sitbox.intersectsOnMoreThanOnePoint(pieceOnBoard.sitbox)) return true;
        }

        return false;
    }

    private boolean isCoordinateWithinHitbox (PieceHitbox hitbox, Point coordinates) {
        return hitbox.getShape().isPointInsideShape(coordinates);
    }
    public Piece findFirstPiece(Class<? extends Piece> pieceType) {

        for (PieceOnBoard pieceOnBoard: piecesOnBoard) {

            Piece piece = pieceOnBoard.piece;

            if (piece.getClass() == pieceType) return piece;
        }
        return null;
    }


    @Override
    protected void removePieceAt(Point point) {
        piecesOnBoard.remove(getPieceOnBoard(point));

    }

    @Override
    public void removePieceAt(double x, double y) {
        removePieceAt(new Point(x, y));
    }

    public Point getLasersFirstPosition(LaserPiece laserPiece) {

        Orientation orientation = getOrientationOf(laserPiece);
        Circle sitbox = getSitboxOf(laserPiece);

        return sitbox.findPointOnCircumference(orientation);
    }


    public Piece getPiece(double x, double y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }
    public List<Piece> getPiecesOnBoard() {

        List<Piece> allPieces = new ArrayList<>();
        for (PieceOnBoard pieceOnBoard: piecesOnBoard) {
            allPieces.add(pieceOnBoard.piece);
        }
        return allPieces;
    }
    public Point getPositionOfPiece(Piece piece) {

        if (piece==null) {
            return null;
        }
        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {
            if (pieceOnBoard.piece == piece){
                return pieceOnBoard.coordinates;
            }
        }
        return null;

    }
    public Orientation getOrientationOf(Piece piece) {

        if (piece==null) {
            return null;
        }
        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {
            if (pieceOnBoard.piece == piece){
                return pieceOnBoard.getOrientation();
            }
        }
        return null;

    }
    public PieceHitbox getHitboxOf(Piece piece) {
        if (piece==null) {
            return null;
        }
        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {
            if (pieceOnBoard.piece == piece){
                return pieceOnBoard.hitbox;
            }
        }
        return null;
    }
    public Circle getSitboxOf(Piece piece){

        if (piece==null) {
            return null;
        }
        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {
            if (pieceOnBoard.piece == piece){
                return pieceOnBoard.sitbox;
            }
        }
        return null;
    }
    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }

    private PieceOnBoard getPieceOnBoard(double x, double y) {
        return getPieceOnBoard(new Point(x,y));
    }
    private PieceOnBoard getPieceOnBoard(Point coordinates) {

        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {

            boolean isCoordinatesEqual = (coordinates.equals(pieceOnBoard.coordinates));
            if ( isCoordinatesEqual) return pieceOnBoard;


            PieceHitbox hitbox = pieceOnBoard.hitbox;;
            if (isCoordinateWithinHitbox(hitbox, coordinates)) return pieceOnBoard;


        }
        return null;
    }



    public Orientation[] getOrientationsAfterPieceIsHit(Piece piece, LaserShot laserShot) {

        PieceHitbox hitbox=getHitboxOf(piece);
        Point hitPoint = laserShot.getCoordinates();

        if (hitbox.getShape() instanceof SegmentedShape) {

            LineSegment hitSegment = ((SegmentedShape) hitbox.getShape()).getClosestSegmentFromPoint(hitPoint);
            return piece.hitByLaser(SandboxMode,hitSegment.getType(),laserShot.getOrientation(), hitSegment.getOrientation());
        }

        return piece.hitByLaser(null,null,laserShot.getOrientation());
    }


    private static class PieceOnBoard {

        final Point coordinates;
        private Orientation orientation;
        final Piece piece;
        PieceHitbox hitbox;
        Circle sitbox;

        public PieceOnBoard(Piece piece, Orientation orientation, Point coordinates) {
            this.coordinates = coordinates;
            this.orientation = orientation;
            this.piece = piece;

            this.hitbox = new PieceHitbox(piece,coordinates, orientation);
            this.sitbox = new Circle(coordinates);

        }

        void rotatePiecesOnBoard(Orientation orientation) {
            this.orientation=new Orientation(orientation.degrees+this.orientation.degrees);
            hitbox.rotateHitbox(orientation);

        }

        public Orientation getOrientation() {
            return orientation;
        }




    }

}