package MainStepsforSandbox;


import Main.Boards.SandboxBoard;
import Main.MoveStatusCode;
import Main.MoveStatusCodeFactory;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Point;
import Main.Verifier.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static Main.Settings.getSettings;
import static Main.Verifier.VerificationStatusCodeFactory.stringToLaserStatusCode;
import static java.lang.Double.parseDouble;
import static org.junit.jupiter.api.Assertions.*;

public class ShootLaserSandbox {

        SandboxBoard configuration;
        BoardVerifier verifier;

        Piece PIECE_ONE;
        Piece PIECE_TWO;

        VerificationResult result;

        LaserFragment[] fragments;

        LaserFragment fragment;

        LaserShot laserShot;

    @Given("an empty sandbox board s")
    public void anEmptySandboxBoardS() {
        configuration = new SandboxBoard();

    }

    @Given("standard test settings s")
    public void standardTestSettingsS() {
        getSettings().testSettings();
    }

    @Given("a PIECE_ONE that is of type {string} that is placed on the board with position x={string}, y={string} and with orientation = {string} s")
    public void aPIECE_ONEThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXYAndWithOrientationS(String pieceType, String x, String y, String orientation) {
        PIECE_ONE = PieceFactory.StringToPiece(pieceType);
        Point coordinate = new Point(parseDouble(x),parseDouble(y));
        configuration.placePiece(PIECE_ONE, new Orientation(parseDouble(orientation)) ,coordinate);
    }


    @When("the configuration is verified for {int} target")
    public void theConfigurationIsVerifiedForTarget(int targetsToHit) {
        verifier = new BoardVerifier(configuration,targetsToHit);
        result = verifier.verifyConfiguration();
    }


    @Then("a status of {string} is raised")
    public void aStatusOfIsRaised(String status) {

        assertEquals(result.statusCode, stringToLaserStatusCode(status));
    }

    @Then("the laser has increasing y coordinate")
    public void theLaserHasIncreasingYCoordinate() {

        double y1 = result.laser.getFragments()[0].getTrace().get(1);
        double y2 = result.laser.getFragments()[0].getTrace().get(2);

        assertTrue(y1 < y2);

    }

    @Given("a PIECE_TWO that is of type {string} that is placed on the board with position x={string}, y={string} and with orientation = {string} s")
    public void aPIECE_TWOThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXYAndWithOrientationS(String pieceType, String x, String y, String orientation) {
        PIECE_TWO = PieceFactory.StringToPiece(pieceType);
        Point coordinate = new Point(parseDouble(x),parseDouble(y));
        configuration.placePiece(PIECE_TWO, new Orientation(parseDouble(orientation)) ,coordinate);
    }







}
