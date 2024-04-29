package View.Views;

import Main.Pieces.Piece;
import Main.Pieces.classToPNGPiecesFactory;
import Main.Point;
import View.Controllers.InfoLabel;
import View.Controllers.LaserGameButtons;
import View.Controllers.ScenePlayGameController;
import View.Controllers.ScenePlayGameSandboxController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
        return 650;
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

        primaryStage.show();

        return scenePlayGameSandbox;
    }

    @Override
    protected HBox bottomPane() {
        return null;
    }

    @Override
    protected VBox rightPane() {
        VBox actions = new VBox();

        Button resetBoard = resetBoard();

        Button shootLaser = getShootLaser();

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(resetBoard, shootLaser);
        return actions;
    }

    private LaserGameButtons resetBoard() {
        LaserGameButtons resetBoardButton = new LaserGameButtons("Reset board");
        resetBoardButton.setOnAction(event -> {

            var con = new ScenePlayGameSandboxController(controller.getGameEngine());
            ScenePlayGameSandbox scenePlayGameSandbox = new ScenePlayGameSandbox(primaryStage,con );
            primaryStage.setScene(scenePlayGameSandbox.getScenePlayGame());

        });

        return resetBoardButton;
    }


    private StackPane createSandboxBoard() {
        final int pieceSize = 100;

        int canvasWidth = getCanvasSizeX();
        int canvasHeight = getCanvasSizeY();

        Canvas canvas = new Canvas(canvasWidth, canvasHeight);
        gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvasWidth, canvasHeight);

        laserGameBoard.getChildren().add(canvas);
        laserGameBoard.setAlignment(Pos.BOTTOM_LEFT);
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

            pane.setOnMouseClicked(event -> {
                System.out.println(event.getX());
                System.out.println(getCanvasSizeY() - event.getY());
            });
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
