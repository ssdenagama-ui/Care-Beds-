package com.example.carebed;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.carebed.databinding.ActivityWelcomeBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class WelcomeActivity extends AppCompatActivity {
    FirebaseAuth mAuth;
    FirebaseDatabase databse;
    ActivityWelcomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       binding= ActivityWelcomeBinding.inflate(getLayoutInflater());
       setContentView(binding.getRoot());

       binding=ActivityWelcomeBinding.inflate(getLayoutInflater());
       setContentView(binding.getRoot());

       databse= FirebaseDatabase.getInstance();
       mAuth= FirebaseAuth.getInstance();

       setVaribale();
       getWindow().setStatusBarColor(Color.parseColor("#000000"));


        }

    private void setVaribale() {
        if (binding.getStartButton != null){
            binding.getStartButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(WelcomeActivity.this, ChooseWindowActivity.class));
                }
            });
        }
        else {
            Log.e(TAG,"getStartButton is null");
        }
    }


    }
