package View.Controllers;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.util.Duration;

public class CustomBackGrounds {

    public static void createGoblinBackground(BorderPane root) {

        Image image = new Image("backgrounds/goblinLaserMaze.png");

        BackgroundImage bgImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);

        Region region1 = new Region();
        region1.setPrefSize(image.getWidth(), image.getHeight());
        region1.setBackground(new Background(bgImage));

        Region region2 = new Region();
        region2.setPrefSize(image.getWidth(), image.getHeight());
        region2.setBackground(new Background(bgImage));
        region2.setTranslateY(image.getHeight());

        root.getChildren().addAll(region1, region2);
        region1.toBack();
        region2.toBack();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(region1.translateYProperty(), 0, Interpolator.LINEAR),
                        new KeyValue(region2.translateYProperty(), image.getHeight(), Interpolator.LINEAR)
                ),
                new KeyFrame(Duration.seconds(15),
                        new KeyValue(region1.translateYProperty(), -image.getHeight(), Interpolator.LINEAR),
                        new KeyValue(region2.translateYProperty(), 0, Interpolator.LINEAR)
                )
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    public static void createPlayGameBackground(BorderPane root) {

        Image image = new Image("backgrounds/darkThemedIndie.png");

        BackgroundImage bgImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);

        Region region1 = new Region();
        region1.setPrefSize(image.getWidth(), image.getHeight());
        region1.setBackground(new Background(bgImage));

        Region region2 = new Region();
        region2.setPrefSize(image.getWidth(), image.getHeight());
        region2.setBackground(new Background(bgImage));
        region2.setTranslateY(image.getHeight());

        root.getChildren().addAll(region1, region2);
        region1.toBack();
        region2.toBack();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(region1.translateYProperty(), 0, Interpolator.LINEAR),
                        new KeyValue(region2.translateYProperty(), image.getHeight(), Interpolator.LINEAR)
                ),
                new KeyFrame(Duration.seconds(15),
                        new KeyValue(region1.translateYProperty(), -image.getHeight(), Interpolator.LINEAR),
                        new KeyValue(region2.translateYProperty(), 0, Interpolator.LINEAR)
                )
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }


}
