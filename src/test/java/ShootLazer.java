
import Main.Board;
import Main.Level;
import Main.MoveStatusCode;
import Main.Orientation;
import Main.Pieces.LazerPiece;
import Main.Pieces.MirrorPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetPiece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;




public class ShootLazer {

    Level level = new Level();

    Board board = new Board();
    @Given("an empty board")
    public void anEmptyBoard() {

    }

    @And("a LazerPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLazerPieceWithOrientationAndWithPositionXY(Orientation orientation, int x, int y) {
        Piece lazerpiece = new LazerPiece();
        board.placePiece(lazerpiece, x, y);
        board.rotatePiece(lazerpiece, orientation);

    }

    @And("a {string} with orientation = {string} and with position x = {int}, y = {int}")
    public void aWithOrientationAndWithPositionXY(Piece piece, Orientation orientation, int x, int y) {
        Piece mirrorPiece = new MirrorPiece();
        board.placePiece(mirrorPiece, x, y);
        board.rotatePiece(mirrorPiece, orientation);
    }

    @And("a TargetPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aTargetPieceWithOrientationAndWithPositionXY(Piece piece, int x, int y) {
        Piece targetPiece = new TargetPiece();
        board.placePiece(targetPiece, x, y);
    }

    @And("x = {int} TargetPieces to be hit")
    public void xTargetPiecesToBeHit(int piecesToBeHit) {
        level.getTargetPiecesToHit();
    }

    @When("Main.Pieces.Main.Pieces.LazerPiece is fired")
    public void lazerpieceIsFired() {
    }

    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, );
    }
}

