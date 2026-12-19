package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class EditUserActivity extends AppCompatActivity {

    private StringBuilder pinBuilder = new StringBuilder();
    private TextView pinDisplayTextView;
    private EditText userNameEditText;
    private Button createUserButton;

    // Firebase Database reference
    private DatabaseReference databaseReference;

    // Firebase Auth
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_user);

        pinDisplayTextView = findViewById(R.id.pinDisplay);
        userNameEditText = findViewById(R.id.usernameInput);
        createUserButton = findViewById(R.id.btnSubmit);

        // Initialize Firebase Auth
        firebaseAuth = FirebaseAuth.getInstance();

        // Initialize Firebase Database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // Ensure user is authenticated
        if (firebaseAuth.getCurrentUser() == null) {
            Toast.makeText(this, "Not authenticated! Please sign in.", Toast.LENGTH_LONG).show();
            finish(); // Close activity if not authenticated
            return;
        }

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
        findViewById(R.id.btnClear).setOnClickListener(v -> deleteLastDigit());

        // Create user button
        createUserButton.setOnClickListener(v -> createNewUser());
    }

    private void appendDigit(String digit) {
        if (pinBuilder.length() < 5) { // Limit to 5 digits
            pinBuilder.append(digit);
            updatePinDisplay();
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

    private void createNewUser() {
        String username = userNameEditText.getText().toString().trim();
        String pin = pinBuilder.toString();

        if (username.isEmpty()) {
            Toast.makeText(this, "Please enter a username", Toast.LENGTH_SHORT).show();
            return;
        }

        if (pin.length() != 5) {
            Toast.makeText(this, "PIN must be 5 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save to Firebase
        Map<String, Object> userData = new HashMap<>();
        userData.put("username", username);
        userData.put("pin", pin);

        databaseReference.child(username).setValue(userData)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(EditUserActivity.this, "User update successfully!", Toast.LENGTH_SHORT).show();

                    // Clear fields after successful creation
                    pinBuilder.setLength(0); // Clear PIN
                    updatePinDisplay();
                    userNameEditText.setText(""); // Clear username

                    // Navigate to Admin Dashboard
                    Intent intent = new Intent(EditUserActivity.this, AdminDashBoardActivity.class);
                    startActivity(intent);
                    finish(); // Close CreateUserActivity to prevent going back
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(EditUserActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}
