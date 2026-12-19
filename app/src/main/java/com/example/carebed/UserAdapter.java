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

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private final Context context;
    private final List<User> userList;

    public UserAdapter(Context context, List<User> userList) {
        this.context = context;
        this.userList = userList;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.user_item, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserAdapter.UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.userName.setText(user.getName());
        holder.userPin.setText(user.getPin());

        holder.btnDelete.setOnClickListener(v -> {
            // Show confirmation dialog
            new AlertDialog.Builder(context)
                    .setTitle("Delete User")
                    .setMessage("Are you sure you want to delete this account permanently?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("users");
                        databaseReference.child(user.getId()).removeValue()
                                .addOnSuccessListener(unused -> {
                                    Toast.makeText(context, "User deleted successfully!", Toast.LENGTH_SHORT).show();
                                    userList.remove(position); // Remove item from list
                                    notifyItemRemoved(position); // Notify RecyclerView
                                })
                                .addOnFailureListener(e -> Toast.makeText(context, "Failed to delete user: " + e.getMessage(), Toast.LENGTH_LONG).show());
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView userName, userPin;
        Button btnDelete; // Fixed: Correctly initialize btnDelete as a Button

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            userName = itemView.findViewById(R.id.userName);
            userPin = itemView.findViewById(R.id.userPin);
            btnDelete = itemView.findViewById(R.id.btnDelete); // Initialize btnDelete here
        }
    }
}
