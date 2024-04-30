package View.Controllers;

import Main.GameEngine.GameEngine;
import Main.SaveStatusCodes;

public class SceneStartController {
    private final GameEngine gameEngine;

    public SceneStartController() {
        gameEngine = null;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public boolean checkLoadStatus(SaveStatusCodes saveStatusCodes) {
        return saveStatusCodes == SaveStatusCodes.GameDataLoaded;
    }
}

