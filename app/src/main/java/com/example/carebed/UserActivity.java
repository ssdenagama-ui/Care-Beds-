package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class UserActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        Button btnAddAdmin = findViewById(R.id.btnAddUser);
        Button btnEditAdmin = findViewById(R.id.btnEditUser);
        Button btnDeleteAdmin = findViewById(R.id.btnDeleteUser);

        // Navigate to Add Admin Activity
        btnAddAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserActivity.this, AddUserActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Edit Admin Activity
        btnEditAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserActivity.this, EditUserActivity.class);
                startActivity(intent);
            }
        });

        // Navigate to Delete Admin Activity
        btnDeleteAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserActivity.this, DeleteUserActivity.class);
                startActivity(intent);

            }
        });
    }
}
