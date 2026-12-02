// ──────────────────────────────────────────────────
// Problem  : 478. Generate Random Point in a Circle
// Difficulty: Medium
// Tags     : Math, Geometry, Rejection Sampling, Randomized
// Link     : https://leetcode.com/problems/generate-random-point-in-a-circle/
// Runtime  : 185 ms (beats 100%)
// Memory   : 56676000 (beats 33%)
// Language : java
// Copyright: (c) 2026 sudharshan8683. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    double radius, x_center, y_center;
    Random rand = new Random();

    public Solution(double radius, double x_center, double y_center) {
        this.radius = radius;
        this.x_center = x_center;
        this.y_center = y_center;
    }

    public double[] randPoint() {
        double r = radius * Math.sqrt(rand.nextDouble());
        double angle = 2 * Math.PI * rand.nextDouble();

        double x = x_center + r * Math.cos(angle);
        double y = y_center + r * Math.sin(angle);

        return new double[]{x, y};
    }
}
