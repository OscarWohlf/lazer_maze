package Main.Campaign;

import Main.Level.Level;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

public class Campaign {
    @JsonIgnore
    private final List<Level> levels;
    @JsonProperty("numberOfLevels")
    private final int numberOfLevels;
    @JsonProperty("currentLevel")
    private int currentLevel = 1;
    private int lives = 5;
    @JsonProperty("lives")
    private int lives = 3;
    @JsonProperty("campaignName")
    private final String campaignName;

    public Campaign(List<Level> levels, String campaignName) {
        this.levels = levels;
        this.numberOfLevels = levels.size();
        this.campaignName = campaignName;
    }
    @JsonCreator
    public Campaign(@JsonProperty("campaignName") String campaignName,@JsonProperty("currentLevel") int currentLevel,@JsonProperty("lives") int lives, @JsonProperty("numberOfLevels") int numberOfLevels) {
        this.campaignName = campaignName;
        this.numberOfLevels = numberOfLevels;
        this.currentLevel = currentLevel;
        this.lives = lives;
        this.levels = Objects.requireNonNull(PredefinedCampaigns.getCampaignByName(campaignName)).getLevels();
    }

    public Level getLevel (int level) {
        return levels.get(level-1);
    }
    public int getNumberOfLevels() {
        return numberOfLevels;
    }
    public Level nextLevel() {
        this.currentLevel ++;
        return levels.get(currentLevel-1);
    }
    public void setLives(int lives) {
        this.lives = lives;
    }
    public int getLives() {
        return this.lives;
    }
    public void decreaseLives(int lives) {
        this.lives -= lives;
    }
    public int getCurrentLevel() {
        return this.currentLevel;
    }
    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }
    public String getCampaignName() {
        return campaignName;
    }
    public List<Level> getLevels() {
        return levels;
    }
    @Override
    public String toString() {
        return campaignName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Campaign other = (Campaign) obj;
        return (this.lives == other.getLives()) && (this.campaignName.equals(other.getCampaignName())) && (this.currentLevel == other.getCurrentLevel()) && (this.numberOfLevels == other.getNumberOfLevels()) && (this.levels == other.getLevels());
    }
}
