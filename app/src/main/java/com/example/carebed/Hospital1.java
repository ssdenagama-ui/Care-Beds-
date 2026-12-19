package com.example.carebed;

public class Hospital1 {
    private String id;
    private String name;
    private int availableBeds;
    private int bookedBeds;
    private int vacantBeds;

    // Default constructor (required for Firebase)
    public Hospital1() {
    }

    // Constructor with id, name, availableBeds, and bookedBeds
    public Hospital1(String id, String name, int availableBeds, int bookedBeds) {
        this.id = id;
        this.name = name;
        this.availableBeds = availableBeds;
        this.bookedBeds = bookedBeds;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAvailableBeds() {
        return availableBeds;
    }
    public int getVacantBeds() {
        return vacantBeds;
    }

    public void setAvailableBeds(int availableBeds) {
        this.availableBeds = availableBeds;
    }
    public void setVacantBeds(int availableBeds) {
        this.vacantBeds = availableBeds;
    }

    public int getBookedBeds() {
        return bookedBeds;
    }

    public void setBookedBeds(int bookedBeds) {
        this.bookedBeds = bookedBeds;
    }
}
