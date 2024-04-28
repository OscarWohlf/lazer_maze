package View.Views;

import Main.Boards.SandboxBoard;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import Main.Pieces.classToPNGPiecesFactory;
import Main.Point;
import Main.Verifier.Laser;
import View.Controllers.LaserGameButtons;
import View.Controllers.ScenePlayGameController;
import View.Controllers.ScenePlayGameSandboxController;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.SubScene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class ScenePlayGameSandbox extends ScenePlayGame {

    private Scene scenePlayGameSandbox;
    private GraphicsContext gc;

    private ScenePlayGameController sandboxController;

    public ScenePlayGameSandbox(Stage primaryStage, ScenePlayGameController controller) {
        super(primaryStage, controller);
        System.out.println(controller.getBoard());
        sandboxController = controller;
        scenePlayGameSandbox = createScenePlayGameSandbox();
    }

    @Override
    protected double gridXToPixels(double x) {
        return x;
    }

    @Override
    protected double gridYToPixels(double y) {
        return 600 - y;
    }

    @Override
    protected int getCanvasSizeX() {
        return 750;
    }

    @Override
    protected int getCanvasSizeY() {
        return 600;
    }


    private Scene createScenePlayGameSandbox() {
        scenePlayGameSandbox = createScenePlayGame();
        laserGameBoard = createSandboxBoard();
        BorderPane root = (BorderPane) scenePlayGameSandbox.getRoot();

        root.setCenter(laserGameBoard);
        root.setTop(topPane());
        root.setRight(rightPane());
        root.setBottom(bottomPane());

        primaryStage.show();

        return scenePlayGameSandbox;
    }

    private StackPane createSandboxBoard() {
        int pieceSize = 92;

        int actionsWidth = 250;
        int inventoryHeight = 200;
        int canvasWidth = width - actionsWidth;
        int canvasHeight = height - inventoryHeight;

        Canvas canvas = new Canvas(canvasWidth, canvasHeight);
        gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvasWidth, canvasHeight);

        laserGameBoard.getChildren().add(canvas);
        laserGameBoard.setAlignment(Pos.TOP_LEFT);
        laserGameBoard.setPrefSize(canvasWidth, canvasHeight);
        Pane pane = new Pane();
        pane.setPrefSize(canvasWidth, canvasHeight);
        laserGameBoard.getChildren().add(pane);

        for (Piece piece : controller.getBoard().getPiecesOnBoard()) {
            Point coord = controller.getBoard().getPositionOfPiece(piece);

            Image image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(pieceSize);
            imageView.setFitHeight(pieceSize);
            imageView.setLayoutX(coord.x - (double) pieceSize / 2 );
            imageView.setLayoutY(canvasHeight - coord.y - (double) pieceSize / 2);

            pane.getChildren().add(imageView);


            controller.movePieceOnDrag(piece, imageView);
            controller.matchPictureWithPieceOrientation(imageView, piece);
            controller.rotatePiece(piece, imageView);
        }

        setBorderForCanvas(canvas);

        return laserGameBoard;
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
