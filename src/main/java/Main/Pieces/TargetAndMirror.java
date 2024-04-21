package Main.Pieces;

import Main.Orientation;
import com.fasterxml.jackson.annotation.*;

import static Main.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientation.Rotate90DegreesClockWise;
@JsonIgnoreProperties(ignoreUnknown = true)
public class TargetAndMirror extends ReflectivePiece {

    @JsonProperty("isATarget")
    @JsonInclude
    private boolean isATarget;

    public void resetIsTargetHitByLaser() {
        isTargetHitByLaser = false;
    }

    @JsonIgnore
    public boolean isTargetHitByLaser() {
        return isTargetHitByLaser;
    }
    @JsonIgnore
    public boolean isTarget() {
        return isATarget;
    }

    private boolean isTargetHitByLaser;

    public TargetAndMirror() {
        super();
    }

    public TargetAndMirror(@JsonProperty("isMovable") boolean isMovable,
                           @JsonProperty("isRotatable") boolean isRotatable) {
        this(isMovable, isRotatable, false);
    }

    @JsonCreator
    public TargetAndMirror(@JsonProperty("isMovable") boolean isMovable,
                           @JsonProperty("isRotatable") boolean isRotatable,
                           @JsonProperty("isATarget") boolean isATarget) {
        super(isMovable, isRotatable);
        this.isATarget = isATarget;
        isTargetHitByLaser = false;
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        isTargetHitByLaser = pieceOrientation == laserOrientation;
        
        boolean laserHitCrashSite = pieceOrientation.degrees == laserOrientation.degrees + 90;

        if (laserHitCrashSite) return null;

        if (isTargetHitByLaser) return new Orientation[0];

        return new Orientation[]{Reflect(pieceOrientation, laserOrientation)};
    }

    @Override
    public Orientation Reflect(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean rotateAntiClockWise = pieceOrientation.isOppositeTo(laserOrientation);

        Orientation orientation;

        if (rotateAntiClockWise) orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else orientation = Rotate90DegreesClockWise(laserOrientation);

        return orientation;
    }
}

