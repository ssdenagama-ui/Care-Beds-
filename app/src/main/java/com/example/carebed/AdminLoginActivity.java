package com.example.carebed;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class AdminLoginActivity extends AppCompatActivity {
    EditText emailEdt, passwordEdt;
    AppCompatButton signInButton;
    ProgressBar progressBar;
    TextView forgetPasswordTxt;
    FirebaseAuth mAuth;

    private Toast toast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        mAuth = FirebaseAuth.getInstance();
        emailEdt = findViewById(R.id.emailEdt);
        passwordEdt = findViewById(R.id.passwordEdt);
        signInButton = findViewById(R.id.signInButton);
        progressBar = findViewById(R.id.progressBar);
        forgetPasswordTxt = findViewById(R.id.forgetPasswordTxt);

        signInButton.setOnClickListener(v -> {
            String email = emailEdt.getText().toString().trim();
            String password = passwordEdt.getText().toString().trim();

            progressBar.setVisibility(View.VISIBLE);

            if (TextUtils.isEmpty(email)) {
                progressBar.setVisibility(View.GONE);
                showToast("Enter email.");
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                progressBar.setVisibility(View.GONE);
                showToast("Enter a valid email.");
                return;
            }

            if (TextUtils.isEmpty(password)) {
                progressBar.setVisibility(View.GONE);
                showToast("Enter password.");
                return;
            }

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        progressBar.setVisibility(View.GONE);
                        if (task.isSuccessful()) {
                            showToast("Sign-in successful!");
                            startActivity(new Intent(AdminLoginActivity.this, AdminDashBoardActivity.class));
                            finish();
                        } else {
                            String errorMessage = task.getException() != null ? task.getException().getMessage() : "Authentication failed.";
                            Log.e("FirebaseAuth", "Error: " + errorMessage);
                            showToast(errorMessage);
                        }
                    });
        });
    }

    private void showToast(String message) {
        if (toast != null) {
            toast.cancel();
        }
        toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        toast.show();
    }
}
