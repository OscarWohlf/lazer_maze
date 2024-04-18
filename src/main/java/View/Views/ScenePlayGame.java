package View.Views;

import Main.LaserFragment;
import Main.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.classToPNGPiecesFactory;
import View.Controllers.PlayGameController;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.AnimationTimer;
import java.util.ArrayList;
import java.util.List;

import java.awt.*;

public class ScenePlayGame {
    private final Stage primaryStage;
    private Scene scenePlayGame;
    private Image image;
    private GridPane laserGameBoard;
    private final PlayGameController controller;
    private Circle laserFragmentCircle;
    private LaserFragment currentLaserFragment;


    public ScenePlayGame(Stage primaryStage, PlayGameController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        scenePlayGame = createScenePlayGame();
        // TODO: updateCenterPane();
        updateBoard();
    }

    private Scene createScenePlayGame() {
        if (scenePlayGame != null) {
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.getChildren().clear();
        } else {
            scenePlayGame = new Scene(new BorderPane(), 800, 700);
            primaryStage.setScene(scenePlayGame);
        }

        BorderPane root = (BorderPane) scenePlayGame.getRoot();
        laserGameBoard = createCenterPane();
        HBox cards = bottomPane();
        HBox info = topPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);

        configureSizeOfWindow();
        applyCSSStyling(cards);

        primaryStage.show();

        return scenePlayGame;
    }

    private void applyCSSStyling(HBox cards) {
        laserGameBoard.setStyle("-fx-background-color: #333;");
        cards.setStyle("-fx-spacing: 10;");
    }

    private void configureSizeOfWindow() {
        laserGameBoard.setMaxHeight(400);
        laserGameBoard.setMaxWidth(400);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(700);
    }


    private void updateBoard() {
        int inventoryHeight = 200;
        double maxWidth = primaryStage.getWidth();
        double maxHeight = primaryStage.getHeight() - inventoryHeight;
        double tileSize = Math.min(maxWidth / 5, maxHeight / 5);

        for (Node node : laserGameBoard.getChildren()) {
            if (node instanceof Rectangle) {
                Rectangle square = (Rectangle) node;
                square.setWidth(tileSize);
                square.setHeight(tileSize);
            }
        }
    }

//TODO:
//    public GridPane updateCenterPane() {
//        return root;
//    }

    public GridPane createCenterPane() {
        GridPane root = new GridPane();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int j = 0;  j < size; j++) {
                int col = size - 1 - j;
                Rectangle square = new Rectangle();
                Color color = Color.WHITE;
                square.setFill(color);
                square.setStroke(Color.LIGHTGRAY);
                square.setStrokeWidth(4);
                square.setEffect(new DropShadow(10, Color.BLACK));
                root.add(square, row, 4-col);
                squares[row][col] = square;

                int finalRow = row;
                int finalCol = col;

                square.setOnDragDropped(event -> {
                    controller.pieceDroppedOnSquare(event, finalRow, finalCol, square, root);
                    if (event.isDropCompleted()) {
                        controller.removePiece(finalRow, finalCol, root);
                    }
                });


                square.setOnDragOver(event -> {
                    if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                        event.acceptTransferModes(TransferMode.MOVE);
                    }
                    event.consume();
                });

                if (controller.isThereAPieceAt(row, col)) {
                    Piece piece = controller.getBoard().getPiece(row, col);
                    image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    ImageView imageView = new ImageView(image);
                    if (piece.isRotatable()) {
                        controller.setBorderForRotatablePiece(imageView);
                    }

                    imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                    imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));

                    imageView.setOnMouseClicked(event -> {
                        controller.rotatePieceOnMouseClick(piece, imageView);
                    });

                    imageView.setOnDragDetected(event -> {
                            Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
                            ClipboardContent content = new ClipboardContent();
                            content.putImage(imageView.getImage());
                            db.setContent(content);
                            event.consume();
                    });


                    root.add(imageView, row, size - 1 - col);
                    GridPane.setHalignment(imageView, HPos.CENTER);
                    GridPane.setValignment(imageView, VPos.CENTER);
                }
            }
        }
        return root;
    }




    public HBox topPane() {
        HBox root = new HBox();

        Point startingLaserPosition = new Point(0, 0); //TODO: Get laser position
        List<LaserFragment> initialLaserFragmentChildren = new ArrayList<>();
        initialLaserFragmentChildren.add(new LaserFragment(new Point(0, 0), new ArrayList<>())); // dummy child
        currentLaserFragment = new LaserFragment(startingLaserPosition, initialLaserFragmentChildren);

        Button backButton = new Button("Back");
        Button laserShootButton = new Button("Shoot laser");
        backButton.setOnAction(event -> {
            SceneLevelChoose sceneLevelChoose = new SceneLevelChoose(primaryStage);
            primaryStage.setScene(sceneLevelChoose.getLevelScene());
        });

        laserShootButton.setOnAction(event -> {
            drawLaserFragments(new LaserFragment(currentLaserFragment.getPosition(), currentLaserFragment /* set parent to itself */, currentLaserFragment.getChildren()));
            moveNextLaserFragment();
            System.out.println(currentLaserFragment.getPosition());
        });

        HBox.setMargin(backButton, new Insets(20));
        HBox.setMargin(laserShootButton, new Insets(20));

        int levelNum = controller.getGameEngine().getLevelNumber();
        String levelString = "Level " + levelNum;
        Label levelLabel = new Label(levelString);
        levelLabel.setStyle("-fx-font-size: 22px");
        HBox.setMargin(levelLabel, new Insets(20));

        long startTime = System.nanoTime();
        Label elapsedTimeLabel = new Label();
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double elapsedTimeSeconds = (now - startTime) / 1000000000.0;
                elapsedTimeLabel.setText(String.format("%.2f seconds", elapsedTimeSeconds));
            }

        };
        timer.start();
        HBox.setMargin(elapsedTimeLabel, new Insets(20));

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(backButton, laserShootButton, levelLabel, elapsedTimeLabel);
        return root;
    }

    private void moveNextLaserFragment() {
        if (!currentLaserFragment.getChildren().isEmpty()) {
            currentLaserFragment = currentLaserFragment.getChildren().getFirst();
        } else {
            System.out.println("End of laser beam"); //TODO: Figure something out for this
        }
    }

    public HBox bottomPane() {
        HBox root = new HBox();
        double maxHeight = 75.0;
        double maxWidth = 75.0;

        for (int i = 0; i < controller.getGameEngine().getLevel().getInventory().size(); i++) {
            Piece piece = controller.getGameEngine().getLevel().getInventory().get(i);
            ImageView imageView = new ImageView(classToPNGPiecesFactory.pieceClassToPNG(piece.getClass()));
            imageView.setFitHeight(maxHeight);
            imageView.setFitWidth(maxWidth);
            int finalI = i;
            imageView.setOnDragDetected(event -> {
                controller.pieceMoveFromInventory(imageView, event, finalI);
            });
            root.getChildren().add(imageView);
        }
        root.setAlignment(Pos.CENTER);
        return root;
    }

    private void drawLaserFragments(LaserFragment fragment) {
        for (LaserFragment child : fragment.getChildren()) {
            drawSingleLaserFragment(child.getPosition().x, child.getPosition().y);
            drawLaserFragments(child);
        }
    }

    private void drawSingleLaserFragment(int row, int col) {
        Image laserImage = new Image("/arrow.png");
        ImageView laserImageView = new ImageView(laserImage);
        laserImageView.setFitWidth(100);
        laserImageView.setFitHeight(100);

        laserGameBoard.add(laserImageView, row, col);
    }

    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}

