package geometry3d;

import exceptions.InvalidHeightException;
import geometry2d.Figure;
import java.util.Objects;

public class Cylinder {
    private final Figure base;
    private final double height;

    public Cylinder(Figure base, double height) {
        if (!Double.isFinite(height) || height <= 0) {
            throw new InvalidHeightException("Недопустимая высота");
        }
        this.base = Objects.requireNonNull(base, "Не задано основание");
        this.height = height;
    }

    public double volume() {
        return base.area() * height;
    }
}
