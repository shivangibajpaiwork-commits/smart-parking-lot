package com.example.parkingLot.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "parking_spot")
public class ParkingSpot {

    private int id;
    private Vehicle vehicle;
    private ParkingSpotSize parkingSpotSize;
    @ManyToOne
    private ParkingFloor parkingFloor;
    private ParkingSpotStatus parkingStatus;
}
