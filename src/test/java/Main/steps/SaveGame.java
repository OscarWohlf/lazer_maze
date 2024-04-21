package Main.steps;

import Main.Campaign.PredefinedCampaigns;
import Main.GameEngine;
import Main.GameModes;
import Main.JsonFileReader;
import Main.JsonFileWriter;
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
        gameEngine.setCampaign(PredefinedCampaigns.getPredefinedCampaigns().get(0));
    }

    @When("the player tries to save the game with file name {string}")
    public void thePlayerTriesToSaveTheGameWithFileName(String fileName) {
        gameEngine.saveData(fileName);
    }

    @Then("the games data has been saved to a file with file name {string}")
    public void theGamesDataHasBeenSavedToAFileWithFileName(String fileName) throws IOException {
        JsonFileReader reader = new JsonFileReader(fileName);
        JsonFileWriter writer = new JsonFileWriter("test");

        try {
            reader.read();
        } catch (IOException e) {
            e.printStackTrace();
        }
        writer.setGameData(reader.getGameData());
        writer.write();
        Assert.assertEquals(gameEngine.getLevel(),reader.getGameData().getLevel());

    }
}
