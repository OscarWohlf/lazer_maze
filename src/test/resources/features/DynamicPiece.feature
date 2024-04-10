Feature: As a piece placed on a conveyor belt, I want to be able to move along the conveyor belt, so that I become dynamic

  Scenario: Changing the location of the piece on a non-final conveyor belt
    Given a "MirrorPiece" on a non-final conveyor belt at board location x = 1, y = 1 and orientation = "LEFT"
    When one timestep has passed
    Then move the "MirrorPiece" to board location x = 1, y = 1

  Scenario: Changing the direction of the piece on a final conveyor belt
    Given a "MirrorPiece" on a final conveyor belt at board location x = 1, y = 1 and orientation = "LEFT"
    When one timestep has passed
    Then the "MirrorPiece" is at board location x = 1, y = 1
    And the conveyor belt section has its orientation reversed

