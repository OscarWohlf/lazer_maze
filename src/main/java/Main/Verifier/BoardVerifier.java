package Main.Verifier;

import Main.Boards.*;

import Main.GameMode;

import Main.Orientations.Orientation;
import Main.Pieces.AreaPiece;
import Main.Pieces.NotATokenPiece;
import Main.Pieces.Piece;
import Main.Pieces.Pieces.LaserPiece;
import Main.Pieces.Pieces.TargetAndMirror;
import Main.Point;


import java.util.ArrayList;
import java.util.List;

import static Main.GameMode.SandboxMode;
import static Main.GameMode.StandardMode;

public class BoardVerifier {

    public BoardVerifier(Board configuration, double targetsToHit) {
        this.configuration = configuration;
        this.targetsToHit = targetsToHit;
        laserShots = new ArrayList<>();
        fragments = new ArrayList<>();
        piecesHitByLaser = new ArrayList<>();
        stepCount = 0;

        if (configuration instanceof SandboxBoard) {
            this.mode = SandboxMode;
        }
        else {
            this.mode = StandardMode;
        }

    }


    private final GameMode mode;
    private final Board configuration;

    private final double targetsToHit;

    private final List<LaserShot> laserShots;

    private final List<LaserFragment> fragments;

    private final List<Piece> piecesHitByLaser;

    private int stepCount;

    public VerificationResult verifyConfiguration() {
        LaserShot shot = shootLaser();

        if (shot == null) return new VerificationResult(VerificationStatusCode.NoLaserPiece, null);

        VerificationStatusCode expandLaserStatusCode = expandLaser(shot);

        VerificationStatusCode pathVerificationStatusCode = verifyPath();

        VerificationStatusCode result = compareStatusCodes(pathVerificationStatusCode, expandLaserStatusCode);

        Laser laser = new Laser(fragments.toArray(new LaserFragment[0]));

        return new VerificationResult(result, laser);
    }

    private static VerificationStatusCode compareStatusCodes(VerificationStatusCode pathVerificationStatusCode, VerificationStatusCode expandLaserStatusCode) {

        VerificationStatusCode dab = pathVerificationStatusCode == VerificationStatusCode.Ok ? expandLaserStatusCode : pathVerificationStatusCode;

        return dab;
    }

    private VerificationStatusCode verifyPath() {
        double targetsHit = 0;

        List<Piece> pieces = configuration.getPiecesOnBoard();

        for (Piece piece : pieces) {
            if (piece instanceof TargetAndMirror) {
                TargetAndMirror targetPiece = (TargetAndMirror) piece;

                if (targetPiece.getIsTarget() && targetPiece.isTargetHitByLaser()) {
                    targetsHit += 1;
                }
                targetPiece.resetIsTargetHitByLaser();
            }

            if (isTokenNotHit(piece)) return VerificationStatusCode.NotAllTokensHit;
        }

        if (targetsHit != this.targetsToHit) return VerificationStatusCode.NotAllTargetsHit;

        return VerificationStatusCode.Ok;
    }

    private boolean isTokenNotHit(Piece piece) {
        if (piece instanceof NotATokenPiece) return false;
        if (piece instanceof LaserPiece) return false;

        return !piecesHitByLaser.contains(piece);

    }

    private void setInitialValuesOfAttributes(LaserShot shot) {
        laserShots.add(shot);
        LaserFragment initialFragment = new LaserFragment(0);
        initialFragment.addLaser(shot);
    }



    private LaserShot shootLaser() {

        LaserPiece laserPiece = (LaserPiece) configuration.findFirstPiece(LaserPiece.class);
        if (laserPiece == null) return null;

        Orientation orientation = configuration.getOrientationOf(laserPiece);
        Point coordinates = configuration.getLasersFirstPosition(laserPiece);


        return new LaserShot(coordinates, orientation, 0);
    }




    private VerificationStatusCode expandLaser(LaserShot shot) {
        setInitialValuesOfAttributes(shot);
        while (lasersAreMoving()) {
            VerificationStatusCode statusCode = executeStep();
            if (statusCode != VerificationStatusCode.Ok) return statusCode;
            stepCount++;
        }
        return VerificationStatusCode.Ok;
    }

    private boolean lasersAreMoving() {
        return laserShots.stream().allMatch(LaserShot::isMoving);
    }

    private VerificationStatusCode executeStep() {
        List<LaserShot> newLaserShots = new ArrayList<>();
        for (LaserShot laserShot : laserShots) {
            if (!laserShot.isMoving()) continue;

            System.out.println(laserShot.getX() + " " + laserShot.getY());
            laserShot.moveLaserShot();
            recordHistory(laserShot);

            if (isOutOfBounds(laserShot)) {
                return VerificationStatusCode.LaserOutOfBounds;
            }



            Piece piece = configuration.getPiece(laserShot.getCoordinates());

            if (piece instanceof  LaserPiece) {
                System.out.println("heym");
            }

            boolean isPieceHit = piece != null;
            boolean wasPieceHitLast = (piece == laserShot.getLastPieceHit());
            if (isPieceHit & !wasPieceHitLast && !(piece instanceof AreaPiece)) {
                VerificationStatusCode result = pieceHit(piece,laserShot, newLaserShots);
                if (result != VerificationStatusCode.Ok) return result;
            }
        }
        laserShots.addAll(newLaserShots);
        return VerificationStatusCode.Ok;
    }

    private VerificationStatusCode pieceHit(Piece piece,LaserShot laserShot, List<LaserShot> newLaserShots) {

        piecesHitByLaser.add(piece);

        Orientation[] orientations = configuration.getOrientationsAfterPieceIsHit(piece, laserShot);


        if (orientations == null) return VerificationStatusCode.LaserCrashedIntoPiece;
        else if (orientations.length == 0) laserShot.stop();
        else if (orientations.length == 1) laserShot.setOrientation(orientations[0]);
        else {
            for (Orientation orientation : orientations) {
                createNewLaserShot(laserShot, newLaserShots, orientation);
            }
        }
        return VerificationStatusCode.Ok;
    }

    private void createNewLaserShot(LaserShot laserShot, List<LaserShot> newLaserShots, Orientation orientation) {
        if (laserShot.getOrientation() != orientation) {
            LaserShot newShot = new LaserShot(laserShot.getCoordinates(), orientation, createNewLaserFragmentId());
            newLaserShots.add(newShot);
        }
    }

    private int createNewLaserFragmentId() {
        return fragments.size();
    }

    private void recordHistory(LaserShot laserShot) {
        try {
            fragments.get(laserShot.laserFragmentId).addLaser(laserShot);
        } catch (IndexOutOfBoundsException ignore) {
            LaserFragment fragment = new LaserFragment(stepCount);
            fragment.addLaser(laserShot);
            fragments.add(fragment);
        }
    }


    private boolean isOutOfBounds(LaserShot shot) {
        return configuration.isOutOfBounds(shot.getCoordinates());
    }
}
