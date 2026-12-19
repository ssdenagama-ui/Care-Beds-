package com.example.carebed;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class UserDashBoardActivity extends AppCompatActivity {

    private RecyclerView hospitalRecyclerView;
    private HospitalAdapter1 hospitalAdapter1;
    private List<Hospital1> hospitalList;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dash_board);

        // Initialize RecyclerView and List
        hospitalRecyclerView = findViewById(R.id.hospitalRecyclerView);
        hospitalRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        hospitalList = new ArrayList<>();
        hospitalAdapter1 = new HospitalAdapter1(this, hospitalList);
        hospitalRecyclerView.setAdapter(hospitalAdapter1);

        // Firebase Database Reference
        databaseReference = FirebaseDatabase.getInstance().getReference("hospitals");

        // Fetch hospital data from Firebase
        fetchHospitals();
    }

    private void fetchHospitals() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                hospitalList.clear();
                for (DataSnapshot hospitalSnapshot : snapshot.getChildren()) {
                    String id = hospitalSnapshot.getKey();
                    String name = hospitalSnapshot.child("name").getValue(String.class);
                    Long availableBedsLong = hospitalSnapshot.child("availableBeds").getValue(Long.class);
                    Long bookedBedsLong = hospitalSnapshot.child("bookedBeds").getValue(Long.class);

                    // Add debug logs
                    Log.d("FetchHospitals", "Hospital ID: " + id);
                    Log.d("FetchHospitals", "Name: " + name);
                    Log.d("FetchHospitals", "Available Beds: " + availableBedsLong);
                    Log.d("FetchHospitals", "Booked Beds: " + bookedBedsLong);

                    if (id != null && name != null && availableBedsLong != null && bookedBedsLong != null) {
                        hospitalList.add(new Hospital1(id, name, availableBedsLong.intValue(), bookedBedsLong.intValue()));
                    }
                }
                hospitalAdapter1.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("FetchHospitals", "Database Error: " + error.getMessage());
            }
        });
    }




}
