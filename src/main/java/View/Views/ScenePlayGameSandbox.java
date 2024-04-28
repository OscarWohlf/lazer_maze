package View.Views;

import Main.Boards.SandboxBoard;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import Main.Pieces.classToPNGPiecesFactory;
import Main.Verifier.Laser;
import View.Controllers.LaserGameButtons;
import View.Controllers.ScenePlayGameController;
import View.Controllers.ScenePlayGameSandboxController;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class ScenePlayGameSandbox extends ScenePlayGame {

    private Scene scenePlayGameSandbox;
    private GraphicsContext gc;

    private ScenePlayGameController sandboxController;

    public ScenePlayGameSandbox(Stage primaryStage, ScenePlayGameController controller) {
        super(primaryStage, controller);
        System.out.println("Constructor ");
        System.out.println(this.controller);
        scenePlayGameSandbox = createScenePlayGameSandbox();
    }

    @Override
    protected HBox bottomPane() {
        return null;
    }


    private Scene createScenePlayGameSandbox() {
        scenePlayGameSandbox = createScenePlayGame();
        laserGameBoard = createSandboxBoard();
        BorderPane root = (BorderPane) scenePlayGameSandbox.getRoot();

        root.setCenter(laserGameBoard);
        root.setTop(topPane());
        root.setRight(rightPane());

        primaryStage.show();

        return scenePlayGameSandbox;
    }

    private StackPane createSandboxBoard() {
        int pieceSize = 92;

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
        stackPane.setPrefSize(650, 650);

        ImageView[] imageViews = new ImageView[3]; // Change the size according to your needs

        // Create images and image views, and set their properties
        for (int i = 0; i < imageViews.length; i++) {
            Image targetPieceImage = new Image("file:src/main/Resources/Pieces/TargetAndMirrorPiece.png");
            imageViews[i] = new ImageView(targetPieceImage);
            imageViews[i].setFitWidth(pieceSize);
            imageViews[i].setFitHeight(pieceSize);
            Piece piece = new TargetAndMirror(true, true);
            sandboxController.getBoard().placePiece(piece, -200+50*i, 200);
            System.out.println(piece + " placed at the board");

            imageViews[i].setTranslateX(-200 + 50*i); // Move 200 pixels to the left
            imageViews[i].setTranslateY(200); // Adjust vertical position based on index

            // sandboxController.handleImageDropOnCanvas(imageViews[i], canvas);
            sandboxController.rotatePiece(piece, imageViews[i]);
            sandboxController.movePieceOnDragAndDrop(imageViews[i]);
            stackPane.getChildren().add(imageViews[i]);
        }

        ImageView imageView = new ImageView(new Image("file:src/main/Resources/Pieces/LaserPiece.png"));
        imageView.setFitHeight(pieceSize);
        imageView.setFitWidth(pieceSize);
        Piece piece = new LaserPiece();
        sandboxController.getBoard().placePiece(piece, 300, 200);
        System.out.println(piece + " placed at");
        imageView.setTranslateX(300);
        imageView.setTranslateY(200);

        // sandboxController.handleImageDropOnCanvas(imageView, canvas);
        sandboxController.rotatePiece(piece, imageView);
        sandboxController.movePieceOnDragAndDrop(imageView);


        stackPane.getChildren().add(imageView);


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
