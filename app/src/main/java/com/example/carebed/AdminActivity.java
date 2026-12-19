package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        Button btnAddAdmin = findViewById(R.id.btnAddAdmin);
        Button btnEditAdmin = findViewById(R.id.btnEditAdmin);
        Button btnDeleteAdmin = findViewById(R.id.btnDeleteAdmin);

        // Navigate to Add Admin Activity
        btnAddAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, AddAdminActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Edit Admin Activity
        btnEditAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, EditAdminActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Delete Admin Activity
        btnDeleteAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, DeleteAdminActivity.class);
                startActivity(intent);

            }
        });
    }
}
