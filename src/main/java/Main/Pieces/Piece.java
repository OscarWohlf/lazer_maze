package Main.Pieces;

import Main.Orientation;
import com.fasterxml.jackson.annotation.*;

import java.util.List;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY)
@JsonSubTypes({
        @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece"),
        @JsonSubTypes.Type(value = ReflectivePiece.class, name = "ReflectivePiece"),
        @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece") }
)
public abstract class Piece {

    @JsonProperty("isMovable")
    @JsonInclude
    protected boolean isMovable;

    @JsonProperty("isRotatable")
    @JsonInclude
    protected boolean isRotatable;

    public Piece() {
        this(true, true);
    }

    @JsonCreator
    public Piece(@JsonProperty("isMovable") boolean isMovable,
                 @JsonProperty("isRotatable") boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
    }

    public abstract Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation);

    public boolean isMovable() {
        return isMovable;
    }

    public boolean isRotatable() {
        return isRotatable;
    }

}