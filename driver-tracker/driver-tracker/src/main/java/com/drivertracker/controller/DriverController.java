package com.drivertracker.controller;

import com.drivertracker.model.DriverLocation;
import com.drivertracker.service.DriverLocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/drivers")
@CrossOrigin(origins = "*")
public class DriverController {

    private final DriverLocationService locationService;

    public DriverController(DriverLocationService locationService) {
        this.locationService = locationService;
    }

    // GET /drivers — returns all drivers with their latest location
    @GetMapping
    public Collection<DriverLocation> getAllDrivers() {
        return locationService.getAllLocations();
    }

    // GET /drivers/{id} — returns latest location for a specific driver
    @GetMapping("/{id}")
    public ResponseEntity<DriverLocation> getDriver(@PathVariable String id) {
        DriverLocation location = locationService.getLocation(id);
        if (location == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(location);
    }
}
