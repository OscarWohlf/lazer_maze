package Main.Pieces;

import Main.GameMode;
import Main.Orientations.Orientation;
import Main.Pieces.Pieces.Checkpoint;
import Main.Pieces.Pieces.LaserPiece;
import Main.Pieces.Pieces.NotATokenPiece;
import Main.Shapes.SegmentType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
        @JsonSubTypes.Type(value = NotATokenPiece.class, name = "NotATokenPiece"),
        @JsonSubTypes.Type(value = ReflectivePiece.class, name = "ReflectivePiece"),
        @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece"),
        @JsonSubTypes.Type(value = Checkpoint.class, name = "Checkpoint")}
)
public abstract class Piece {

    @JsonProperty("isMovable")
    public boolean isMovable;

    @JsonProperty("isRotatable")
    public boolean isRotatable;

    public GameMode mode;


    public Piece() {
        this(true, true);
    }

    @JsonCreator
    public Piece(@JsonProperty("isMovable") boolean isMovable,
                 @JsonProperty("isRotatable") boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
    }

    public abstract Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation);
    public abstract Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation);

    public boolean getIsMovable() {
        return isMovable;
    }

    public boolean getIsRotatable() {
        return isRotatable;
    }

    public boolean isMovable() {
        return isMovable;
    }
}