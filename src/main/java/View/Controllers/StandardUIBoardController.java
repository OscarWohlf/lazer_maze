package View.Controllers;

import Main.Boards.*;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Orientations.*;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import View.Views.StandardUIBoard;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import Main.Point;

import java.util.ArrayList;
import java.util.List;

import static Main.Orientations.OrientationENUM.orientationToOrientationENUM;


public class StandardUIBoardController extends ScenePlayGameController {

    private StandardUIBoard standardUIBoard;

    public StandardUIBoardController(GameEngine gameEngine) {
        super(gameEngine);
    }

    public void setScenePlayGameStandard(StandardUIBoard standardUIBoard) {
        this.standardUIBoard = standardUIBoard;
    }

    public List<Piece> getOriginalPiecesOnBoard() {
        return originalPiecesOnBoard;
    }

    public void setOriginalPiecesOnBoard(List<Piece> originalPiecesOnBoard) {
        this.originalPiecesOnBoard = originalPiecesOnBoard;
    }

    public void handleInventoryDragAndDrop(Rectangle square, GridPane root) {
        square.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasImage() && dragPiece != null) {
                int finalRow = GridPane.getRowIndex(square);
                int finalCol = GridPane.getColumnIndex(square);
                Piece piece = configuration.getPiece(finalCol, 4 - finalRow);
                if (piece == null) {
                    Piece pieceToPlace = dragPiece;
                    Image image = db.getImage();
                    ImageView imageView = new ImageView(image);
                    imageView.setOnMouseClicked(event1 -> {
                        rotatePiece(pieceToPlace, imageView);
                    });

                    standardUIBoard.setBorderForRotatablePiece(imageView);
                    standardUIBoard.alignImageView(imageView);
                    standardUIBoard.fitImagesToSquares(square, imageView);

                    configuration.placePiece(pieceToPlace, finalCol, 4 - finalRow);

                    root.add(imageView, finalCol, finalRow);
                    success = true;
                }
            }
            event.setDropCompleted(success);
            event.consume();
        });

        square.setOnDragOver(event -> {
            if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });
    }


    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, Piece piece) {
        Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
        ClipboardContent content = new ClipboardContent();
        content.putImage(imageView.getImage());
        db.setContent(content);
        dragPiece = piece;
        imageView.setOnDragDone(event1 -> {
            if (event1.getTransferMode() == TransferMode.MOVE) {
                imageView.setImage(null);
            }
        });
        event.consume();
    }


    public void resetBoard(StackPane board) {
        List<Piece> piecesFromInventory = this.configuration.getPiecesOnBoard();
        piecesFromInventory.removeAll(getOriginalPiecesOnBoard());

        List<Node> imagesToRemove = new ArrayList<>();
        List<Point> piecesToRemove = new ArrayList<>();

        GridPane pane = null;
        for (Node node1 : board.getChildren()) {
            if (node1 instanceof GridPane gridPane) {
                for (Node node : gridPane.getChildren()) {
                    if (node instanceof ImageView) {
                        int row = GridPane.getRowIndex(node);
                        int col = GridPane.getColumnIndex(node);
                        Piece piece = this.configuration.getPiece(col, 4 - row);
                        if (piecesFromInventory.contains(piece)) {
                            piecesToRemove.add(new Point(col, row));
                            imagesToRemove.add(node);
                        }
                    }
                }
            }
        }

        pane.getChildren().removeAll(imagesToRemove);

        for (Point position : piecesToRemove) {
            configuration.removePieceAt(position.x, 4 - position.y);
        }
    }


    public GameModeResult shootLaser() {
        return gameEngine.checkLevel();
    }


    public void rotatePiece(Piece piece, ImageView imageView) {
    if (piece != null && piece.getIsRotatable()) {
        configuration.rotatePiece(piece, Orientation.Rotate90DegreesAntiClockWise(configuration.getOrientationOf(piece)));
        imageView.setRotate((imageView.getRotate() - 90) % 360);
        }
    }


    public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece) {

        Orientation orientation = configuration.getOrientationOf(piece);

        switch (orientationToOrientationENUM(orientation)) {
            case LEFT:
                imageView.setRotate((imageView.getRotate() + 90) % 360);
                break;
            case UP:
                imageView.setRotate((imageView.getRotate() + 180) % 360);
                break;
            case RIGHT:
                imageView.setRotate((imageView.getRotate() - 90) % 360);
                break;
            default:
                imageView.setRotate(imageView.getRotate());
                break;
        }
    }


    public boolean isThereAPieceAt(int row, int col) {
        return configuration.getPiece(row, col) != null;
    }

    public boolean isTargetMustBeHit(TargetAndMirror piece) {
        boolean isTargetMustBeHit = piece.getIsTarget();
        return isTargetMustBeHit;
    }

    public boolean isATargetAndMirrorPiece(Piece piece) {
        return piece instanceof TargetAndMirror;
    }

    public Board getConfiguration() {
        return configuration;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    @Override
    public void movePieceOnDrag(Piece piece, ImageView imageView) {

    }
}