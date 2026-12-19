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

public class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder> {

    private final Context context;
    private final List<Hospital> hospitalList;

    public HospitalAdapter(Context context, List<Hospital> hospitalList) {
        this.context = context;
        this.hospitalList = hospitalList;
    }

    @NonNull
    @Override
    public HospitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.hospital_item, parent, false);
        return new HospitalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HospitalViewHolder holder, int position) {
        Hospital hospital = hospitalList.get(position);
        holder.hospitalName.setText(hospital.getName());
        holder.hospitalLocation.setText(hospital.getLocation());

        // Delete button logic
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Hospital")
                    .setMessage("Are you sure you want to delete this hospital permanently?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("hospitals");
                        databaseReference.child(hospital.getId()).removeValue()
                                .addOnSuccessListener(unused -> {
                                    Toast.makeText(context, "Hospital deleted successfully!", Toast.LENGTH_SHORT).show();
                                    hospitalList.remove(position); // Remove from list
                                    notifyItemRemoved(position); // Notify RecyclerView
                                })
                                .addOnFailureListener(e -> Toast.makeText(context, "Failed to delete hospital: " + e.getMessage(), Toast.LENGTH_LONG).show());
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return hospitalList.size();
    }

    public static class HospitalViewHolder extends RecyclerView.ViewHolder {
        TextView hospitalName, hospitalLocation;
        Button btnDelete;

        public HospitalViewHolder(@NonNull View itemView) {
            super(itemView);
            hospitalName = itemView.findViewById(R.id.hospitalName);
            hospitalLocation = itemView.findViewById(R.id.hospitalLocation);
            btnDelete = itemView.findViewById(R.id.btnDelete); // Initialize delete button
        }
    }
}
