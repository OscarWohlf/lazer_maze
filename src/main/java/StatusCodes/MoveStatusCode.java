package StatusCodes;

public enum MoveStatusCode {
    OK,
    TriedToMoveFixedPiece,
    OccupiedPosition, 
    OutOfBounds,
    PieceNotOnBoard,
    NonRotatablePiece
}
