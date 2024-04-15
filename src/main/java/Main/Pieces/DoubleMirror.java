package Main.Pieces;

import Main.LaserShot;

import static Main.double.OrientationAdd;
import static Main.double.OrientationSub;

public class DoubleMirror extends Token implements Reflective {

    public DoubleMirror(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(double pieceOrientation, LaserShot laser) {

        return Reflect(pieceOrientation, laser);
    }

    @Override
    public LaserShot Reflect(double orientationOfTheHitPiece, LaserShot laser) {

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece==laser.getOrientation())
            laser.setOrientation(OrientationAdd(laser.getOrientation(), double.UP));

        else {
            laser.setOrientation(OrientationSub(laser.getOrientation(), double.UP));
        }
        return laser;
    }
}
