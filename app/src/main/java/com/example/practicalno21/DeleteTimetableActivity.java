package com.example.practicalno21;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DeleteTimetableActivity extends AppCompatActivity {

    private TextView tvDay, tvSubject, tvTime;
    private Button btnConfirmDelete, btnCancelDelete;
    private DatabaseHelper dbHelper;
    private String loggedInUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_timetable);

        // Initialize views
        tvDay = findViewById(R.id.tvDay);
        tvSubject = findViewById(R.id.tvSubject);
        tvTime = findViewById(R.id.tvTime);
        btnConfirmDelete = findViewById(R.id.btnConfirmDelete);
        btnCancelDelete = findViewById(R.id.btnCancelDelete);

        dbHelper = new DatabaseHelper(this);

        // Get logged-in username from intent
        loggedInUsername = getIntent().getStringExtra("USERNAME");

        // Get timetable details to display
        Intent intent = getIntent();
        String day = intent.getStringExtra("DAY");
        String subject = intent.getStringExtra("SUBJECT");
        String time = intent.getStringExtra("TIME");

        tvDay.setText(day);
        tvSubject.setText(subject);
        tvTime.setText(time);

        btnConfirmDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbHelper.deleteTimetable(day, subject, time, loggedInUsername);
                Toast.makeText(DeleteTimetableActivity.this, "Timetable deleted successfully!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnCancelDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
