package Main.Boards;

import Main.MoveStatusCode;
import Main.Pieces.Piece;
import Main.Shapes.Circle;
import Main.Shapes.SegmentedShape;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import static Main.Constants.TOLERANCE;
import static Main.Shapes.SegmentedShape.createSquareFromLength;

public class BoardSandbox extends Board {

    private final double boardLength;
    private final ArrayList<PieceOnBoard> piecesOnBoard;
    private final SegmentedShape board;

    public BoardSandbox() {

        this.boardLength = 100;
        this.piecesOnBoard = new ArrayList<>();
        this.board = createSquareFromLength(100);
    }

    public MoveStatusCode rotatePiece(Piece piece, double orientation) {
        if (!piece.isRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point2D.Double point = positionOfPiece(piece);
        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        if (pieceOnBoard == null) return MoveStatusCode.PieceNotOnBoard;

        pieceOnBoard.rotatePiecesOnBoard(orientation);

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, double orientation, Point2D.Double coordinate) {

        if (!piece.isMovable()) return MoveStatusCode.TriedToMoveFixedPiece;

        boolean isOutOfBounds = isOutOfBounds(coordinate);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        boolean isPositionOccupied = isPositionOccupied(new Circle(coordinate));
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;


        piecesOnBoard.add(new PieceOnBoard(piece, orientation, coordinate));

        return MoveStatusCode.OK;
    }


    public MoveStatusCode placePiece(Piece piece, double orientation, double x, double y) {
        return placePiece(piece,orientation, new Point2D.Double(x,y));
    }

    @Override
    public boolean isOutOfBounds(int x, int y) {
        return false;
    }

    @Override
    public boolean isOutOfBounds(Point point) {
        return false;
    }

    @Override
    public boolean isOccupied(int x, int y) {
        return false;
    }

    @Override
    public boolean isOccupied(Point point) {
        return false;
    }

    public ArrayList<PieceOnBoard> getPiecesOnBoard() {
        return piecesOnBoard;
    }

    @Override
    public MoveStatusCode placePiece(Piece piece, double orientation, int x, int y) {
        return null;
    }

    @Override
    public MoveStatusCode rotatePiece(Piece piece, double orientation) {
        return null;
    }

    @Override
    public MoveStatusCode placePiece(Piece piece, int x, int y) {
        return null;
    }

    public boolean isOutOfBounds(double x, double y) {
        return x < 0  || x >= boardLength || y < 0  || y >= boardLength;
    }

    public boolean isOutOfBounds(Point2D.Double point) {
        return isOutOfBounds(point.x, point.y);
    }

    private boolean isPositionOccupied(Circle sitbox) {

        for (PieceOnBoard piece: piecesOnBoard) {

            boolean doesSitboxesIntersect = doesSitboxesIntersect(piece.sitbox,sitbox);
            if (doesSitboxesIntersect) return true;

        }
        return false;
    }

    private boolean doesSitboxesIntersect(Circle sitbox, Circle sitbox1) {
        return sitbox.intersects(sitbox1);
    }


    public Piece getPiece(double x, double y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }


    public double getOrientationOf(Piece piece) {
        Point2D.Double point = positionOfPiece(piece);
        return getPieceOnBoard(point).orientation;
    }

    public Hitbox getHitboxOf(Piece piece) {
        Point2D.Double point = positionOfPiece(piece);
        return getPieceOnBoard(point).hitbox;

    }

    public Circle getSitboxOf(Piece piece){
        Point2D.Double point = positionOfPiece(piece);
        return getPieceOnBoard(point).sitbox;
    }
    private PieceOnBoard getPieceOnBoard(double x, double y) {
        return getPieceOnBoard(new Point2D.Double(x,y));
    }

    private PieceOnBoard getPieceOnBoard(Point2D.Double coordinates) {

        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {
            boolean isCoordinatesEqual = (pieceOnBoard.coordinates.x-coordinates.x)<TOLERANCE.value && (pieceOnBoard.coordinates.y-coordinates.y)<TOLERANCE.value;
            if ( isCoordinatesEqual) return pieceOnBoard;
        }
        return null;
    }

    public Point2D.Double positionOfPiece(Piece piece) {

        for(PieceOnBoard pieceOnBoard:piecesOnBoard) {
            if (pieceOnBoard.piece == piece){
                return pieceOnBoard.coordinates;
            }
        }
        return null;

    }

    public Piece getPiece(Point2D.Double point) {
        return getPiece(point.x, point.y);
    }


    public Piece findFirstPiece(Class<? extends Piece> pieceType) {

        for (PieceOnBoard pieceOnBoard: piecesOnBoard) {

            Piece piece = pieceOnBoard.piece;

            if (piece.getClass() == pieceType) return piece;
        }

        return null;
    }

    @Override
    public void removePiece(int row, int col) {

    }

    @Override
    public Piece getPiece(int x, int y) {
        return null;
    }

    @Override
    public Piece getPiece(Point point) {
        return null;
    }


    public Point2D.Double closestIntersectionWithHitBox(Point2D.Double point, double orientation, Hitbox hitbox){

        Shape shape = hitbox.getShape();

        List<Point2D.Double> intersections = shape.findIntersections(orientation,point);
        return findPointsThatLieInSameDireciton(point,orientation,intersections).getFirst();


    }

    private  List<Point2D.Double> findPointsThatLieInSameDireciton(Point2D.Double startPoint, double angleInDegrees, List<Point2D.Double> points) {
        List<Point2D.Double> filteredPoints = new ArrayList<>();


        // Calculate direction vector
        double dx = Math.cos(Math.toRadians(angleInDegrees));
        double dy = Math.sin(Math.toRadians(angleInDegrees));

        Point2D.Double direction = new Point2D.Double(dx, dy);

        for (Point2D.Double point : points) {
            // Calculate the vector from startPoint to point
            double dxToPoint = point.getX() - startPoint.getX();
            double dyToPoint = point.getY() - startPoint.getY();

            // Calculate the dot product of the vector and the direction vector
            double dotProduct = dxToPoint * direction.getX() + dyToPoint * direction.getY();

            // If the dot product is positive, the point is in the same direction as the direction vector
            if (dotProduct > (TOLERANCE.value)) {
                filteredPoints.add(point);
            }
        }

        return filteredPoints;
    }




    private class PieceOnBoard {

        private Point2D.Double coordinates;
        private double orientation;
        private Piece piece;
        Hitbox hitbox;
        Circle sitbox;

        public PieceOnBoard(Piece piece, double orientation, Point2D.Double coordinates) {
            this.coordinates = coordinates;
            this.orientation = orientation;
            this.piece = piece;

            this.hitbox = piece.createHitBox(coordinates,orientation);
            this.sitbox = new Circle(coordinates);


        }

        private void rotatePiecesOnBoard(double orientation) {

            this.orientation=orientation;
            hitbox.rotateHitbox(orientation, coordinates);

        }

    }

}