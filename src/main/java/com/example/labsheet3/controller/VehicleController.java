package com.example.labsheet3.controller;

import com.example.labsheet3.service.VehicleService;
import com.example.labsheet3.entity.Vehicle;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }
    @PostMapping 
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) { 
        return vehicleRepository.save(vehicle); 
    }


    @GetMapping("/year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByYear(@PathVariable int year) {
        List<Vehicle> list = service.getVehiclesByYear(year);
        return ResponseEntity.ok(list);
    }



    @GetMapping("/{serviceId}/type")
    public ResponseEntity<Map<String, String>> getVehicleType(@PathVariable Long serviceId) {
        return service.getVehicleTypeByServiceId(serviceId)
            .map(type -> ResponseEntity.ok(Collections.singletonMap("vehicleType", type)))
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/year/{year}")
    public ResponseEntity<Map<String, Object>> deleteByYear(@PathVariable int year) {
        long deleted = service.deleteVehiclesByYear(year);
        Map<String, Object> map = new HashMap<>();
        map.put("year", year);
        map.put("deletedCount", deleted);
        return ResponseEntity.ok(map);
    }
}
