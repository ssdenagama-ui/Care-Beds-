package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HospitalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital);

        Button btnAddAdmin = findViewById(R.id.btnAddHospitals);
        Button btnEditAdmin = findViewById(R.id.btnEditHospitals);
        Button btnDeleteAdmin = findViewById(R.id.btnDeleteHospitals);

        // Navigate to Add Admin Activity
        btnAddAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HospitalActivity.this, AddHospitalsActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Edit Admin Activity
        btnEditAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HospitalActivity.this, EditHospitalsActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Delete Admin Activity
        btnDeleteAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HospitalActivity.this, DeleteHospitalsActivity.class);
                startActivity(intent);

            }
        });
    }
}
