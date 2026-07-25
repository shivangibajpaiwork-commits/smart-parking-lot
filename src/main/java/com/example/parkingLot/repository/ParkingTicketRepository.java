package com.example.parkingLot.repository;

import com.example.parkingLot.entities.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket,Long> {
}
