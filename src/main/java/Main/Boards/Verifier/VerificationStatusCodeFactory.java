package Main.Boards.Verifier;

public class VerificationStatusCodeFactory {

    public static VerificationStatusCode stringToLaserStatusCode(String str_laserStatusCode) {

        return switch (str_laserStatusCode) {
            case "NoLaserPiece" -> VerificationStatusCode.NoLaserPiece;
            case "LaserOutOfBounds" -> VerificationStatusCode.LaserOutOfBounds;
            case "LaserCrashedIntoPiece" -> VerificationStatusCode.LaserCrashedIntoPiece;
            case "NotAllTokensHit" -> VerificationStatusCode.NotAllTokensHit;
            case "NotAllTargetsHit" -> VerificationStatusCode.NotAllTargetsHit;
            case "Ok" -> VerificationStatusCode.Ok;
            default -> null;


        };
    }
}
