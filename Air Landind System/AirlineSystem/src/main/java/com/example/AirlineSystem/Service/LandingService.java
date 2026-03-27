package com.example.AirlineSystem.Service;

import com.example.AirlineSystem.Model.LandingModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@Service
public class LandingService {
    private PriorityQueue<LandingModel> heap;

    public LandingService() {
        heap = new PriorityQueue<>((a, b) -> calculatePriority(b) - calculatePriority(a));
    }

    // Priority calculation
    private int calculatePriority(LandingModel a) {
        int score = a.getPriority();

        if (a.isEmergency()) score += 100;
        if (a.getFuelLevel() < 30) score += 50;

        return score;
    }

    // Add aircraft
    public void addAircraft(LandingModel aircraft) {
        heap.add(aircraft);
    }

    // Get highest priority
    public LandingModel getNextAircraft() {
        return heap.peek();
    }

    // Remove aircraft (land)
    public LandingModel landAircraft() {
        return heap.poll();
    }

    // View all aircraft (sorted)
    public List<LandingModel> getAllAircraft() {
        List<LandingModel> list = new ArrayList<>(heap);
        list.sort((a, b) -> calculatePriority(b) - calculatePriority(a));
        return list;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }
}
