package com.bleudev.waflla.server.util;

import java.util.List;

public class ParkingHelper {
    private static List<Parking> getParkings() {
        return List.of(
            Parking.create(-10, 10, -10, 10, 0)
        );
    }

    public static boolean onParking(double x, double y, double z) {
        for (Parking parking : getParkings()) {
            if (parking.contains(x, y, z)) {
                return true;
            }
        }
        return false;
    }
}
