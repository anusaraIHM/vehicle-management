package com.example.labsheet3.service;

import com.example.labsheet3.repository.VehicleRepository;
import com.example.labsheet3.entity.Vehicle;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.*;

@Service
public class VehicleService {

    private final VehicleRepository repo;

    public VehicleService(VehicleRepository repo) {
        this.repo = repo;
    }

    public List<Vehicle> getVehiclesByYear(int year) {
        return repo.findByServiceYear(year);
    }

    public Optional<String> getVehicleTypeByServiceId(Long serviceId) {
        return repo.findVehicleTypeByServiceId(serviceId);
    }

    @Transactional
    public long deleteVehiclesByYear(int year) {
        return repo.deleteByServiceYear(year);
    }
}
