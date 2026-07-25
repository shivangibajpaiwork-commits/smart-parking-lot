package com.example.parkingLot.ParkingServiceImpl;

import com.example.parkingLot.entities.*;
import com.example.parkingLot.repository.ParkingSpotRepository;
import com.example.parkingLot.repository.ParkingTicketRepository;
import com.example.parkingLot.repository.VehicleRepository;
import com.example.parkingLot.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

public class ParkingServiceImpl implements ParkingService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    @Autowired
    private ParkingTicketRepository parkingTicketRepository;

    @Override
    public ParkingTicket checkin(Vehicle vehicle) {

        vehicleRepository.save(vehicle);

        ParkingSpot parkingSpot = parkingSpotRepository.findFirstAvailableSpot(vehicle.getVehicletype());

        if (parkingSpot == null) {
            throw new RuntimeException("Parking is full");
        }
        parkingSpot.setParkingStatus(ParkingSpotStatus.OCCUPIED);
        parkingSpotRepository.save(parkingSpot);

        ParkingTicket parkingTicket = new ParkingTicket();
        parkingTicket.setVehicle(vehicle);
        parkingTicket.setParkingSpot(parkingSpot);
        parkingTicket.setEntryTiming(LocalDateTime.now());
        return parkingTicketRepository.save(parkingTicket);
    }

    @Override
    public double checkOut(Long ticketId) {

        ParkingTicket parkingTicket = parkingTicketRepository.findById(ticketId).orElseThrow(() -> new RuntimeException("Ticket not found"));
        parkingTicket.setExitTiming(LocalDateTime.now());

        long hours = Duration.between(parkingTicket.getEntryTiming(), parkingTicket.getExitTiming()).toHours();

        if (hours == 0) {
            return 1;
        }

        double fee=feeCalculator(parkingTicket.getVehicle().getVehicletype(),hours);
        parkingTicket.setParkingFee(fee);

        ParkingSpot parkingSpot=parkingTicket.getParkingSpot();
             parkingSpot.setParkingStatus(ParkingSpotStatus.AVAILABLE);

             parkingSpotRepository.save(parkingSpot);
             parkingTicketRepository.save(parkingTicket);

             return fee;
    }

    @Override
    public ParkingSpot assignParkingSpot(ParkingSpot parkingSpot) {
        return parkingSpotRepository.findByStatus(ParkingSpotStatus.AVAILABLE);
    }

    private double feeCalculator(VehicleType vehicleType, long hours) {
        switch (vehicleType) {
            case BUS:
                return 100 * hours;

            case MORTOCYCLE:
                return 20 * hours;

            case CAR:
                return 50 * hours;

            default:
                return 0;
        }
    }
}

