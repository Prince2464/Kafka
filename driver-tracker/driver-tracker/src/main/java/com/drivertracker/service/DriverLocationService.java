package com.drivertracker.service;

import com.drivertracker.model.DriverLocation;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class DriverLocationService {

    // Thread-safe in-memory store: driverId -> latest location
    private final Map<String, DriverLocation> locationStore = new ConcurrentHashMap<>();

    public void updateLocation(DriverLocation location) {
        locationStore.put(location.getDriverId(), location);
    }

    public Collection<DriverLocation> getAllLocations() {
        return locationStore.values();
    }

    public DriverLocation getLocation(String driverId) {
        return locationStore.get(driverId);
    }
}
