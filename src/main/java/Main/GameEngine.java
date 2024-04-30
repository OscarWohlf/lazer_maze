package Main;

import Main.Boards.Board;
import Main.Boards.Board;
import Main.Campaign.Campaign;
import Main.Verifier.*;
import Main.Level.Level;
import Main.Level.PredefinedLevelsStandard;
import Main.Pieces.Piece;
import SavedGames.GameSaver;

import java.util.List;

import static Main.SaveStatusCodes.GameDataLoaded;

public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameMode gameMode;
    private Campaign campaign;

    public GameModeResult checkLevel() {
        if (gameMode == GameMode.CampaignMode) {
            return checkLevelCampaignMode();
        } else if (gameMode == GameMode.SpecificLevelMode) {
            return checkLevelSpecificMode();
        } else if (gameMode == GameMode.SandboxMode) {
            return checkSandboxLevel();
        } else {
            return checkLevelRandomMode();
        }
    }

    private GameModeResult checkLevelCampaignMode() {
        VerificationResult laserResponse = checkConfiguration();
        GameModeStatusCode gameModeResponse;

        if (laserResponse.statusCode.isOk()) {
            if (campaign.checkIfLevelIsLastInCampaign(level)) {
                gameModeResponse = GameModeStatusCode.CampaignModeCompleted;
            } else {
                loadNextLevel();
                gameModeResponse = GameModeStatusCode.CampaignLevelSolved;
            }
        } else {
            if (campaign.isLivesPositive()) {
                campaign.decreaseLives(1);
                gameModeResponse = GameModeStatusCode.CampaignLevelFailed;
            } else {
                gameModeResponse = GameModeStatusCode.CampaignModeFailed;
            }
        }
        return new GameModeResult(gameModeResponse, laserResponse.laser);
    }

    private GameModeResult checkLevelRandomMode() {
        VerificationResult response = checkConfiguration();
        //System.out.println("response.laser = " + response.laser);
        //System.out.println("response.statusCode = " + response.statusCode);
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.RandomLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.RandomLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }

    private GameModeResult checkLevelSpecificMode() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.SpecificLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SpecificLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }


    private GameModeResult checkSandboxLevel() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.SandboxLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SandboxLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }


    private VerificationResult checkConfiguration() {
        BoardVerifier verifier = new BoardVerifier(configuration, level.getTargetsToHit());

        return verifier.verifyConfiguration();
    }

    public Level getLevel() {
        return level;
    }

    public void setConfiguration(Board configuration) {
        this.configuration = configuration;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }

    public void selectGameMode(GameMode gameMode, Campaign campaign) {
        this.gameMode = gameMode;
        this.campaign = campaign;
        level = campaign.getLevel(1);
    }

    public void selectGameMode(GameMode gameMode, Level level) {
        this.gameMode = gameMode;
        this.level = level;
    }

    public void selectGameMode(GameMode gameMode, Difficulty difficulty) {
        this.gameMode = gameMode;
        level = PredefinedLevelsStandard.getRandomLevelOfDifficulty(difficulty);
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public void loadNextLevel() {
        level = campaign.nextLevel();
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public SaveStatusCodes saveData(String fileName) {
        //TODO Take into account if SaveStatusCode is SaveError in UI
        GameData data = new GameData(level, configuration, inventory, gameMode, campaign);
        return GameSaver.saveGame(fileName, data);
    }

    public SaveStatusCodes loadData(String fileName) {
        //TODO Take into account if SaveStatusCode is LoadError in UI
        GameData data = GameSaver.loadGame(fileName);
        if (data == null) return SaveStatusCodes.GameDataLoadError;
        extractFromGameData(data);
        return GameDataLoaded;
    }

    private void extractFromGameData(GameData data) {
        configuration = data.getConfiguration();
        inventory = data.getInventory();
        campaign = data.getCampaign();
        gameMode = data.getGameMode();
        level = data.getLevel();
    }


}
