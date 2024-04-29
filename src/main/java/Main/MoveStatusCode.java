package Main; import Main.Orientations.*; import static Main.Orientations.OrientationENUM.*;

public enum MoveStatusCode {
    OK,
    TriedToMoveFixedPiece,
    OccupiedPosition, 
    OutOfBounds,
    PieceNotOnBoard,
    NonRotatablePiece
}
