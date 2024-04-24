package View.Controllers;

import Main.*;
import Main.Level.Level;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import Main.Verifier.LaserFragment;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Polyline;
import javafx.scene.paint.Color;

import java.awt.*;
import java.util.*;
import java.util.List;

public class ScenePlayGameController {
    private GameEngine gameEngine;
    private Board board;
    private Piece dragPiece;
    private List<Pair<Double, Double>> laserPairs;
    private Map<Integer, List<Pair<Double, Double>>> laserFragments;
    private List<Piece> originalPiecesOnBoard;

    public ScenePlayGameController(Level level) {
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        board = level.getInitialBoard();
        gameEngine.setConfiguration(board);
        laserPairs = new ArrayList<>();
        laserFragments = new HashMap<>();
    }

    public List<Piece> getOriginalPiecesOnBoard() {
        return originalPiecesOnBoard;
    }

    public void setOriginalPiecesOnBoard(List<Piece> originalPiecesOnBoard) {
        this.originalPiecesOnBoard = originalPiecesOnBoard;
    }

    public void pieceDroppedOnSquare(DragEvent event, int finalRow, int finalCol, Rectangle square, GridPane root) {
        Dragboard db = event.getDragboard();
        boolean success = false;
        if (db.hasImage() && dragPiece != null) {
            Piece piece = board.getPiece(finalRow, 4-finalCol);
            if (piece == null) {
                Image image = db.getImage();
                ImageView imageView = new ImageView(image);
                imageView.setOnMouseClicked(event1 -> {
                    rotatePieceOnMouseClick(dragPiece, imageView);
                });

                 imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                 imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));
                 GridPane.setHalignment(imageView, HPos.CENTER);
                 GridPane.setValignment(imageView, VPos.CENTER);

                board.placePiece(dragPiece, finalRow, 4-finalCol);
                root.add(imageView, finalRow, finalCol);
                success = true;
            }
        }
        event.setDropCompleted(success);
        event.consume();
    }

    public List<Integer> getSortedFragmentKeys() {
        List<Integer> keys = new ArrayList<>(laserFragments.keySet());
        Collections.sort(keys); // Sort keys by time step
        return keys;
    }

    public List<Pair<Double, Double>> getTracePairsForFragment(int fragmentKey) {
        return laserFragments.getOrDefault(fragmentKey, new ArrayList<>());
    }

    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, int finalI) {
        Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
        ClipboardContent content = new ClipboardContent();
        content.putImage(imageView.getImage());
        db.setContent(content);
        dragPiece = gameEngine.getLevel().getInventory().get(finalI);
            imageView.setOnDragDone(event2 -> {
                if (event2.getTransferMode() == TransferMode.MOVE) {
                    imageView.setImage(null);
                }
            });
        event.consume();
    }


    public void resetBoard(GridPane laserGameBoard) {
        List<Piece> currentPiecesOnBoard = board.getPiecesOnBoard();
        List<Piece> piecesFromInventory = new ArrayList<>(currentPiecesOnBoard);
        piecesFromInventory.removeAll(getOriginalPiecesOnBoard());

        List<Node> imagesToRemove = new ArrayList<>();
        List<Point> piecesToRemove = new ArrayList<>();

        for (Node node : laserGameBoard.getChildren()) {
            if (node instanceof ImageView) {
                int row = GridPane.getRowIndex(node);
                int col = GridPane.getColumnIndex(node);
                Piece piece = board.getPiece(col, 4-row);
                if (piecesFromInventory.contains(piece)) {
                    piecesToRemove.add(new Point(col, row));
                    imagesToRemove.add(node);
                }
            }
        }

        laserGameBoard.getChildren().removeAll(imagesToRemove);

        for (Point position : piecesToRemove) {
            board.removePieceAt(position.x, 4-position.y);
        }
    }

    public void shootLaser(ActionEvent event) {
        GameModeResult result = gameEngine.checkLevel();
        processLaserTraces(result);
    }

    public void processLaserTraces(GameModeResult result) {
        for (LaserFragment fragment : result.laser.getFragments()) {
            int fragmentId = fragment.getDrawnAtTimeStep();
            List<Pair<Double, Double>> tracePairs = new ArrayList<>();

            System.out.println("Processing fragment with ID: " + fragmentId);

            List<Double> trace = fragment.getTrace();
            for (int i = 0; i < trace.size() - 1; i += 2) {
                Pair<Double, Double> pair = new Pair<>(trace.get(i), trace.get(i + 1)); // Create a pair
                tracePairs.add(pair);
                laserPairs.add(pair);
            }

            laserFragments.put(fragmentId, tracePairs);
            System.out.println(laserFragments);
        }
    }

    public void rotatePieceOnMouseClick(Piece piece, ImageView imageView) {
        if (piece != null && piece.isRotatable()) {
            board.rotatePiece(piece, Orientation.Rotate90DegreesAntiClockWise(board.getOrientationOf(piece)));
            imageView.setRotate((imageView.getRotate() + 90) % 360);
        }
    }

    public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece) {
        switch (board.getOrientationOf(piece)) {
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
        return board.getPiece(row, col) != null;
    }

    public boolean isTargetMustBeHit(TargetAndMirror piece) {
        boolean isTargetMustBeHit = piece.isTarget();
        return isTargetMustBeHit;
    }

    public boolean isATargetAndMirrorPiece(Piece piece) {
        return piece instanceof TargetAndMirror;
    }

    public Board getBoard() {
        return board;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

}