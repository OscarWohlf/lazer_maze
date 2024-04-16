Feature: As a Player I want to be able to save my current data so that I can close the game and reload it later

  Scenario: Saving data in campaign mode
    Given a game in "CampaignMode"
    And the game is on level 3
    And the game has 2 lives left
    When the player tries to save the game
    Then the games current level has been saved
    And the games current board has been saved
    And the games current inventory has been saved
    And the games current lives has been saved
    And a status of "GameSaved" is raised

  Scenario: Saving data in random level mode
    Given a game in "RandomLevelMode"
    And the game is on level 5
    When the player tries to save the game
    Then the games current level has been saved
    And the games current board has been saved
    And the games current inventory has been saved
    And a status of "GameSaved" is raised

  Scenario: Reloading data
    Given a game where a game mode has not been chosen
    W