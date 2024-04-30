package Main.GameEngine;

import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Verifier.VerificationResult;
import Main.Verifier.VerificationStatusCode;

public class SandboxGameEngine extends GameEngine {
    @Override
    protected GameModeResult verifyLevel(VerificationResult result) {
        GameModeStatusCode statusCode;
        if (result.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.SandboxLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SandboxLevelFailed;
        }
        return new GameModeResult(statusCode, result.laser);
    }
}
