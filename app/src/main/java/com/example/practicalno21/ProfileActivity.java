package com.example.practicalno21;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageView imgProfilePic;
    private TextView tvUsername, tvEmail;
    private Button btnEditProfile, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        // Initialize UI components
        imgProfilePic = findViewById(R.id.imgProfilePic);
        tvUsername = findViewById(R.id.tvUsername);
        tvEmail = findViewById(R.id.tvEmail);

        btnLogout = findViewById(R.id.btnLogout);

        // Load user data from SharedPreferences
        loadUserData();

        // Handle edit profile button click
        //btnEditProfile.setOnClickListener(new View.OnClickListener() {
           // @Override
           // public void onClick(View v) {
                // Open Edit Profile Activity (Create if needed)
           //     Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
           //     startActivity(intent);
            //}
     //   });

        // Handle logout button click
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logoutUser();
            }
        });

        // Handle profile picture click
        imgProfilePic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Change Profile Picture Clicked", Toast.LENGTH_SHORT).show();
                // Add logic to change profile picture (Optional)
            }
        });
    }

    // Load user data from SharedPreferences
    private void loadUserData() {
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "Shrikant More");
        String email = sharedPreferences.getString("email", "shrikantmore3896@gmail.com");

        tvUsername.setText("Username: " + username);
        tvEmail.setText("Email: " + email);
    }

    // Logout the user
    private void logoutUser() {
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear(); // Clear all stored data
        editor.apply();

        // Redirect to LoginActivity
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear back stack
        startActivity(intent);
        finish(); // Finish current activity
    }
}
