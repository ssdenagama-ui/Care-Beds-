package com.example.carebed;

public class Hospital {
    private String id;
    private String name;
    private String location;
    private String beds;

    public Hospital() {
        // Default constructor required for calls to DataSnapshot.getValue(Hospital.class)
    }

    public Hospital(String id, String name, String location, String beds) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.beds = beds;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getBeds() {
        return beds;
    }
}
