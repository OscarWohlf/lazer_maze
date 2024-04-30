package Main.steps;

import static Main.Orientations.OrientationENUM.*;

import Main.*;
import Main.Boards.Board;
import Main.Boards.StandardBoard;
import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.GameEngine.CampaignGameEngine;
import Main.GameEngine.GameEngine;
import Main.GameEngine.RandomGameEngine;
import Main.GameEngine.SpecificGameEngine;
import Main.Level.PredefinedBonusLevels;
import Main.Level.PredefinedLevels;
import Main.Orientations.Orientation;
import Main.Pieces.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class GameMode {
    GameEngine gameEngine;
    GameModeStatusCode response;
    int prevLives;
    Campaign selectedCampaign;
    @Given("a game where a game mode has not been chosen")
    public void aGameWhereAGameModeHasNotBeenChosen() {
    }


    @Then("the first level of campaign{int} has been loaded into the game engine")
    public void theFirstLevelHasBeenLoadedIntoTheGameEngine(int campaign) {
        Assert.assertEquals(gameEngine.getLevel(), PredefinedCampaigns.getPredefinedCampaigns().get(campaign-1).getLevel(1));
    }

    @When("{string} is selected with {string} difficulty")
    public void isSelectedWithDifficulty(String mode, String difficulty) {
        gameEngine.selectGameMode(GameModes.valueOf(mode),Difficulty.valueOf(difficulty));
    }
    @Then("a random level of {string} difficulty has been loaded")
    public void aRandomLevelOfDifficultyHasBeenLoaded(String difficulty) {
        Assert.assertEquals(gameEngine.getLevel().getDifficulty(),Difficulty.valueOf(difficulty));
    }

    @Given("a game in {string} on level {int} of campaign{int}")
    public void aGameInOnLevel(String mode, int level, int campaign) {
        selectedCampaign = PredefinedCampaigns.getPredefinedCampaigns().get(campaign-1);
        selectedCampaign.setCurrentLevel(level);
        gameEngine = new CampaignGameEngine(selectedCampaign);
        gameEngine.setGameMode(GameModes.valueOf(mode));
        gameEngine.setLevel(selectedCampaign.getLevel(level));
    }

    @And("the game engines configuration is a valid solution to this level")
    public void theGameEnginesBoardIsEqualToTheSolutionBoardOfLevel() {
        BoardBuilder builder = new BoardBuilder(StandardBoard.class);
        builder.placeNonRotatablePiece(LaserPiece.class, new Orientation(DOWN.degrees), 1, 3);
        builder.placeNonRotatableTargetAndMirrorPiece(true, new Orientation(RIGHT.degrees), 3, 1);
        builder.placeNonRotatablePiece(DoubleMirror.class,new Orientation(UP.degrees),1,1);
        Board board = builder.build();
        gameEngine.setConfiguration(board);
    }

    @When("the solution is checked")
    public void theSolutionIsChecked() {
        response = gameEngine.checkLevel().statusCode;
    }

    @Then("the level after level {int} has been loaded")
    public void theLevelAfterLevelHasBeenLoaded(int level) {
        Assert.assertEquals(gameEngine.getLevel(),selectedCampaign.getLevel(level+1));
    }

    @Then("a state of {string} has been raised")
    public void aStateOfHasBeenRaised(String state) {
        GameModeStatusCode expected = GameModeStatusCode.valueOf(state);
        Assert.assertEquals(expected,response);
    }

    @Given("a game in {string} on the final level of campaign{int}")
    public void aGameInOnTheFinalLevel(String mode, int campaign) {
        selectedCampaign = PredefinedCampaigns.getPredefinedCampaigns().get(campaign-1);
        selectedCampaign.setCurrentLevel(selectedCampaign.getNumberOfLevels());
        gameEngine = new CampaignGameEngine(selectedCampaign);
        gameEngine.setGameMode(GameModes.valueOf(mode));
    }

    @And("the game engines configuration is a valid solution to the final level")
    public void theGameEnginesBoardIsEqualToTheSolutionBoardOfTheFinalLevel() {
        BoardBuilder builder = new BoardBuilder(StandardBoard.class);

        builder.placeNonRotatablePiece(LaserPiece.class, new Orientation(DOWN.degrees), 1, 4);
        builder.placeNonRotatablePiece(Checkpoint.class, new Orientation(DOWN.degrees), 0, 3);
        builder.placeNonRotatableTargetAndMirrorPiece(false,new Orientation(UP.degrees) ,0, 0);
        builder.placeNonRotatableTargetAndMirrorPiece(false, new Orientation(UP.degrees),0, 4);
        builder.placeNonRotatableTargetAndMirrorPiece(false,new Orientation(LEFT.degrees) ,1, 0);

        Board board = builder.build();
        gameEngine.setConfiguration(board);
    }

    @And("the game engines configuration is not a valid solution")
    public void theGameEnginesBoardIsNotEqualToTheSolutionBoardOfLevel() {
        BoardBuilder builder = new BoardBuilder(StandardBoard.class);

        builder.placeNonRotatablePiece(LaserPiece.class, new Orientation(DOWN.degrees), 4, 4);

        Board board = builder.build();
        gameEngine.setConfiguration(board);
    }

    @And("the game engines number of lives is {int}")
    public void theGameEnginesNumberOfLivesIs(int lives) {
      selectedCampaign.setLives(lives);
        prevLives = selectedCampaign.getLives();
    }

    @Then("the current level has been reloaded into the game engine")
    public void theLevelHasBeenReloadedIntoTheGameEngine() {
        Assert.assertEquals(gameEngine.getLevel(),selectedCampaign.getLevel(selectedCampaign.getCurrentLevel()));
    }

    @And("the game engines number of lives has been decreased by {int}")
    public void theGameEnginesNumberOfLivesIsDecreasedBy(int lives) {
        Assert.assertEquals(selectedCampaign.getLives(),prevLives-lives);
    }

    @And("the level is not the final level")
    public void theLevelIsNotTheFinalLevel() {
        Assert.assertNotSame(gameEngine.getLevel(),selectedCampaign.getLevel(selectedCampaign.getNumberOfLevels()));
    }

    @And("the game engine has loaded campaign{int}")
    public void theGameEngineHasLoadedCampaign(int campaign) {
        Assert.assertEquals(selectedCampaign,PredefinedCampaigns.getPredefinedCampaigns().get(campaign-1));
    }

    @Given("a game in {string} on level {int}")
    public void aGameInOnLevel(String gameMode, int level) {
      GameModes mode = GameModes.valueOf(gameMode);
        if(mode == GameModes.SpecificLevelMode) gameEngine = new SpecificGameEngine();
        else if (mode == GameModes.RandomLevelMode) gameEngine = new RandomGameEngine();
        gameEngine.setGameMode(GameModes.valueOf(gameMode));
        gameEngine.setLevel(PredefinedLevels.getPredefinedLevels().get(level-1));
    }

    @When("{string} is selected with level{int} as level")
    public void isSelectedWithLevelAsLevel(String mode, int level) {
        gameEngine.selectGameMode(GameModes.valueOf(mode), PredefinedLevels.getLevel(level));
    }

    @Then("the game engine has loaded level{int}")
    public void theGameEngineHasLoadedLevel(int level) {
        Assert.assertEquals(gameEngine.getLevel(), PredefinedLevels.getLevel(level));
    }

    @Given("a game in {string} on bonus level {int}")
    public void aGameInOnBonusLevel(String gameMode, int level) {
        GameModes mode = GameModes.valueOf(gameMode);
        if(mode == GameModes.SpecificLevelMode) gameEngine = new SpecificGameEngine();
        else if (mode == GameModes.RandomLevelMode) gameEngine = new RandomGameEngine();
        gameEngine.setGameMode(GameModes.valueOf(gameMode));
        gameEngine.setLevel(PredefinedBonusLevels.getPredefinedBonusLevels().get(level-1));
    }

    @When("CampaignMode is selected with campaign{int}")
    public void campaignmodeIsSelectedWithCampaign(int arg0) {
        gameEngine = new CampaignGameEngine(PredefinedCampaigns.getPredefinedCampaigns().get(arg0-1));
    }
}
