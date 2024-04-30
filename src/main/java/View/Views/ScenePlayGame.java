package View.Views;

import Main.Campaign.Campaign;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Pieces.*;
import Main.Verifier.Laser;
import Main.Verifier.LaserFragment;
import View.Controllers.*;
import View.UIConstants;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;

import java.util.List;
import java.util.Optional;


public abstract class ScenePlayGame {
    protected Stage primaryStage;
    protected Scene scene;
    protected StackPane board;
    protected ScenePlayGameController controller;
    protected Laser laser;
    protected Canvas laserCanvas;

    public ScenePlayGame(Stage primaryStage, ScenePlayGameController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        this.board = new StackPane();
        scene = createScene();
        controller.setOriginalPiecesOnBoard(controller.getConfiguration().getPiecesOnBoard());
    }

    protected Scene createScene() {
        BorderPane root = new BorderPane();

        scene = new Scene(root, UIConstants.viewWidth, UIConstants.viewHeight);
        primaryStage.setScene(scene);

        root.setOnMouseClicked(event -> removeLaser());

        root.setCenter(board);

        HBox cards = bottomPane();
        root.setBottom(cards);

        HBox info = topPane();
        root.setTop(info);

        VBox actions = rightPane();
        root.setRight(actions);

        root.setBackground(createBackground("backgrounds/nightMountains.png"));
        setBoardMaxSize();

        primaryStage.show();

        return scene;
    }

    protected void removeLaser() {
        if (laserCanvas != null) {
            board.getChildren().remove(laserCanvas);
        }
        laserCanvas = null;
    }

    protected void setBoardMaxSize() {
        board.setMaxHeight(400);
        board.setMaxWidth(400);
    }


