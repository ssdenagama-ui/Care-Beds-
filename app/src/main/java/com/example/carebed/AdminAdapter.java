package com.example.carebed;

import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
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

public class AdminAdapter extends RecyclerView.Adapter<AdminAdapter.AdminViewHolder> {

    private final Context context;
    private final List<Admin> adminList;

    public AdminAdapter(Context context, List<Admin> adminList) {
        this.context = context;
        this.adminList = adminList;
    }

    @NonNull
    @Override
    public AdminViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.admin_item, parent, false);
        return new AdminViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull AdminViewHolder holder, int position) {
        Admin admin = adminList.get(position);
        holder.adminName.setText(admin.getName());
        holder.adminEmail.setText(admin.getEmail());

        if (holder.btnDelete == null) {
            Log.e("AdminAdapter", "Button is null!");
        } else {
            holder.btnDelete.setOnClickListener(v -> {
                // Show confirmation dialog
                new AlertDialog.Builder(context)
                        .setTitle("Delete Admin")
                        .setMessage("Are you sure you want to delete this account permanently?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("Admin");
                            databaseReference.child(admin.getId()).removeValue()
                                    .addOnSuccessListener(unused -> {
                                        Toast.makeText(context, "Admin deleted successfully!", Toast.LENGTH_SHORT).show();
                                        adminList.remove(position); // Remove item from list
                                        notifyItemRemoved(position); // Notify RecyclerView
                                    })
                                    .addOnFailureListener(e -> Toast.makeText(context, "Failed to delete admin: " + e.getMessage(), Toast.LENGTH_LONG).show());
                        })
                        .setNegativeButton("No", null)
                        .show();
            });
        }
    }

    @Override
    public int getItemCount() {
        return adminList.size();
    }

    public static class AdminViewHolder extends RecyclerView.ViewHolder {
        TextView adminName, adminEmail;
        Button btnDelete;

        public AdminViewHolder(@NonNull View itemView) {
            super(itemView);
            adminName = itemView.findViewById(R.id.adminName);
            adminEmail = itemView.findViewById(R.id.adminEmail);
            btnDelete = itemView.findViewById(R.id.btnDelete); // Ensure this matches the ID in admin_item.xml
        }
    }

}
