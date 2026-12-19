package com.example.carebed;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class EditHospitalsActivity extends AppCompatActivity {

    private EditText hospitalNameInput, hospitalLocationInput, hospitalBedsInput;
    private Button btnAddHospital;

    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_hospitals);

        // Initialize Firebase Database
        databaseReference = FirebaseDatabase.getInstance().getReference("hospitals");

        // Connect XML views
        hospitalNameInput = findViewById(R.id.hospitalNameInput);
        hospitalLocationInput = findViewById(R.id.hospitalLocationInput);
        hospitalBedsInput = findViewById(R.id.hospitalBedsInput);
        btnAddHospital = findViewById(R.id.btnAddHospital);

        // Set button click listener
        btnAddHospital.setOnClickListener(v -> addHospital());
    }

    private void addHospital() {
        String hospitalName = hospitalNameInput.getText().toString().trim();
        String hospitalLocation = hospitalLocationInput.getText().toString().trim();
        String hospitalBeds = hospitalBedsInput.getText().toString().trim();

        // Validate input
        if (TextUtils.isEmpty(hospitalName)) {
            hospitalNameInput.setError("Hospital name is required!");
            return;
        }

        if (TextUtils.isEmpty(hospitalLocation)) {
            hospitalLocationInput.setError("Hospital location is required!");
            return;
        }

        if (TextUtils.isEmpty(hospitalBeds)) {
            hospitalBedsInput.setError("Number of beds is required!");
            return;
        }

        // Generate unique ID for hospital
        String hospitalId = databaseReference.push().getKey();

        // Save hospital to Firebase
        if (hospitalId != null) {
            Hospital hospital = new Hospital(hospitalId, hospitalName, hospitalLocation, hospitalBeds);
            databaseReference.child(hospitalId).setValue(hospital)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(EditHospitalsActivity.this, "Hospital updated successfully!", Toast.LENGTH_SHORT).show();
                        clearFields();
                    })
                    .addOnFailureListener(e -> Toast.makeText(EditHospitalsActivity.this, "Failed to update hospital: " + e.getMessage(), Toast.LENGTH_LONG).show());
        }
    }

    private void clearFields() {
        hospitalNameInput.setText("");
        hospitalLocationInput.setText("");
        hospitalBedsInput.setText("");
    }

    // Hospital model class
    public static class Hospital {
        public String id;
        public String name;
        public String location;
        public String beds;

        public Hospital() {
            // Default constructor required for Firebase
        }

        public Hospital(String id, String name, String location, String beds) {
            this.id = id;
            this.name = name;
            this.location = location;
            this.beds = beds;
        }
    }
}
