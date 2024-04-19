package Main.steps;

import Main.GameEngine;
import Main.GameModes;
import Main.JsonFileReader;
import Main.Level.PredefinedLevels;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.io.IOException;

public class SaveGame {
    GameEngine gameEngine;
    @Given("a game with game data")
    public void aGameIn() {
        gameEngine = new GameEngine();
        gameEngine.setGameMode(GameModes.CampaignMode);
        gameEngine.setLevel(PredefinedLevels.getPredefinedLevels().get(0));
    }

    @When("the player tries to save the game with file name {string}")
    public void thePlayerTriesToSaveTheGameWithFileName(String fileName) {
        gameEngine.saveData(fileName);
    }

    @Then("the games data has been saved to a file with file name {string}")
    public void theGamesDataHasBeenSavedToAFileWithFileName(String fileName) {
        JsonFileReader reader = new JsonFileReader(fileName);
        try {
            reader.read();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Assert.assertEquals(gameEngine.getLevel(),reader.getGameData().getLevel());

    }
}
