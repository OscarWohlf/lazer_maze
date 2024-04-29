package View.Controllers;

import Main.Boards.Board;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import Main.Point;
import View.Views.ScenePlayGameStandard;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import java.util.List;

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

    @Override
    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, int finalI) {

    }

    public void rotatePiece(Piece piece, ImageView imageView) {
        imageView.setOnScroll(scrollEvent -> {
            board.rotatePiece(piece, new Orientation(scrollEvent.getDeltaY() * 0.15));
            imageView.setRotate((imageView.getRotate() - scrollEvent.getDeltaY() * 0.15));
        });
    }

    public void movePieceOnDrag(Piece piece, ImageView imageView) {
        final double initX = board.getPositionOfPiece(piece).x;
        final double initY = board.getPositionOfPiece(piece).y;

        imageView.setOnMousePressed(event -> {
            // Record the initial position of the mouse click in scene coordinates relative to the piece
            initialX = event.getSceneX();
            initialY = event.getSceneY();

            // Record the initial translate coordinates of the piece
            initialX -= imageView.getTranslateX();
            initialY -= imageView.getTranslateY();
        });

        imageView.setOnMouseDragged(event -> {
            // Calculate the new translation based on the difference between current and initial mouse positions
            double offsetX = event.getSceneX() - initialX;
            double offsetY = event.getSceneY() - initialY;

            // Update the translate properties to move the ImageView
            imageView.setTranslateX(offsetX);
            imageView.setTranslateY(offsetY);
        });

        imageView.setOnMouseReleased(event -> {
            // Calculate the new position on the board and place the piece
            double newTranslateX = imageView.getTranslateX() + initX;
            double newTranslateY = imageView.getTranslateY() - initY;
            double adjustedY = newTranslateY * -1;
            //System.out.println(board.placePiece(piece, newTranslateX,  adjustedY));
            board.placePiece(piece, board.getOrientationOf(piece), newTranslateX, adjustedY);
            //System.out.println(imageView.getRotate());
        });
    }



    public GameModeResult shootLaser() {
        return gameEngine.checkLevel();
    }


    @Override
    public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece) {
        Orientation orientation = board.getOrientationOf(piece);
        imageView.setRotate((orientation.degrees - 90) % 360);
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
    public void setScenePlayGameStandard(ScenePlayGameStandard scenePlayGameStandard) {

    }


    @Override
    public void handleInventoryDragAndDrop(Rectangle square, GridPane root) {

    }


    @Override
    public void resetBoard(StackPane laserGameBoard) {

    }
}
