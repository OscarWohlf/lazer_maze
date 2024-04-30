package Main.GameEngine;

import static Main.SaveStatusCodes.GameDataLoaded;

import Main.*;
import Main.Boards.Board;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;
import Main.Verifier.*;
import SavedGames.GameSaver;
import java.util.List;

public abstract class GameEngine {

  protected Level level;
  private Board configuration;
  private List<Piece> inventory;
  private GameModes gameMode;

  public GameModeResult checkLevel() {
    BoardVerifier verifier = new BoardVerifier(configuration, level.getTargetsToHit());
    VerificationResult result = verifier.verifyConfiguration();
    return verifyLevel(result);
  }

  protected abstract GameModeResult verifyLevel(VerificationResult result);

  private VerificationResult checkConfiguration() {
    BoardVerifier verifier = new BoardVerifier(configuration, level.getTargetsToHit());

    return verifier.verifyConfiguration();
  }

  public VerificationResult getVerificationResult() {
    return checkConfiguration();
  }

  public Level getLevel() {
    return level;
  }

  public void setConfiguration(Board configuration) {
    this.configuration = configuration;
  }

  public Board getConfiguration() {
    return configuration;
  }

  public void setLevel(Level level) {
    this.level = level;
  }

  public void setGameMode(GameModes gameMode) {
    this.gameMode = gameMode;
  }

  public void selectGameMode(GameModes gameMode, Level level) {
    this.gameMode = gameMode;
    this.level = level;
  }

  public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
    this.gameMode = gameMode;
    level = PredefinedLevels.getRandomLevelOfDifficulty(difficulty);
  }

  public GameModes getGameMode() {
    return gameMode;
  }

  public void setInventory(List<Piece> inventory) {
    this.inventory = inventory;
  }

  public List<Piece> getInventory() {
    return inventory;
  }

  public SaveStatusCodes saveData(String fileName) {
    // TODO Take into account if SaveStatusCode is SaveError in UI
    GameData data = createGameData();
    return GameSaver.saveGame(fileName, data);
  }

  private GameData createGameData() {
    GameData data =
        new GameData(
            PredefinedLevels.getPredefinedLevels().get(level.getId() - 1),
            configuration,
            inventory,
            gameMode);
    return addToGameDataOnSave(data);
  }

  /**
   * Mean to be overridden by subclasses if they need to add extra data to the GameData when saving
   * a game
   *
   * @param data
   * @return
   */
  protected GameData addToGameDataOnSave(GameData data) {
    return data;
  }

  public SaveStatusCodes loadData(String fileName) {
    // TODO Take into account if SaveStatusCode is LoadError in UI
    GameData data = GameSaver.loadGame(fileName);
    if (data == null) return SaveStatusCodes.GameDataLoadError;
    extractFromGameData(data);
    return GameDataLoaded;
  }

  private void extractFromGameData(GameData data) {
    configuration = data.getConfiguration();
    inventory = data.getInventory();
    gameMode = data.getGameMode();
    level = data.getLevel();
    extractExtraFromGameData(data);
  }

  /**
   * Is meant to be overridden if subclasses need to load extra data when loading a game
   *
   * @param data
   */
  protected void extractExtraFromGameData(GameData data) {}
}
