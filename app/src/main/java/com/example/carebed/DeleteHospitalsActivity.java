package com.example.carebed;

import android.os.Bundle;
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

public class DeleteHospitalsActivity extends AppCompatActivity {

    private RecyclerView hospitalsRecyclerView;
    private HospitalAdapter hospitalAdapter;
    private List<Hospital> hospitalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_hospitals);

        hospitalsRecyclerView = findViewById(R.id.hospitalsRecyclerView);
        hospitalsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        hospitalList = new ArrayList<>();
        hospitalAdapter = new HospitalAdapter(this, hospitalList);
        hospitalsRecyclerView.setAdapter(hospitalAdapter);

        fetchHospitals();
    }

    private void fetchHospitals() {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("hospitals");
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                hospitalList.clear();
                for (DataSnapshot hospitalSnapshot : snapshot.getChildren()) {
                    String id = hospitalSnapshot.getKey();
                    String name = hospitalSnapshot.child("name").getValue(String.class);
                    String location = hospitalSnapshot.child("location").getValue(String.class);
                    String beds = hospitalSnapshot.child("beds").getValue(String.class);

                    if (id != null && name != null && location != null) {
                        Hospital hospital = new Hospital(id, name, location, beds);
                        hospitalList.add(hospital);
                    }
                }
                hospitalAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DeleteHospitalsActivity.this, "Failed to fetch hospitals: " + error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
