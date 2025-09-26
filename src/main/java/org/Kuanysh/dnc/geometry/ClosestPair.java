package org.Kuanysh.dnc.geometry;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double closestPair(Point[] points) {
        Arrays.sort(points, Comparator.comparingDouble(p -> p.x));
        return closest(points, 0, points.length - 1);
    }

    private static double closest(Point[] points, int lo, int hi) {
        if (hi - lo <= 3) {
            double min = Double.POSITIVE_INFINITY;
            for (int i = lo; i <= hi; i++) {
                for (int j = i + 1; j <= hi; j++) {
                    min = Math.min(min, dist(points[i], points[j]));
                }
            }
            return min;
        }

        int mid = (lo + hi) / 2;
        double d1 = closest(points, lo, mid);
        double d2 = closest(points, mid + 1, hi);
        double d = Math.min(d1, d2);

        Point midPoint = points[mid];

        // без Stream API (для Java 8)
        Point[] strip = new Point[hi - lo + 1];
        int count = 0;
        for (int i = lo; i <= hi; i++) {
            if (Math.abs(points[i].x - midPoint.x) < d) {
                strip[count++] = points[i];
            }
        }
        strip = Arrays.copyOf(strip, count);

        Arrays.sort(strip, Comparator.comparingDouble(p -> p.y));

        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && (strip[j].y - strip[i].y) < d; j++) {
                d = Math.min(d, dist(strip[i], strip[j]));
            }
        }
        return d;
    }

    private static double dist(Point a, Point b) {
        return Math.hypot(a.x - b.x, a.y - b.y);
    }

    // 🔹 Вложенный класс Point
    public static class Point {
        public final double x, y;
        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }
}
