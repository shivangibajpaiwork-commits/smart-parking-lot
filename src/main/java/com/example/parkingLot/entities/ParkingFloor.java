package com.example.parkingLot.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "parking_floor")

public class ParkingFloor {

    private int id;
    private String floor;
    @OneToMany(mappedBy = "parkingFloor")
    private List<ParkingSpot> parkingSpot;
}

