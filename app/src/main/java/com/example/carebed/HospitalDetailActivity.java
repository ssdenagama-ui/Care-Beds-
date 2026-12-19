package com.example.carebed;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class HospitalDetailActivity extends AppCompatActivity {

    private TextView hospitalName, availableBeds, bookedBeds;
    private Button btnBookBed, btnVacateBed;

    private String hospitalId;
    private DatabaseReference hospitalRef;

    private int currentAvailableBeds = 0;
    private int currentBookedBeds = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital_detail);

        hospitalName = findViewById(R.id.hospitalName);
        availableBeds = findViewById(R.id.availableBeds);
        bookedBeds = findViewById(R.id.bookedBeds);
        btnBookBed = findViewById(R.id.btnBookBed);
        btnVacateBed = findViewById(R.id.btnVacantBed);

        hospitalId = getIntent().getStringExtra("hospitalId");
        String name = getIntent().getStringExtra("hospitalName");
        hospitalName.setText(name);

        hospitalRef = FirebaseDatabase.getInstance().getReference("hospitals").child(hospitalId);

        // Fetch hospital details from Firebase
        fetchHospitalDetails();

        btnBookBed.setOnClickListener(v -> bookBed());
        btnVacateBed.setOnClickListener(v -> vacateBed());
    }

    private void fetchHospitalDetails() {
        hospitalRef.get().addOnSuccessListener(snapshot -> {
            if (snapshot.exists()) {
                currentAvailableBeds = snapshot.child("availableBeds").getValue(Integer.class);
                currentBookedBeds = snapshot.child("bookedBeds").getValue(Integer.class);

                availableBeds.setText("Available Beds: " + currentAvailableBeds);
                bookedBeds.setText("Booked Beds: " + currentBookedBeds);
            }
        }).addOnFailureListener(e -> Toast.makeText(this, "Failed to fetch data: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void bookBed() {
        if (currentAvailableBeds > 0) {
            currentAvailableBeds--;
            currentBookedBeds++;

            hospitalRef.child("availableBeds").setValue(currentAvailableBeds);
            hospitalRef.child("bookedBeds").setValue(currentBookedBeds);

            availableBeds.setText("Available Beds: " + currentAvailableBeds);
            bookedBeds.setText("Booked Beds: " + currentBookedBeds);

            Toast.makeText(this, "Bed booked successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No available beds!", Toast.LENGTH_SHORT).show();
        }
    }

    private void vacateBed() {
        if (currentBookedBeds > 0) {
            currentAvailableBeds++;
            currentBookedBeds--;

            hospitalRef.child("availableBeds").setValue(currentAvailableBeds);
            hospitalRef.child("bookedBeds").setValue(currentBookedBeds);

            availableBeds.setText("Available Beds: " + currentAvailableBeds);
            bookedBeds.setText("Booked Beds: " + currentBookedBeds);

            Toast.makeText(this, "Bed vacated successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No booked beds to vacate!", Toast.LENGTH_SHORT).show();
        }
    }
}
