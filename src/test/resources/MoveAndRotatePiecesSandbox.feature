Feature: As a player i want to move and rotate pieces, so i can setup my solution board


  Scenario: Place piece on empty board
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror"
    When player tries to place PIECE_ONE at board position x="0", y="0"
    Then a status of "OK" has been raised
    Then the board has PIECE_ONE at position x="0", y="0"


  Scenario: Attempt to place piece outside of map
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror"
    When player tries to place PIECE_ONE at board position x="-5", y="-5"
    Then a status of "OutOfBounds" has been raised
    Then then PIECE_ONE has not been placed on the board



  Scenario: Move a moveable piece on the board
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="5", y="5"
    When player tries to place PIECE_ONE at board position x="6", y="6"
    Then a status of "OK" has been raised
    Then the board has PIECE_ONE at position x="6", y="6"
    Then the board does not have PIECE_ONE at position x="5", y="5"


  Scenario: Attempt to move a non-moveable piece on the board
    Given an empty sandbox board
    And a non-moveable PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="0", y="0"
    When player tries to place PIECE_ONE at board position x="5", y="5"
    Then a status of "TriedToMoveFixedPiece" has been raised
    Then the board has PIECE_ONE at position x="0", y="0"


  Scenario: Attempt to place a piece ontop of another piece.
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror"
    And a PIECE_TWO that is a type of "DoubleMirror" on position x="5", y="5"
    When player tries to place PIECE_ONE at board position x="5", y="5"
    Then a status of "OccupiedPosition" has been raised
    Then then PIECE_ONE has not been placed on the board
    Then the board has PIECE_TWO on position x="5", y="5"


  Scenario: Rotate a piece on the board
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="0", y="0" and with orientation = "0"
    When player tries to rotate PIECE_ONE by "90" degrees
    Then a status of "OK" has been raised
    Then PIECE_ONE has been rotated by "90" degrees


  Scenario: Attempt to rotate a non-rotatable piece on the board
    Given an empty sandbox board
    And a non-rotatable PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="0", y="0" and with orientation = "0"
    When player tries to rotate PIECE_ONE by "90" degrees
    Then a status of "NonRotatablePiece" has been raised
    Then PIECE_ONE has still has a orientation of "0"


  Scenario: Attempt to rotate a piece that is not on the board.
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror"
    When player tries to rotate PIECE_ONE by "90" degrees
    Then a status of "PieceNotOnBoard" has been raised
    Then PIECE_ONE has no orientation

  Scenario: Attempt to place a piece in occupied area.
    Given an empty sandbox board
    And a PIECE_ONE that is of type "TargetAndMirror"
    And a PIECE_TWO that is a type of "DoubleMirror" on position x="5", y="5"
    When player tries to place PIECE_ONE at board position x="4", y="4"
    Then a status of "OccupiedPosition" has been raised
    Then then PIECE_ONE has not been placed on the board
    Then the board has PIECE_TWO on position x="5", y="5"

  Scenario: Attempt to place right beside other piece.
    Given an empty sandbox board
    Given standard test settings
    And a PIECE_ONE that is of type "TargetAndMirror"
    And a PIECE_TWO that is a type of "DoubleMirror" on position x="5", y="5"
    When player tries to place PIECE_ONE at board position x="77", y="77"
    Then a status of "OK" has been raised
    Then the board has PIECE_TWO on position x="5", y="5"






