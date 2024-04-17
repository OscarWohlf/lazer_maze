package Main;

import java.awt.*;
import java.util.ArrayList;

public class LaserTracker {
    private ArrayList<LaserShot> laserShots = new ArrayList<>();

    public void addLaserShotToTracker(LaserShot laserShot) {
        laserShots.add(laserShot);
    }
}
