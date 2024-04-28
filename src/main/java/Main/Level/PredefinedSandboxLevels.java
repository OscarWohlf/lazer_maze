package Main.Level;

import Main.Boards.SandboxBoard;
import Main.Boards.StandardBoard;
import Main.Orientations.Orientation;
import Main.Orientations.OrientationENUM;
import Main.Pieces.*;
import Main.Verifier.Laser;

import java.util.ArrayList;
import java.util.List;

import static Main.Difficulty.INSANE;

public class PredefinedSandboxLevels {

    public static List<Level> getPredefinedSandboxLevels() {
        List<Level> predefinedSandboxLevels = new ArrayList<>();
        predefinedSandboxLevels.add(createLevel1());

        return predefinedSandboxLevels;
    }


    private static Level createLevel1() {
        LevelBuilder builder = new LevelBuilder(SandboxBoard.class, 2, INSANE, 1);

        builder.initialBoard.placeRotatablePiece(LaserPiece.class, new Orientation(OrientationENUM.DOWN.degrees), 0, 0);
        builder.initialBoard.placeRotatablePiece(TargetAndMirror.class, new Orientation(OrientationENUM.DOWN.degrees), 0, 100);
        builder.initialBoard.placeRotatablePiece(BeamSplitter.class, new Orientation(OrientationENUM.DOWN.degrees), 200, 200);


        builder.addPieceToInventory(LaserPiece.class);
        return builder.build();
    }

    public static Level stringToSandboxLevel(String stringLevel) {
        Level level;
        List<Level> predefinedSandboxLevels = getPredefinedSandboxLevels();

        level = switch (stringLevel) {
            default -> null;
            case "Level 1" -> predefinedSandboxLevels.get(0);
            case "Level 2" -> predefinedSandboxLevels.get(1);
            case "Level 3" -> predefinedSandboxLevels.get(2);
            case "Level 4" -> predefinedSandboxLevels.get(3);
            case "Level 5" -> predefinedSandboxLevels.get(4);
            case "Level 6" -> predefinedSandboxLevels.get(5);
        };

        return level;
    }

    public static Level createNewLevel(int levelNumber) {
        return switch (levelNumber) {
            default -> throw new RuntimeException("Level not found");
            case 1 -> createLevel1();
            // case 2 -> createLevel2();
        };
    }


}
