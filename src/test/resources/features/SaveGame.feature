Feature: As a Player I want to be able to save my current data so that I can close the game and reload it later

  Scenario: Saving data in campaign mode
    Given a game in "CampaignMode"
    When the player tries to save the game with file name "FirstSave"
    Then the games data has been saved to a file with file name "FirstSave"
    And a status of "CampaignGameSaved" is raised

  Scenario: Saving data in random level mode
    Given a game in "RandomLevelMode"
    When the player tries to save the game with file name "FirstSave"
    Then the games data has been saved to a file with file name "FirstSave"
    And a status of "RandomGameSaved" is raised

  Scenario: Reloading data
    Given a game where the game mode is not chosen
    When the player tries to load data from game1
    Then the game has the game data from game1
    And a status of "GameDataLoaded" is raised