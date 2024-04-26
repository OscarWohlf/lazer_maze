package Main.Pieces.Pieces;

import Main.GameMode;
import Main.Orientations.Orientation;
import Main.Pieces.AreaPiece;
import Main.Pieces.Piece;
import Main.Shapes.SegmentType;

import static Main.GameMode.SandboxMode;

public class Tripler extends Piece {

    public Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return hitByLaser(mode,null,laserOrientation,sideOrPieceOrientation);
    }
    public Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {

        super.mode = mode;
        if (mode == SandboxMode) {

            return hitByLaserSandbox(segmentType, laserOrientation, sideOrPieceOrientation);
        }

        return new Orientation[]{laserOrientation};
    }

    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        return new Orientation[] {  new Orientation(laserOrientation.degrees-45),
                                    new Orientation(laserOrientation.degrees),
                                    new Orientation(laserOrientation.degrees+45)
        };


    }
}
