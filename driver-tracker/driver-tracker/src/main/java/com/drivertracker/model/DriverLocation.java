package com.drivertracker.model;

import java.time.Instant;

public class DriverLocation {

    private String driverId;
    private double latitude;
    private double longitude;
    private Instant timestamp;

    public DriverLocation() {}

    public DriverLocation(String driverId, double latitude, double longitude) {
        this.driverId = driverId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = Instant.now();
    }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return "DriverLocation{driverId='" + driverId + "', lat=" + latitude +
               ", lon=" + longitude + ", time=" + timestamp + "}";
    }
}
