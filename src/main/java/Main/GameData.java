package Main;

import Main.Campaign.Campaign;
import Main.Level.Level;
import Main.Pieces.Piece;

import java.util.List;

public class GameData {
    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameModes gameMode;
    private Campaign campaign;


    public GameData(Level level, Board config, List<Piece> inv, GameModes gameMode, Campaign campaign) {
        this.level = level;
        this.configuration = config;
        this.inventory = inv;
        this.gameMode = gameMode;
        this.campaign = campaign;
    }
    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Board getConfiguration() {
        return configuration;
    }

    public void setConfiguration(Board configuration) {
        this.configuration = configuration;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public GameModes getGameMode() {
        return gameMode;
    }

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }
}
