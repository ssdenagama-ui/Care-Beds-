package com.example.carebed;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class EditAdminActivity extends AppCompatActivity {

    private EditText adminNameInput, adminUsernameInput, adminPasswordInput;
    private Button saveButton;

    private DatabaseReference databaseReference;

    private String adminId = "adminUniqueId123"; // Replace with the actual admin ID to edit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_admin);

        // Initialize Firebase Database Reference
        databaseReference = FirebaseDatabase.getInstance().getReference("Admin");

        // Initialize Views
        adminNameInput = findViewById(R.id.adminNameInput);
        adminUsernameInput = findViewById(R.id.adminEmailInput);
        adminPasswordInput = findViewById(R.id.adminPasswordInput);
        saveButton = findViewById(R.id.okButton);

        // Fetch and Display Admin Data
        fetchAdminData();

        // Save Button Click Listener
        saveButton.setOnClickListener(v -> saveAdminDetails());
    }

    private void fetchAdminData() {
        databaseReference.child(adminId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Populate input fields with current data
                    String name = snapshot.child("name").getValue(String.class);
                    String username = snapshot.child("email").getValue(String.class);
                    String password = snapshot.child("password").getValue(String.class);

                    adminNameInput.setText(name);
                    adminUsernameInput.setText(username);
                    adminPasswordInput.setText(password);
                } else {
                    Toast.makeText(EditAdminActivity.this, "Admin data not found!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(EditAdminActivity.this, "Failed to fetch admin data: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveAdminDetails() {
        // Get input values
        String name = adminNameInput.getText().toString().trim();
        String username = adminUsernameInput.getText().toString().trim();
        String password = adminPasswordInput.getText().toString().trim();

        // Validate inputs
        if (TextUtils.isEmpty(name)) {
            adminNameInput.setError("Name is required!");
            return;
        }
        if (TextUtils.isEmpty(username)) {
            adminUsernameInput.setError("Username is required!");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            adminPasswordInput.setError("Password is required!");
            return;
        }

        // Update admin data in the database
        databaseReference.child(adminId).child("name").setValue(name);
        databaseReference.child(adminId).child("email").setValue(username);
        databaseReference.child(adminId).child("password").setValue(password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(EditAdminActivity.this, "Admin details updated successfully!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(EditAdminActivity.this, "Failed to update admin details!", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
