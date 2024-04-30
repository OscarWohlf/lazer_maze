package Main.GameEngine;

import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Verifier.VerificationResult;
import Main.Verifier.VerificationStatusCode;

public class SpecificGameEngine extends GameEngine{
    @Override
    protected GameModeResult verifyLevel(VerificationResult result) {
        GameModeStatusCode statusCode;
        if (result.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.SpecificLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SpecificLevelFailed;
        }
        return new GameModeResult(statusCode, result.laser);
    }
}
