package org.Kuanysh.dnc.geometry;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    void testTwoPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4)
        };
        double dist = ClosestPair.closestPair(points);
        assertEquals(5.0, dist, 1e-9);
    }

    @Test
    void testTriangle() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 0),
                new ClosestPair.Point(0, 2)
        };
        double dist = ClosestPair.closestPair(points);
        assertEquals(1.0, dist, 1e-9);
    }

    @Test
    void testSquare() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(0, 1),
                new ClosestPair.Point(1, 0),
                new ClosestPair.Point(1, 1)
        };
        double dist = ClosestPair.closestPair(points);
        assertEquals(1.0, dist, 1e-9);
    }
}
