package com.example.labsheet3.repository;

import com.example.labsheet3.entity.Vehicle;
import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByServiceYear(int serviceYear);

    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    Optional<String> findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    @Modifying
    @Transactional
    long deleteByServiceYear(int serviceYear);
}
