package Main.Pieces;

import Main.LaserShot;

import static Main.double.OrientationAdd;
import static Main.double.OrientationSub;

public class BeamSplitter extends Token implements Reflective {
    public BeamSplitter() {
    }

    public BeamSplitter(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(double pieceOrientation, LaserShot laser) {

        LaserShot laser_second = new LaserShot();
        laser_second.setCoordinates(laser.getCoordinates());
        laser_second.setOrientation(laser.getOrientation());

        return Reflect(pieceOrientation, laser_second);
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
