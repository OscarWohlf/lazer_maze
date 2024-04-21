package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY)
@JsonSubTypes({
        @JsonSubTypes.Type(value = DoubleMirror.class, name = "DoubleMirror"),
        @JsonSubTypes.Type(value = TargetAndMirror.class, name = "TargetAndMirror"),
        @JsonSubTypes.Type(value = BeamSplitter.class, name = "BeamSplitter") }
)
public abstract class ReflectivePiece extends Piece {
    public ReflectivePiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public ReflectivePiece() {
        super();
    }

    protected abstract LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser);
}
