package Main;

import Main.Boards.BoardStandard;
import Main.double.double;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Pieces.TargetAndMirror;

public class BoardBuilder {

    private final BoardStandard board;

    public BoardBuilder() {
        board = new BoardStandard();
    }

    public void placeNonRotatableTargetAndMirrorPiece(boolean mustBeHit, double orientation, int x, int y) {
        Piece piece = new TargetAndMirror(false, false, mustBeHit);
        placePiece(piece, orientation, x, y);
    }

    public void placeRotatableTargetAndMirrorPiece(boolean mustBeHit, double orientation, int x, int y) {
        Piece piece = new TargetAndMirror(false, true, mustBeHit);
        placePiece(piece, orientation, x, y);
    }

    public void placeRotatableTargetAndMirrorPiece(boolean mustBeHit, int x, int y) {
        placeRotatableTargetAndMirrorPiece(mustBeHit, BoardStandard.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePiece(Class<? extends Piece> PieceType, int x, int y) {
        placeRotatablePiece(PieceType, BoardStandard.DEFAULT_ORIENTATION, x, y);
    }

    public void placeRotatablePiece(Class<? extends Piece> PieceType, double orientation, int x, int y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, false, true);
        placePiece(piece, orientation, x, y);
    }

    public void placeNonRotatablePiece(Class<? extends Piece> PieceType, double orientation, int x, int y) {
        Piece piece = PieceFactory.CreatePieceFromClassType(PieceType, false, false);
        placePiece(piece, orientation, x, y);
    }

    private void placePiece(Piece piece, double orientation, int x, int y) {
        board.placePiece(piece, orientation, x, y);
    }

    public BoardStandard build() {
        return board;
    }

}
