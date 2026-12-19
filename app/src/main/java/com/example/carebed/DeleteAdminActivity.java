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

public class DeleteAdminActivity extends AppCompatActivity {

    private RecyclerView adminRecyclerView;
    private AdminAdapter adminAdapter;
    private List<Admin> adminList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_admin);

        adminRecyclerView = findViewById(R.id.adminRecyclerView);
        adminRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        adminList = new ArrayList<>();
        adminAdapter = new AdminAdapter(this, adminList);
        adminRecyclerView.setAdapter(adminAdapter);

        // Fetch admin data from Firebase
        fetchAdmins();
    }

    private void fetchAdmins() {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("Admin");
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                adminList.clear();
                for (DataSnapshot adminSnapshot : snapshot.getChildren()) {
                    String id = adminSnapshot.getKey();
                    String name = adminSnapshot.child("name").getValue(String.class);
                    String email = adminSnapshot.child("email").getValue(String.class);

                    Admin admin = new Admin(id, name, email);
                    adminList.add(admin);
                }
                adminAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DeleteAdminActivity.this, "Failed to fetch admins: " + error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
