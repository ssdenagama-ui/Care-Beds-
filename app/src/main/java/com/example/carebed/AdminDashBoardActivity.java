package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AdminDashBoardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dash_board);

        Button btnAdmin = findViewById(R.id.btnAdmin);
        Button btnUser = findViewById(R.id.btnUser);
        Button btnHospitals = findViewById(R.id.btnHospitals);

        // Navigate to Admin Activity
        btnAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashBoardActivity.this, AdminActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to User Activity
        btnUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashBoardActivity.this, UserActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Hospitals Activity
        btnHospitals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashBoardActivity.this, HospitalActivity.class);
                startActivity(intent);
            }
        });
    }
}
