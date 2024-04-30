package Main.GameEngine;

import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Verifier.VerificationResult;
import Main.Verifier.VerificationStatusCode;

public class RandomGameEngine extends GameEngine {
    @Override
    protected GameModeResult verifyLevel(VerificationResult result) {
        GameModeStatusCode statusCode;
        if (result.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.RandomLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.RandomLevelFailed;
        }
        return new GameModeResult(statusCode, result.laser);
    }
}
