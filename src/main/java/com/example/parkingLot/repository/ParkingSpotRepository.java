package com.example.parkingLot.repository;

import com.example.parkingLot.entities.ParkingSpot;
import com.example.parkingLot.entities.ParkingSpotStatus;
import com.example.parkingLot.entities.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {

    @Query("""
        SELECT p
        FROM ParkingSpot p
        WHERE p.status = 'AVAILABLE'
        AND p.spotSize =
        CASE
            WHEN :vehicleType = 'BIKE' THEN 'SMALL'
            WHEN :vehicleType = 'CAR' THEN 'MEDIUM'
            WHEN :vehicleType = 'BUS' THEN 'LARGE'
        END
    """)
    ParkingSpot findFirstAvailableSpot(@Param("vehicleType") VehicleType vehicleType);

    ParkingSpot findByStatus(ParkingSpotStatus parkingSpotStatus);
}