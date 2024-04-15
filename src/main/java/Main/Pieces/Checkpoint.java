package Main.Pieces;

import Main.LaserShot;

import static Main.double.OrientationAdd;
import static Main.double.OrientationSub;

public class Checkpoint extends Token implements Crashable {

    public Checkpoint(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(double pieceOrientation, LaserShot laser) {

        if (pieceOrientation.isOppositeTo(laser.getOrientation()) | pieceOrientation==laser.getOrientation())
            laser.setDidICrash(false);

        else {
            crash(laser);
        }
        return laser;
    }

    @Override
    public void crash(LaserShot laser) {
        laser.setDidICrash(true);

    }
}
