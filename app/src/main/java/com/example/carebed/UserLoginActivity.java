package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class UserLoginActivity extends AppCompatActivity {

    private StringBuilder pinBuilder = new StringBuilder();
    private TextView pinDisplayTextView;

    // Firebase Database reference
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_login);

        pinDisplayTextView = findViewById(R.id.pinDisplayTextView);

        // Initialize Firebase Database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // Numeric button click listeners
        findViewById(R.id.btn1).setOnClickListener(v -> appendDigit("1"));
        findViewById(R.id.btn2).setOnClickListener(v -> appendDigit("2"));
        findViewById(R.id.btn3).setOnClickListener(v -> appendDigit("3"));
        findViewById(R.id.btn4).setOnClickListener(v -> appendDigit("4"));
        findViewById(R.id.btn5).setOnClickListener(v -> appendDigit("5"));
        findViewById(R.id.btn6).setOnClickListener(v -> appendDigit("6"));
        findViewById(R.id.btn7).setOnClickListener(v -> appendDigit("7"));
        findViewById(R.id.btn8).setOnClickListener(v -> appendDigit("8"));
        findViewById(R.id.btn9).setOnClickListener(v -> appendDigit("9"));
        findViewById(R.id.btn0).setOnClickListener(v -> appendDigit("0"));

        // Delete button
        findViewById(R.id.btnDelete).setOnClickListener(v -> deleteLastDigit());
    }

    private void appendDigit(String digit) {
        if (pinBuilder.length() < 5) { // Limit to 5 digits
            pinBuilder.append(digit);
            updatePinDisplay();

            // Check if 5 digits are entered
            if (pinBuilder.length() == 5) {
                verifyPin(pinBuilder.toString());
            }
        }
    }

    private void deleteLastDigit() {
        if (pinBuilder.length() > 0) {
            pinBuilder.deleteCharAt(pinBuilder.length() - 1);
            updatePinDisplay();
        }
    }

    private void updatePinDisplay() {
        StringBuilder display = new StringBuilder();
        for (int i = 0; i < pinBuilder.length(); i++) {
            display.append("• ");
        }
        pinDisplayTextView.setText(display.toString().trim());
    }

    private void verifyPin(String enteredPin) {
        // Check the entered PIN against Firebase
        databaseReference.orderByChild("pin").equalTo(enteredPin).get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                DataSnapshot snapshot = task.getResult();
                if (snapshot.exists()) {
                    // User found, PIN is valid
                    for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                        String username = userSnapshot.child("username").getValue(String.class);

                        // Show the username and proceed to the next activity
                        Toast.makeText(UserLoginActivity.this, "Login Successful! Welcome, " + username, Toast.LENGTH_SHORT).show();

                        // Store the username in shared preferences or pass it to the next activity
                        Intent intent = new Intent(UserLoginActivity.this,UserDashBoardActivity.class);
                        intent.putExtra("username", username); // Pass username to the next activity
                        startActivity(intent);
                        finish();
                    }
                } else {
                    // PIN is invalid
                    Toast.makeText(UserLoginActivity.this, "Invalid PIN!", Toast.LENGTH_SHORT).show();
                    pinBuilder.setLength(0); // Clear the entered PIN
                    updatePinDisplay();
                }
            } else {
                // Database Error
                Toast.makeText(UserLoginActivity.this, "Database Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
