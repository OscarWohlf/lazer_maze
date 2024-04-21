package Main.Level;

import Main.Boards.BoardStandard;
import Main.Difficulty;
import Main.Pieces.Piece;
import java.util.List;

public class Level {

    private BoardStandard initialBoard;
    private BoardStandard solutionBoard;
    private List<Piece> inventory;
    private final Difficulty difficulty;
    private int targetsToHit;


    public Level(BoardStandard initialBoard, BoardStandard solutionBoard, List<Piece> inventory, int targetsToHit, Difficulty difficulty) {
        this.initialBoard = initialBoard;
        this.solutionBoard = solutionBoard;
        this.inventory = inventory;
        this.difficulty = difficulty;
        this.targetsToHit = targetsToHit;
    }

    public BoardStandard getInitialBoard() {
        return initialBoard;
    }
    public void setInitialBoard(BoardStandard initBoard) {
        this.initialBoard = initBoard;
    }

    public BoardStandard getSolutionBoard() {
        return solutionBoard;
    }
    public void setSolutionBoard(BoardStandard solutionBoard) {
        this.solutionBoard = solutionBoard;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public void addPieceToInventory(Piece piece) {
        inventory.add(piece);
    }

    public int getTargetsToHit() {
        return targetsToHit;
    }

    public void setTargetsToHit(int TargetAndMirrorsToHit) {
        this.targetsToHit = TargetAndMirrorsToHit;
    }


    public Difficulty getDifficulty() {
        return difficulty;
    }
}
