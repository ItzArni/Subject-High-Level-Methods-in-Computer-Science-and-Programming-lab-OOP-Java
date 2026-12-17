package org.example;

import exceptions.InvalidDimensionException;
import exceptions.InvalidHeightException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry3d.Cylinder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeometryTest {
    @Test
    void circleProperties() {
        Figure circle = new Circle(3);
        assertEquals(9 * Math.PI, circle.area(), 1e-10);
        assertEquals(6 * Math.PI, circle.perimeter(), 1e-10);
        assertEquals("Круг с радиусом 3.0", circle.toString());
    }

    @Test
    void rectangleProperties() {
        Figure rectangle = new Rectangle(3, 4);
        assertEquals(12.0, rectangle.area());
        assertEquals(14.0, rectangle.perimeter());
        assertEquals("Прямоугольник 3.0 x 4.0", rectangle.toString());
    }

    @Test
    void cylinderAcceptsBothBases() {
        assertEquals(45 * Math.PI, new Cylinder(new Circle(3), 5).volume(), 1e-10);
        assertEquals(60.0, new Cylinder(new Rectangle(3, 4), 5).volume());
    }

    @Test
    void rejectsInvalidDimensions() {
        for (double n : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(InvalidDimensionException.class, () -> new Circle(n));
            assertThrows(InvalidDimensionException.class, () -> new Rectangle(n, 2));
            assertThrows(InvalidDimensionException.class, () -> new Rectangle(2, n));
        }
    }

    @Test
    void rejectsInvalidHeight() {
        for (double h : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(InvalidHeightException.class, () -> new Cylinder(new Circle(2), h));
        }
    }

    @Test
    void rejectsMissingBase() {
        assertThrows(NullPointerException.class, () -> new Cylinder(null, 5));
    }
}
