package View.Controllers;

import Main.Boards.Board;
import Main.Boards.SandboxBoard;
import Main.Boards.StandardBoard;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Level.Level;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import View.Views.ScenePlayGameSandbox;
import View.Views.ScenePlayGameStandard;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import java.util.List;

import static Main.Orientations.OrientationENUM.orientationToOrientationENUM;

public class ScenePlayGameSandboxController extends ScenePlayGameController {


    double initialX;
    double initialY;

    public ScenePlayGameSandboxController(GameEngine gameEngine) {
        super(gameEngine);
    }

    @Override
    public List<Piece> getOriginalPiecesOnBoard() {
        return super.originalPiecesOnBoard;
    }

    @Override
    public void setOriginalPiecesOnBoard(List<Piece> originalPiecesOnBoard) {
        this.originalPiecesOnBoard = originalPiecesOnBoard;
    }


    public void handleImageDropOnCanvas(ImageView imageView, Canvas canvas) {
        imageView.setOnDragDetected(event -> {
            imageView.startFullDrag();
        });

        canvas.setOnDragOver(event -> {
            event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            event.consume();
        });
    }

    public void rotatePiece(Piece piece, ImageView imageView) {
        imageView.setOnScroll(scrollEvent -> {
            board.rotatePiece(piece, new Orientation(scrollEvent.getDeltaY() * 0.2));
            imageView.setRotate(imageView.getRotate() + scrollEvent.getDeltaY() * 0.2);

            // System.out.println("This is piece = " + board.getOrientationOf(piece).degrees);
            // System.out.println(imageView.getRotate() % 360);
        });

    }

    public void movePieceOnDrag(Piece piece, ImageView imageView) {
        imageView.setOnMousePressed(event -> {
            // Record the initial position of the mouse click in scene coordinates
            initialX = event.getSceneX();
            initialY = event.getSceneY();

            System.out.println("Piece = " + board.getPositionOfPiece(piece).x + " " + board.getPositionOfPiece(piece).y);
            //System.out.println(initialX + ", " + initialY);
        });

        imageView.setOnMouseDragged(event -> {
            // Calculate the offset from the initial position
            double offsetX = event.getSceneX() - initialX;
            double offsetY = event.getSceneY() - initialY;

            // Update the initial position for the next drag event
            initialX = event.getSceneX();
            initialY = event.getSceneY();

            // Update the translate properties to move the ImageView
            double newTranslateX = imageView.getTranslateX() + offsetX;
            double newTranslateY = imageView.getTranslateY() + offsetY;

            // Ensure the ImageView does not move beyond the canvas boundaries
            if (newTranslateX >= -10 && newTranslateX <= 650) {
                imageView.setTranslateX(newTranslateX);
            }
            if (newTranslateY >= -80 && newTranslateY <= 570) {
                imageView.setTranslateY(newTranslateY);
            }

            // Update the position of the piece on the board
            board.placePiece(piece, newTranslateX, newTranslateY);
            System.out.println("x = " + newTranslateX + "y = " + newTranslateY);
            System.out.println(board.getPiece(newTranslateX, newTranslateY));
            System.out.println(board.getPiecesOnBoard());
        });

        imageView.setOnMouseReleased(event -> {
            imageView.setX(event.getX());
            imageView.setY(event.getY());

            System.out.println(board.getPiece(imageView.getTranslateX(), imageView.getTranslateY()));
            System.out.println("Position of piece moved to x: "  + imageView.getTranslateX() + " y: " + imageView.getTranslateY());
        });
    }

    @Override
    public void setScenePlayGameStandard(ScenePlayGameStandard scenePlayGameStandard) {

    }


    public GameModeResult shootLaser() {
        return gameEngine.checkLevel();
    }


    @Override
    public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece) {
        Orientation orientation = board.getOrientationOf(piece);
        imageView.setRotate(imageView.getRotate() + orientation.degrees % 360);
    }

    @Override
    public boolean isThereAPieceAt(int row, int col) {
        return false;
    }


    public boolean isThereAPieceAt(double x, double y) {
        return board.getPiece(x, y) != null;
    }


    @Override
    public boolean isTargetMustBeHit(TargetAndMirror piece) {
        boolean isTargetMustBeHit = piece.getIsTarget();
        return isTargetMustBeHit;
    }

    public boolean isATargetAndMirrorPiece(Piece piece) {
        return piece instanceof TargetAndMirror;
    }

    @Override
    public Board getBoard() {
        return board;
    }

    @Override
    public GameEngine getGameEngine() {
        return gameEngine;
    }




    @Override
    public void handleInventoryDragAndDrop(Rectangle square, GridPane root) {

    }

    @Override
    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, int finalI) {

    }

    @Override
    public void resetBoard(StackPane laserGameBoard) {

    }
}
