package Main.GameEngine;

import Main.Campaign.Campaign;
import Main.GameData;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Verifier.VerificationResult;

public class CampaignGameEngine extends GameEngine {

  private Campaign campaign;

  public Campaign getCampaign() {
    return campaign;
  }

  public CampaignGameEngine(Campaign campaign) {
    this.campaign = campaign;
  }

  @Override
  protected GameModeResult verifyLevel(VerificationResult result) {
    GameModeStatusCode gameModeResponse;

    if (result.statusCode.isOk()) {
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
    return new GameModeResult(gameModeResponse, result.laser);
  }

  @Override
  protected GameData addToGameDataOnSave(GameData data) {
    data.setCampaign(campaign);
    return data;
  }

  @Override
  protected void extractExtraFromGameData(GameData data) {
    campaign = data.getCampaign();
  }


  public void loadNextLevel() {
    level = campaign.nextLevel();
  }
}
