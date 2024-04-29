package View.Controllers;

import Main.Boards.Board;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Level.Level;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import View.Views.StandardUIBoard;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import java.util.List;


abstract public class ScenePlayGameController {

    protected GameEngine gameEngine;
    protected Board configuration;
    protected Piece dragPiece;
    protected Level level;
    protected List<Piece> originalPiecesOnBoard;
    
    public ScenePlayGameController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        System.out.println("Controlller");
        System.out.println(gameEngine);
        this.level = gameEngine.getLevel();
        configuration = level.getInitialBoard();
        gameEngine.setConfiguration(configuration);
    }

    
    abstract public List<Piece> getOriginalPiecesOnBoard();

    abstract public void setOriginalPiecesOnBoard(List<Piece> originalPiecesOnBoard);

    abstract public void handleInventoryDragAndDrop(Rectangle square, GridPane root);



    abstract public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, Piece finalI);

    abstract public void resetBoard(StackPane laserGameBoard);
    
    abstract public GameModeResult shootLaser();


    abstract public void rotatePiece(Piece piece, ImageView imageView);


    abstract public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece);


    abstract public boolean isThereAPieceAt(int row, int col);

    abstract public boolean isTargetMustBeHit(TargetAndMirror piece);

    abstract public boolean isATargetAndMirrorPiece(Piece piece);

    abstract public Board getConfiguration();

    abstract public GameEngine getGameEngine();


    abstract public void movePieceOnDrag(Piece piece, ImageView imageView);

    abstract public void setScenePlayGameStandard(StandardUIBoard standardUIBoard);

}