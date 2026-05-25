package com.bleudev.waflla.server.util;

public class Parking {
    private final double x0;
    private final double x;
    private final double z0;
    private final double z;
    private final double y;

    private Parking(double x0, double x, double z0, double z, double y) {
        this.x0 = x0;
        this.x = x;
        this.z0 = z0;
        this.z = z;
        this.y = y;
    }

    public boolean contains(double x, double y, double z) {
        return x >= this.x0 && x <= this.x &&
               z >= this.z0 && z <= this.z &&
               y >= this.y - 10;
    }

    public static Parking create(double x0, double x, double z0, double z, double y) {
        return new Parking(x0, x, z0, z, y);
    }
}
