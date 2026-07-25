package com.example.parkingLot.service;

import com.example.parkingLot.entities.ParkingSpot;
import com.example.parkingLot.entities.ParkingTicket;
import com.example.parkingLot.entities.Vehicle;

public interface ParkingService {
    ParkingTicket checkin(Vehicle vehicle);

    double checkOut(Long ticketId);

    ParkingSpot assignParkingSpot(ParkingSpot parkingSpot);
}
