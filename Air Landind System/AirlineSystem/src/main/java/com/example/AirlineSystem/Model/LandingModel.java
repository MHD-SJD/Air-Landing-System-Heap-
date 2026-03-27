package com.example.AirlineSystem.Model;


public class LandingModel {
    private String flightNumber;
    private String airline;
    private int priority;

    public String getFlightNumber() {
        return flightNumber;
    }

    public LandingModel(String flightNumber, String airline, int priority, double fuelLevel, boolean emergency, String arrivalTime, String aircraftType, int passengers) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.priority = priority;
        this.fuelLevel = fuelLevel;
        this.emergency = emergency;
        this.arrivalTime = arrivalTime;
        this.aircraftType = aircraftType;
        this.passengers = passengers;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public boolean isEmergency() {
        return emergency;
    }

    public void setEmergency(boolean emergency) {
        this.emergency = emergency;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getAircraftType() {
        return aircraftType;
    }

    public void setAircraftType(String aircraftType) {
        this.aircraftType = aircraftType;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    private double fuelLevel;
    private boolean emergency;
    private String arrivalTime;
    private String aircraftType;
    private int passengers;
}

