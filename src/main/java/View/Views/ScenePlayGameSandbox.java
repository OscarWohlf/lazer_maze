package View.Views;

import Main.Level.Level;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import Main.Pieces.classToPNGPiecesFactory;
import View.Controllers.ScenePlayGameSandboxController;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


public class ScenePlayGameSandbox extends ScenePlayGame {

    private Scene scenePlayGameSandbox;
    private Canvas canvas;
    private GraphicsContext gc;

    private ScenePlayGameSandboxController sandboxController;

    public ScenePlayGameSandbox(Stage primaryStage, ScenePlayGameSandboxController controller, GameState gameState) {
        super(primaryStage, controller, gameState);
        this.sandboxController = controller;
        scenePlayGameSandbox = createScenePlayGameSandbox();

    }

    @Override
    protected HBox bottomPane() {
        return null;
    }


    private Scene createScenePlayGameSandbox() {
        scenePlayGameSandbox = createScenePlayGame();
        laserGameSandbox = createSandboxBoard();
        BorderPane root = (BorderPane) scenePlayGameSandbox.getRoot();

        root.setCenter(laserGameSandbox);
        root.setTop(topPane());
        root.setRight(rightPane());
        root.setBottom(bottomPane());

        primaryStage.show();

        return scenePlayGameSandbox;
    }

    private StackPane createSandboxBoard() {
        // make user choose how big they want the pieces :OOO
        int pieceSize = 94 ;

        int actionsWidth = 200;
        int inventoryHeight = 200;
        int canvasWidth = width - actionsWidth;
        int canvasHeight = height - inventoryHeight;

        Canvas canvas = new Canvas(canvasWidth, canvasHeight);
        gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.LIGHTGRAY);
        gc.fillRect(50, 0, canvasWidth, canvasHeight);

        StackPane stackPane = new StackPane();
        stackPane.getChildren().add(canvas);

        ImageView[] imageViews = new ImageView[3]; // Change the size according to your needs

        for (int i = 0; i < imageViews.length; i++) {
            Image targetPieceImage = new Image("file:src/main/Resources/Pieces/TargetAndMirrorPiece.png");
            imageViews[i] = new ImageView(targetPieceImage);
            imageViews[i].setFitWidth(pieceSize);
            imageViews[i].setFitHeight(pieceSize);
            imageViews[i].setTranslateX(-200 + 100*i);
            imageViews[i].setTranslateY(200); //
            // Apply event handlers to each image view
            sandboxController.handleImageDropOnCanvas(imageViews[i], canvas);
            sandboxController.rotatePieceOnMouseScroll(imageViews[i]);
            sandboxController.movePieceOnDragAndDrop(imageViews[i]);
            stackPane.getChildren().add(imageViews[i]);
        }


        setBorderForCanvas(canvas);
        return stackPane;
    }


    public void setBorderForCanvas(Canvas canvas) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.BLACK);
        borderEffect.setWidth(30);
        borderEffect.setHeight(30);
        canvas.setEffect(borderEffect);
    }



    public Scene getScenePlayGameSandbox() {
        return scenePlayGameSandbox;
    }
}
