package com.example.AirlineSystem.Controller;


import com.example.AirlineSystem.Model.LandingModel;
import com.example.AirlineSystem.Service.LandingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/landing")
@CrossOrigin
public class LandingController {
    @Autowired
    private LandingService service;

    // Add aircraft
    @PostMapping("/add")
    public String addAircraft(@RequestBody LandingModel aircraft) {
        service.addAircraft(aircraft);
        return "Aircraft added successfully!";
    }

    // Get next aircraft
    @GetMapping("/next")
    public LandingModel getNext() {
        if (service.isEmpty()) {
            throw new RuntimeException("No aircraft in queue!");
        }
        return service.getNextAircraft();
    }

    // Land aircraft
    @DeleteMapping("/land")
    public LandingModel landAircraft() {
        if (service.isEmpty()) {
            throw new RuntimeException("No aircraft to land!");
        }
        return service.landAircraft();
    }

    // View queue
    @GetMapping("/all")
    public List<LandingModel> getAll() {
        return service.getAllAircraft();
    }
}

