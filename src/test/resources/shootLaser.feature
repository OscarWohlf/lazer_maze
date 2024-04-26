Feature: shootLaser, test piece etc

  Scenario: Shoot laser that goes upwards
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    When the configuration is verified for 0 target
    Then a status of "LaserOutOfBounds" is raised
    Then the laser has increasing y coordinate


  Scenario: Shoot laser to crash on a TargetAndMirror
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    Given a PIECE_TWO that is of type "TargetAndMirror" that is placed on the board with position x="80", y="80" and with orientation = "90" s
    When the configuration is verified for 0 target
    Then a status of "LaserCrashedIntoPiece" is raised

  Scenario: Shoot laser to reflect on a DoubleMirror
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "DoubleMirror" that is placed on the board with position x="6", y="80" and with orientation = "0" s
    When the configuration is verified for 0 target
    Then a status of "LaserOutOfBounds" is raised
    Then the orientation after the reflection is 180

  Scenario: Shoot laser to hit target on a TargetAndMirror
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    Given a PIECE_TWO that is of type "DoubleMirror" that is placed on the board with position x="80", y="80" and with orientation = "45" s
    When the configuration is verified for 1 target
    Then a status of "Ok" is raised


  Scenario: Shoot laser into Beamsplitter, so two lasers have been created
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "BeamSplitter" that is placed on the board with position x="5", y="80" and with orientation = "0" s
    When the configuration is verified for 0 target
    Then a status of "LaserOutOfBound" is raised
    Then Two different lasers are created


  Scenario: Not all targets were hit
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    When the configuration is verified for 0 target
    Then a status of "LaserOutOfBound" is raised

  Scenario: Not all tokens were hit
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "TargetAndMirror" that is placed on the board with position x="500", y="500" and with orientation = "90" s
    When the configuration is verified for 0 target
    Then a status of "LaserOutOfBound" is raised

    
    


    





