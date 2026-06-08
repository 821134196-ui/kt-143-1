package com.freight.common.util;

public final class GeoUtils {

    private static final double EARTH_RADIUS_KM = 6371.0;

    private GeoUtils() {
    }

    public static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }

    public static boolean isInsideCircle(double centerLat, double centerLon, double radiusKm,
                                         double pointLat, double pointLon) {
        return distanceKm(centerLat, centerLon, pointLat, pointLon) <= radiusKm;
    }

    public static boolean isInsidePolygon(double[] polyLats, double[] polyLons, double pointLat, double pointLon) {
        int n = polyLats.length;
        boolean inside = false;
        for (int i = 0, j = n - 1; i < n; j = i++) {
            if (((polyLats[i] > pointLat) != (polyLats[j] > pointLat))
                    && (pointLon < (polyLons[j] - polyLons[i]) * (pointLat - polyLats[i])
                    / (polyLats[j] - polyLats[i]) + polyLons[i])) {
                inside = !inside;
            }
        }
        return inside;
    }
}
