package Main;

import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.Verifier.*;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameModes gameMode;
    private Campaign campaign;
    private int targetsHit = 0;

    public GameModeStatusCode checkLevel() {
        if (this.gameMode == GameModes.CampaignMode) {
            return checkLevelCampaignMode();
        } else {
            return checkLevelRandomMode();
        }
    }

    public GameModeStatusCode checkLevelCampaignMode() {
        VerificationResult laserResponse = checkConfiguration();
        GameModeStatusCode gameModeResponse;
        if ((laserResponse.statusCode == VerificationStatusCode.Ok) & (this.level != campaign.getLevel(campaign.getNumberOfLevels() - 1))) {
            loadNextLevel();
            gameModeResponse = GameModeStatusCode.CampaignLevelSolved;
        } else if ((laserResponse.statusCode == VerificationStatusCode.Ok) & (this.level == campaign.getLevel(campaign.getNumberOfLevels() - 1))) {
            gameModeResponse = GameModeStatusCode.CampaignModeCompleted;
        } else if ((laserResponse.statusCode != VerificationStatusCode.Ok) & (campaign.getLives() != 1)) {
            campaign.decreaseLives(1);
            gameModeResponse = GameModeStatusCode.CampaignLevelFailed;
        } else {
            gameModeResponse = GameModeStatusCode.CampaignModeFailed;
        }
        return gameModeResponse;
    }

    public GameModeStatusCode checkLevelRandomMode() {
        VerificationResult response = checkConfiguration();
        if (response.statusCode == VerificationStatusCode.Ok) {
            return GameModeStatusCode.RandomLevelCompleted;
        } else {
            return GameModeStatusCode.RandomLevelFailed;
        }
    }

    public VerificationResult checkConfiguration() {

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

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }

    public void selectGameMode(GameModes gameMode, Campaign campaign) {
        this.setGameMode(gameMode);
        this.campaign = campaign;
        this.level = this.campaign.getLevel(1);
    }

    public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
        this.setGameMode(gameMode);
        this.setLevel(PredefinedLevels.getRandomLevelOfDifficulty(difficulty));
    }


    public void loadNextLevel() {
        this.level = this.campaign.nextLevel();
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }
    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }
    public List<Piece> getInventory() {
        return this.inventory;
    }
    public Campaign getCampaign() {
        return this.campaign;
    }

    public int getLevelNumber() {
        Level currentLevel = getLevel();

        List<Level> predefinedLevels = PredefinedLevels.getPredefinedLevels();

        for (int i = 0; i < predefinedLevels.size(); i++) {
            if (predefinedLevels.get(i) == currentLevel) {
                return i + 1;
            }
        }
        return -1;
    }
    public SaveStatusCodes saveData(String fileName) {
        JsonFileWriter writer = new JsonFileWriter(fileName);
        writer.setGameData(this.level,this.configuration,this.inventory,this.gameMode,this.campaign);

        try {
            writer.write();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return SaveStatusCodes.GameDataLoaded;
    }

    public void loadData(String fileName) {
        JsonFileReader reader = new JsonFileReader(fileName);

        try {
            reader.read();
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.configuration = reader.getGameData().getConfiguration();
        this.inventory = reader.getGameData().getInventory();
        this.campaign = reader.getGameData().getCampaign();
        this.gameMode = reader.getGameData().getGameMode();
        this.level = reader.getGameData().getLevel();
    }
}
