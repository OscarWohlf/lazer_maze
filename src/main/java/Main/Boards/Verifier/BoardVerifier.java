package Main.Boards.Verifier;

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
import static Main.Boards.Verifier.VerificationStatusCode.*;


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

        if (shot == null) return new VerificationResult(NoLaserPiece, null);

        VerificationStatusCode expandLaserStatusCode = expandLaser(shot);

        VerificationStatusCode pathVerificationStatusCode = verifyPath();

        VerificationStatusCode result = compareStatusCodes(pathVerificationStatusCode, expandLaserStatusCode);

        Laser laser = new Laser(fragments.toArray(new LaserFragment[0]));

        return new VerificationResult(result, laser);
    }
    private static VerificationStatusCode compareStatusCodes(VerificationStatusCode pathVerificationStatusCode, VerificationStatusCode expandLaserStatusCode) {

        VerificationStatusCode dab = pathVerificationStatusCode == Ok ? expandLaserStatusCode : pathVerificationStatusCode;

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

            if (isTokenNotHit(piece)) return NotAllTokensHit;
        }

        if (targetsHit != this.targetsToHit) return NotAllTargetsHit;

        return Ok;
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


    //TODO if one laser crashes everything stops.
    private VerificationStatusCode expandLaser(LaserShot shot) {
        setInitialValuesOfAttributes(shot);

        List<VerificationStatusCode> resultOfLasers = new ArrayList<>();

        while (lasersAreMoving()) {
            VerificationStatusCode statusCode = executeStep();
            if (statusCode != VerificationStatusCode.Ok) resultOfLasers.add(statusCode);
            stepCount++;
        }

        boolean didALaserCrash = !(resultOfLasers.isEmpty());
        if (didALaserCrash) {
            return resultOfLasers.get(0);
        }

        return Ok;
    }
    private boolean lasersAreMoving() {
        return laserShots.stream().anyMatch(LaserShot::isMoving);
    }



    private VerificationStatusCode executeStep() {
        List<LaserShot> newLaserShots = new ArrayList<>();


        for (LaserShot laserShot : laserShots) {
            if (!laserShot.isMoving()) continue;


            System.out.println(laserShot.getX() + " " + laserShot.getY());
            laserShot.moveLaserShot(configuration);
            recordHistory(laserShot);

            if (isOutOfBounds(laserShot)) {
                laserShot.stop();
                return LaserOutOfBounds;
            }

            Piece piece = configuration.getPiece(laserShot.getCoordinates());


            boolean isPieceHit = piece != null;
            boolean wasPieceJustHit = (piece == laserShot.getPieceThatWasJustHit());

            if (isPieceHit & !wasPieceJustHit | (piece instanceof AreaPiece)) {

                VerificationStatusCode result = pieceHit(piece,laserShot, newLaserShots);
                if (result != Ok) return result;
            }

        }

        laserShots.addAll(newLaserShots);

        return Ok;
    }

    private VerificationStatusCode pieceHit(Piece piece,LaserShot laserShot, List<LaserShot> newLaserShots) {
        piecesHitByLaser.add(piece);
        laserShot.setPieceThatWasJustHit(piece);

        Orientation[] orientations = configuration.getOrientationsAfterPieceIsHit(piece, laserShot);


        if (orientations == null) { laserShot.stop(); return LaserCrashedIntoPiece; }
        else if (orientations.length == 0) laserShot.stop();
        else if (orientations.length == 1) laserShot.setOrientation(orientations[0]);
        else {
            for (Orientation orientation : orientations) {
                createNewLaserShot(piece,laserShot, newLaserShots, orientation);
            }
        }
        return Ok;
    }

    private void createNewLaserShot(Piece piece, LaserShot laserShot, List<LaserShot> newLaserShots, Orientation orientation) {

        boolean isNewOrientation =laserShot.getOrientation().degrees != orientation.degrees;
        if (isNewOrientation) {
            LaserShot newShot = new LaserShot(laserShot.getCoordinates(), orientation, createNewLaserFragmentId());
            newShot.setPieceThatWasJustHit(piece);


            newLaserShots.add(newShot);
        }
    }

    private int createNewLaserFragmentId() {
        return fragments.size();
    }

    private void recordHistory(LaserShot laserShot) {


        try {

            int fragmentId = laserShot.laserFragmentId;

            fragments.get(fragmentId).addLaser(laserShot);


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
