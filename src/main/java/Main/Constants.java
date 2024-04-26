package Main;

public enum Constants {


    //constants for creating hitbox

    SITBOX_RADIUS(50),
    BOARD_LENGTH(800),
    BOARD_HEIGHT(600),

    DEFAULT_ORIENTATION_HITBOX(45),
    DEFUALT_ORIENTATION_RECTANGULAR_HITBOX(Math.toDegrees(1.393085726)),
    TOLERANCE(1e-9),
    DEFAULT_ORIENTATION_OF_PIECE(270),

    CHECKLENGTH(10);

    public final double value;

    Constants(double degrees) {
        this.value = degrees;
    }

    
}
