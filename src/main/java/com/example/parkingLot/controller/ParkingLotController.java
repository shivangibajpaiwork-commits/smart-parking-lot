package com.example.parkingLot.controller;


import com.example.parkingLot.entities.ParkingSpot;
import com.example.parkingLot.entities.ParkingTicket;
import com.example.parkingLot.entities.Vehicle;
import com.example.parkingLot.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parking")
public class ParkingLotController {

    @Autowired
    private ParkingService parkingService;

    @PostMapping("/check-in")
        private ParkingTicket checkIn (@RequestBody Vehicle vehicle){
            return parkingService.checkin(vehicle);
        }

        @PostMapping("/check-out/{ticketId}")
      private String checkOut(@PathVariable Long ticketId){
        double fee=parkingService.checkOut(ticketId);
        return "Vehicle checked out - fee =" + fee;
    }

    @GetMapping("/assignParkingSpots")
    public ParkingSpot assignParkingSpot(@RequestBody ParkingSpot parkingSpot){
        return parkingService.assignParkingSpot(parkingSpot);
    }

}
