package com.example.practicalno21;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private Button btnAddTimetable, btnViewTimetable, btnUpdateTimetable, btnDeleteTimetable, btnProfile, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnAddTimetable = findViewById(R.id.btnAddTimetable);
        btnViewTimetable = findViewById(R.id.btnViewTimetable);
        btnUpdateTimetable = findViewById(R.id.btnUpdateTimetable1);
        btnDeleteTimetable = findViewById(R.id.btnDeleteTimetable1);
        btnProfile = findViewById(R.id.btnProfile1);
        btnLogout = findViewById(R.id.btnLogout);

        // Add Timetable Button
        btnAddTimetable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, AddTimetableActivity.class);
                startActivity(intent);
            }
        });

        // View Timetable Button
        btnViewTimetable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ViewTimetableActivity.class);
                startActivity(intent);
            }
        });

        // Update Timetable Button
        btnUpdateTimetable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, UpdateTimetableActivity.class);
                startActivity(intent);
            }
        });

        // Delete Timetable Button
        btnDeleteTimetable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, DeleteTimetableActivity.class);
                startActivity(intent);
            }
        });

        // Profile Button
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });

        // Logout Button
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement Logout functionality here, e.g., clear session or redirect to login activity
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Close the current activity
            }
        });
    }
}
