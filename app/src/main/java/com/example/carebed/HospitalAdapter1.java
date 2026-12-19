package com.example.carebed;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class HospitalAdapter1 extends RecyclerView.Adapter<HospitalAdapter1.HospitalViewHolder> {

    private final Context context;
    private final List<Hospital1> hospitalList;

    public HospitalAdapter1(Context context, List<Hospital1> hospitalList) {
        this.context = context;
        this.hospitalList = hospitalList;
    }

    @NonNull
    @Override
    public HospitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.hospital_item1, parent, false);
        return new HospitalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HospitalViewHolder holder, int position) {
        Hospital1 hospital = hospitalList.get(position);

        holder.hospitalName.setText(hospital.getName());
        holder.availableBeds.setText("Available Beds: " + hospital.getAvailableBeds());
        holder.vacantBeds.setText("Booked Beds: " + hospital.getVacantBeds());

        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("hospitals");

        // Book Bed Button
        holder.btnBookBed.setOnClickListener(v -> {
            if (hospital.getAvailableBeds() > 0) {
                int newAvailableBeds = hospital.getAvailableBeds() - 1;
                int newBookedBeds = hospital.getVacantBeds() + 1;

                // Update the hospital in Firebase
                databaseReference.child(hospital.getId()).child("availableBeds").setValue(newAvailableBeds);
                databaseReference.child(hospital.getId()).child("bookedBeds").setValue(newBookedBeds)
                        .addOnSuccessListener(unused -> {
                            hospital.setAvailableBeds(newAvailableBeds);
                            hospital.setVacantBeds(newBookedBeds);
                            notifyItemChanged(position);
                            Toast.makeText(context, "Bed booked successfully!", Toast.LENGTH_SHORT).show();
                        })
                        .addOnFailureListener(e -> Toast.makeText(context, "Failed to book bed: " + e.getMessage(), Toast.LENGTH_LONG).show());
            } else {
                Toast.makeText(context, "No beds available to book!", Toast.LENGTH_SHORT).show();
            }
        });

        // Vacant Bed Button
        holder.btnVacantBed.setOnClickListener(v -> {
            if (hospital.getVacantBeds() > 0) {
                int newAvailableBeds = hospital.getAvailableBeds() + 1;
                int newBookedBeds = hospital.getVacantBeds() - 1;

                // Update the hospital in Firebase
                databaseReference.child(hospital.getId()).child("availableBeds").setValue(newAvailableBeds);
                databaseReference.child(hospital.getId()).child("bookedBeds").setValue(newBookedBeds)
                        .addOnSuccessListener(unused -> {
                            hospital.setAvailableBeds(newAvailableBeds);
                            hospital.setVacantBeds(newBookedBeds);
                            notifyItemChanged(position);
                            Toast.makeText(context, "Bed vacated successfully!", Toast.LENGTH_SHORT).show();
                        })
                        .addOnFailureListener(e -> Toast.makeText(context, "Failed to vacate bed: " + e.getMessage(), Toast.LENGTH_LONG).show());
            } else {
                Toast.makeText(context, "No booked beds to vacate!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return hospitalList.size();
    }

    public static class HospitalViewHolder extends RecyclerView.ViewHolder {
        TextView hospitalName, availableBeds, vacantBeds;
        Button btnBookBed, btnVacantBed;

        public HospitalViewHolder(@NonNull View itemView) {
            super(itemView);
            hospitalName = itemView.findViewById(R.id.hospitalName); // Check for matching ID
            availableBeds = itemView.findViewById(R.id.availableBeds); // Check for matching ID
            vacantBeds = itemView.findViewById(R.id.vacantBeds); // Check for matching ID
            btnBookBed = itemView.findViewById(R.id.btnBookBed); // Check for matching ID
            btnVacantBed = itemView.findViewById(R.id.btnVacantBed); // Check for matching ID
        }
    }

}
