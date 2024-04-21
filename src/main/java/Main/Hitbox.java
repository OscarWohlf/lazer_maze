package Main;

import Main.Shapes.Shape;

import java.awt.geom.Point2D;

public class Hitbox {
    private Shape shape;


    public Hitbox(Shape shape) {
        this.shape = shape;
    }

    public Shape getShape() {
        return shape;
    }


    public void rotateHitbox(double orientation, Point2D.Double center) {
        shape.rotateShape(orientation, center);
    }
}
