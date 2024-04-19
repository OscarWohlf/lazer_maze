package Main.steps;

import Main.GameEngine;
import Main.GameModes;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class SaveGame {
    GameEngine gameEngine;
    @Given("a game in {string}")
    public void aGameIn(String mode) {
        gameEngine = new GameEngine();
        gameEngine.setGameMode(GameModes.valueOf(mode));
    }

    @When("the player tries to save the game with file name {string}")
    public void thePlayerTriesToSaveTheGameWithFileName(String fileName) {
        gameEngine.saveData(fileName);
    }
}