    public void setBorderForRotatablePiece(ImageView imageView) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.BLUE);
        borderEffect.setWidth(30);
        borderEffect.setHeight(30);
        imageView.setEffect(borderEffect);
    }

    protected HBox topPane() {
        HBox hb = new HBox();

        Button returnButton = createReturnButton();
        returnButton.setMinWidth(70);

        Label levelLabel = createLevelInfo();
        Label targetsToBeHitLabel = createTargetsInfo();
        Label elapsedTimeLabel = createTimer();

        configureHb(hb, returnButton, levelLabel, targetsToBeHitLabel, elapsedTimeLabel);

        return hb;
    }

    private static void configureHb(HBox hb, Button returnButton, Label levelLabel, Label targetsToBeHitLabel, Label elapsedTimeLabel) {
        hb.setAlignment(Pos.CENTER);
        hb.getChildren().addAll(returnButton, levelLabel, targetsToBeHitLabel, elapsedTimeLabel);
        hb.setSpacing(30);
        hb.setPadding(new Insets(20, 20, 20, 20));
        Color originalColor = Color.LIGHTGRAY;
        double opacity = 0.5;
        Color colorWithOpacity = originalColor.deriveColor(0, 1, 1, opacity);
        hb.setBackground(new Background(new BackgroundFill(colorWithOpacity, new CornerRadii(10), new Insets(10, 10, 10, 10))));
    }

    protected InfoLabel createTargetsInfo() {
        int targetsToBeHitNum = controller.getGameEngine().getLevel().getTargetsToHit();
        String targetsString = "Targets to hit: " + targetsToBeHitNum;
        InfoLabel targetsToBeHitLabel = new InfoLabel(targetsString);
        targetsToBeHitLabel.setLabelFont(40);

        return targetsToBeHitLabel;
    }

    protected static InfoLabel createTimer() {
        long startTime = System.nanoTime();
        InfoLabel elapsedTimeLabel = new InfoLabel("", Color.BLACK, 190, 49);
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double elapsedTimeSeconds = (now - startTime) / 1000000000.0;
                elapsedTimeLabel.setText(String.format("%.2f seconds", elapsedTimeSeconds));
                if (elapsedTimeSeconds > 60) {
                    elapsedTimeLabel.setTextFill(Color.RED);
                }
            }
        };
        timer.start();


        return elapsedTimeLabel;
    }

    protected InfoLabel createLevelInfo() {
        int levelNum = controller.getGameEngine().getLevel().getId();
        String levelString = "LEVEL " + levelNum;
        InfoLabel levelLabel = new InfoLabel(levelString, Color.BLACK);
        levelLabel.setLabelFont(45);
        return levelLabel;
    }

    protected LaserGameButtons createReturnButton() {
        LaserGameButtons backButton = new LaserGameButtons();
        backButton.setOnAction(event -> {
            controller.resetBoard(board);
            LevelChoosePane sceneLevelChoose = new LevelChoosePane(primaryStage, new SceneLevelChooseController());
            primaryStage.getScene().setRoot(sceneLevelChoose);
        });
        return backButton;
    }

    protected HBox bottomPane() {
        HBox inventory = new HBox();
        double maxPieceHeight = 75.0;
        double maxPieceWidth = 75.0;

        for (Piece piece : controller.getGameEngine().getLevel().getInventory()) {
            addPieceToInventory(piece, maxPieceHeight, maxPieceWidth, inventory);
        }

        inventory.setAlignment(Pos.CENTER);
        BorderPane.setMargin(inventory, new Insets(10, 0, 10, 0));
        return inventory;
    }

    private void addPieceToInventory(Piece piece, double maxPieceHeight, double maxPieceWidth, HBox inventory) {
        Image pieceImage = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
        ImageView imageView = new ImageView(pieceImage);

        imageView.setFitHeight(maxPieceHeight);
        imageView.setFitWidth(maxPieceWidth);

        imageView.setOnDragDetected(event -> {
            controller.pieceMoveFromInventory(imageView, event, piece);
        });

        inventory.getChildren().add(imageView);
    }

    protected VBox rightPane() {
        VBox actions = new VBox();

        Button returnToInventory = createReturnToInventoryButton();

        Button shootLaser = createShootLaserButton();

        InfoLabel currentLivesLabel = createCurrentLivesLabel();

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(returnToInventory, shootLaser, currentLivesLabel);
        return actions;
    }

    protected InfoLabel createCurrentLivesLabel() {
        Campaign campaign = controller.getGameEngine().getCampaign();
        InfoLabel livesLabel = new InfoLabel("");
        if (campaign != null) {
            int currentLives = campaign.getLives();
            livesLabel = new InfoLabel("Lives: " + currentLives, Color.BLACK, 190, 49);
            livesLabel.setLabelFont(40);
            if (currentLives == 1) {
                livesLabel.setTextFill(Color.RED);
            }
            livesLabel.setBackGroundForLabel(190, 49);
            return livesLabel;
        } else {
            InfoLabel emptyLabel = new InfoLabel("");
            return emptyLabel;
        }
    }


    protected LaserGameButtons createShootLaserButton() {
        LaserGameButtons shootLaser = new LaserGameButtons("Shoot laser!");
        shootLaser.setOnAction(event -> {
            removeLaser();
            GameModeResult result = controller.shootLaser();
            laser = result.laser;
            // System.out.println(result.statusCode);
            // System.out.println(laser);
            drawLaserFragment();
            createCurrentLivesLabel();
            actionBasedOnGameModeResult(result.statusCode);
        });

        VBox.setMargin(shootLaser, new Insets(20));
        return shootLaser;
    }

    protected LaserGameButtons createReturnToInventoryButton() {
        LaserGameButtons returnToInventory = new LaserGameButtons("Return pieces!");
        returnToInventory.setButtonFont(28);
        returnToInventory.setOnAction(event -> {
            controller.resetBoard(board);

            HBox inventory = bottomPane();
            BorderPane root = (BorderPane) scene.getRoot();
            root.setBottom(inventory);
        });
        VBox.setMargin(returnToInventory, new Insets(20));
        return returnToInventory;
    }


    protected abstract double gridXToPixels(double x);

    protected abstract double gridYToPixels(double y);

    protected abstract int getCanvasSizeX();

    protected abstract int getCanvasSizeY();

    protected void drawLaserFragment() {
        laserCanvas = new Canvas(getCanvasSizeX(), getCanvasSizeY());
        laserCanvas.setOpacity(1);
        board.getChildren().addAll(laserCanvas);
        StackPane.setAlignment(laserCanvas, Pos.TOP_LEFT);
        var ctx = laserCanvas.getGraphicsContext2D();
        ctx.setStroke(Color.RED);
        ctx.setLineWidth(5);

        int step = 1;
        while (true) {
            boolean isLaserNotComplete = false;
            isLaserNotComplete = drawLaserForOneStep(step, ctx, isLaserNotComplete);
            if (!isLaserNotComplete) break;
            step++;
            primaryStage.show();
        }
    }

    private boolean drawLaserForOneStep(int step, GraphicsContext ctx, boolean drawnTo) {
        for (LaserFragment fragment : laser.getFragments()) {
            int stepStart = fragment.getDrawnAtTimeStep();
            List<Double> trace = fragment.getTrace();
            int index = (step - stepStart) * 2;
            double x0, y0, x1, y1;
            try {
                x0 = gridXToPixels(trace.get(index - 2));
                y0 = gridYToPixels(trace.get(index - 1));
                x1 = gridXToPixels(trace.get(index));
                y1 = gridYToPixels(trace.get(index + 1));
            } catch (IndexOutOfBoundsException e) {
                continue;
            }
            ctx.strokeLine(x0, (y0), (x1), (y1));
            drawnTo = true;
        }
        return drawnTo;
    }


    protected void actionBasedOnGameModeResult(GameModeStatusCode gameModeStatusCode) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        Alert alertRandom = new Alert(Alert.AlertType.CONFIRMATION);
        System.out.println(gameModeStatusCode);
        switch (gameModeStatusCode) {
            case CampaignModeFailed -> createCampaignModeFailedAlert(alert);
            case RandomLevelFailed -> createRandomLevelFailedAlert(alertRandom);
            case SpecificLevelFailed -> createSpecificLevelFailedAlert(alert, alertRandom);
            case RandomLevelCompleted -> createRandomLevelCompletedAlert(alert);
            case SpecificLevelCompleted -> createSpecificLevelCompletedAlert(alert);
            case CampaignLevelSolved -> createCampaignLevelSolvedAlert(alert);
            case CampaignLevelFailed -> createCampaignLevelFailedAlert(alert);
            case CampaignModeCompleted -> createCampaignModeCompletedAlert(alert);

            case SandboxLevelCompleted -> createSandboxLevelSolved(alert);
            case SandboxLevelFailed -> createSandboxLevelFailed(alert);
            default -> createEasterEggAlert(alert);
        }
    }

    private void createSandboxLevelFailed(Alert alert) {

    }

    private void createSandboxLevelSolved(Alert alert) {
        alert.setTitle("Level Solved");
        alert.setHeaderText("Specific Sandbox Level Solved, you can be proud!");
        alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
        alert.showAndWait();
        this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
    }

    private static void createEasterEggAlert(Alert alert) {
        alert.setTitle("You found an easter egg!");
        alert.setHeaderText("Easter Egg!");
        alert.setContentText("Congratulations! You found an easter egg!!!");
        alert.showAndWait();
    }

    private void createCampaignModeCompletedAlert(Alert alert) {
        alert.setTitle("Campaign Completed!");
        alert.setHeaderText("Campaign Completed!");
        alert.setContentText("Congratulations! You have solved the campaign. Click OK to return to the level menu.");
        alert.showAndWait();
        this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
    }

    private void createCampaignLevelFailedAlert(Alert alert) {
        alert.setTitle("Level Failed");
        alert.setHeaderText("Campaign Level Failed");
        alert.setContentText("You have the wrong solution, and therefore lost a life. Try Again!");
        alert.showAndWait();
        controller.resetBoard(board);
        this.primaryStage.setScene(new StandardUIBoard(primaryStage, new StandardUIBoardController(controller.getGameEngine())).getScene());
    }

    private void createCampaignLevelSolvedAlert(Alert alert) {
        alert.setTitle("Level Solved");
        alert.setHeaderText("Campaign Level Solved");
        alert.setContentText("Congratulations! You have solved the level. Click OK to go to the next level.");
        alert.showAndWait();
        this.primaryStage.setScene(new StandardUIBoard(primaryStage, new StandardUIBoardController(controller.getGameEngine())).getScene());
    }

    private void createSpecificLevelCompletedAlert(Alert alert) {
        alert.setTitle("Level Solved");
        alert.setHeaderText("Specific Level Solved");
        alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
        alert.showAndWait();
        this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
    }

    private void createRandomLevelCompletedAlert(Alert alert) {
        alert.setTitle("Level Solved");
        alert.setHeaderText("Random Level Solved");
        alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
        alert.showAndWait();
        this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
    }

    private void createSpecificLevelFailedAlert(Alert alert, Alert alertRandom) {
        alert.setTitle("Game Over");
        alert.setHeaderText("Specific Level Failed");
        alert.setContentText("You have lost the game. Click OK to return to the main menu or CANCEL to retry.");

        Optional<ButtonType> result = alertRandom.showAndWait();
        ButtonType button = result.orElse(ButtonType.CLOSE);

        if (button == ButtonType.OK) {
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        } else {
            controller.resetBoard(board);
            this.primaryStage.setScene(new StandardUIBoard(primaryStage, new StandardUIBoardController(controller.getGameEngine())).getScene());
        }
    }

    private void createRandomLevelFailedAlert(Alert alertRandom) {
        alertRandom.setTitle("Game Over");
        alertRandom.setHeaderText("Random Level Failed");
        alertRandom.setContentText("You have lost the game. Click OK to return to the main menu or CANCEL to retry.");

        Optional<ButtonType> result = alertRandom.showAndWait();
        ButtonType button = result.orElse(ButtonType.CLOSE);

        if (button == ButtonType.OK) {
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        } else {
            controller.resetBoard(board);
            this.primaryStage.setScene(new StandardUIBoard(primaryStage, new StandardUIBoardController(controller.getGameEngine())).getScene());
        }
    }

    private void createCampaignModeFailedAlert(Alert alert) {
        alert.setTitle("Game Over");
        alert.setHeaderText("Campaign Mode Failed");
        alert.setContentText("You have lost the game. Click OK to return to the main menu.");
        alert.showAndWait();
        this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
    }


    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }

    private Background createBackground(String imageUrl) {
        Image image = new Image(imageUrl);

        // Set the cover parameter to true
        BackgroundSize bSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);

        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, bSize);
        return new Background(backgroundImage);
    }
}
