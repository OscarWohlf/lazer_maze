package Main.Verifier;

public class VerificationStatusCodeFactory {

    public static VerificationStatusCode stringToLaserStatusCode(String str_laserStatusCode) {

        return switch (str_laserStatusCode) {
            case "LevelSolved" -> VerificationStatusCode.Ok;
            case "LaserOutOfBounds" -> VerificationStatusCode.LaserOutOfBounds;
            case "LaserHitsCrashableSideOfPiece" -> VerificationStatusCode.LaserCrashedIntoPiece;
            case "NotAllTokensWasHit" -> VerificationStatusCode.NotAllTokensHit;
            case "NotAllTargetsWasHit" -> VerificationStatusCode.NotAllTargetsHit;
            default -> null;
        };
    }
}
