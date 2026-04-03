package com.example.practicalno21;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class AddTimetableActivity extends AppCompatActivity {

    private EditText edtDay, edtSubject, edtTime, edtRemarks; // Added edtRemarks for remarks input
    private Button btnSave;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_timetable);

        edtDay = findViewById(R.id.edtDay);
        edtSubject = findViewById(R.id.edtSubject);
        edtTime = findViewById(R.id.edtTime);
        edtRemarks = findViewById(R.id.edtRemarks); // Initialize edtRemarks
        btnSave = findViewById(R.id.btnSave);
        dbHelper = new DatabaseHelper(this);

        // Save the timetable entry into SQLite Database
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String day = edtDay.getText().toString();
                String subject = edtSubject.getText().toString();
                String time = edtTime.getText().toString();
                String remarks = edtRemarks.getText().toString(); // Capture remarks input

                if (day.isEmpty() || subject.isEmpty() || time.isEmpty() || remarks.isEmpty()) { // Check if any field is empty
                    Toast.makeText(AddTimetableActivity.this, "All fields must be filled", Toast.LENGTH_SHORT).show();
                } else {
                    saveTimetable(day, subject, time, remarks); // Pass remarks to save method
                }
            }
        });
    }

    private void saveTimetable(String day, String subject, String time, String remarks) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("day", day);
        values.put("subject", subject);
        values.put("time", time);
        values.put("remarks", remarks); // Save remarks into database

        long result = db.insert("timetable", null, values);
        if (result != -1) {
            Toast.makeText(this, "Timetable Added", Toast.LENGTH_SHORT).show();
            finish(); // Close the activity and go back to Home screen
        } else {
            Toast.makeText(this, "Error adding timetable", Toast.LENGTH_SHORT).show();
        }
    }
}
