package com.airline.config;

import com.airline.model.Flight;
import com.airline.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private FlightService flightService;

    @Override
    public void run(String... args) throws Exception {
        // Load some sample flights only if DB is empty
        if (flightService.getAllFlights().isEmpty()) {
            initializeSampleFlights();
            System.out.println("Sample Indian flights initialized!");
        }
    }

    private void initializeSampleFlights() {
        LocalDateTime now = LocalDateTime.now();

        // Flight 1: Delhi to Mumbai
        Flight flight1 = new Flight(
                "AI101",  // Air India flight code
                "Delhi",
                "Mumbai",
                now.plusDays(1).withHour(8).withMinute(0),
                now.plusDays(1).withHour(10).withMinute(15),
                new BigDecimal("3999.99"),
                180
        );

        // Flight 2: Mumbai to Bangalore
        Flight flight2 = new Flight(
                "6E202",  // IndiGo
                "Mumbai",
                "Bangalore",
                now.plusDays(2).withHour(14).withMinute(15),
                now.plusDays(2).withHour(16).withMinute(30),
                new BigDecimal("2999.99"),
                150
        );

        // Flight 3: Bangalore to Kolkata
        Flight flight3 = new Flight(
                "SG303",  // SpiceJet
                "Bangalore",
                "Kolkata",
                now.plusDays(3).withHour(10).withMinute(30),
                now.plusDays(3).withHour(13).withMinute(0),
                new BigDecimal("2799.99"),
                120
        );

        // Flight 4: Kolkata to Hyderabad
        Flight flight4 = new Flight(
                "UK404",  // Vistara
                "Kolkata",
                "Hyderabad",
                now.plusDays(4).withHour(16).withMinute(0),
                now.plusDays(4).withHour(18).withMinute(30),
                new BigDecimal("2499.99"),
                140
        );

        // Flight 5: Hyderabad to Chennai
        Flight flight5 = new Flight(
                "G8505",  // Go First
                "Hyderabad",
                "Chennai",
                now.plusDays(5).withHour(20).withMinute(0),
                now.plusDays(5).withHour(21).withMinute(15),
                new BigDecimal("1999.99"),
                160
        );

        // save them to the DB
        flightService.saveFlight(flight1);
        flightService.saveFlight(flight2);
        flightService.saveFlight(flight3);
        flightService.saveFlight(flight4);
        flightService.saveFlight(flight5);
    }
}