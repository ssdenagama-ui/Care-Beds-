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

import com.example.carebed.databinding.ActivityChooseDashBoardBinding;
import com.example.carebed.databinding.ActivityChooseWindowBinding;
import com.example.carebed.databinding.ActivityWelcomeBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class ChooseDashBoardActivity extends AppCompatActivity {
    FirebaseAuth mAuth;
    FirebaseDatabase databse;
  ActivityChooseDashBoardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding= ActivityChooseDashBoardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding=ActivityChooseDashBoardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databse= FirebaseDatabase.getInstance();
        mAuth= FirebaseAuth.getInstance();

        setVaribale();
        getWindow().setStatusBarColor(Color.parseColor("#000000"));


    }

    private void setVaribale() {
        if (binding.adminButton != null){
            binding.adminButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(ChooseDashBoardActivity.this, AdminDashBoardActivity.class));
                }
            });
        }
        else {
            Log.e(TAG,"adminButtonn is null");
        }
        if (binding.userButton != null){
            binding.userButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(ChooseDashBoardActivity.this, UserDashBoardActivity.class));
                }
            });
        }
        else {
            Log.e(TAG,"userButton is null");
        }
    }


}





