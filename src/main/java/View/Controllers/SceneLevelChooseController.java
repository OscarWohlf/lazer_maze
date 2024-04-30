package View.Controllers;

import Main.GameEngine.GameEngine;

public class SceneLevelChooseController {
    public void setGameEngine(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    private GameEngine gameEngine;

    public SceneLevelChooseController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public void setIsOnlineGame(boolean b) {
    }
}
