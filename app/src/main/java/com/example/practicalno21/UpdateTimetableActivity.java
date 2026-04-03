package com.example.practicalno21;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateTimetableActivity extends AppCompatActivity {

    private EditText edtDay, edtSubject, edtTime, edtRemarks;
    private Button btnUpdate, btnDelete, btnClear;
    private DatabaseHelper dbHelper;
    private int timetableId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_timetable);

        // Initialize Views
        edtDay = findViewById(R.id.edtDay);
        edtSubject = findViewById(R.id.edtSubject);
        edtTime = findViewById(R.id.edtTime);
        edtRemarks = findViewById(R.id.edtRemarks);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnClear = findViewById(R.id.btnClear);

        dbHelper = new DatabaseHelper(this);

        // Get timetable ID from intent
        timetableId = getIntent().getIntExtra("TIMETABLE_ID", -1);

        if (timetableId != -1) {
            loadTimetableData(timetableId);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        }

        // Update timetable data when the user clicks "Update"
        btnUpdate.setOnClickListener(v -> {
            String day = edtDay.getText().toString().trim();
            String subject = edtSubject.getText().toString().trim();
            String time = edtTime.getText().toString().trim();
            String remarks = edtRemarks.getText().toString().trim();

            if (day.isEmpty() || subject.isEmpty() || time.isEmpty()) {
                Toast.makeText(UpdateTimetableActivity.this, "All fields except remarks must be filled", Toast.LENGTH_SHORT).show();
            } else {
                updateTimetable(day, subject, time, remarks);
            }
        });

        // Delete timetable data when the user clicks "Delete"
        btnDelete.setOnClickListener(v -> deleteTimetable());

        // Clear fields when the user clicks "Clear"
        btnClear.setOnClickListener(v -> clearFields());
    }

    private void loadTimetableData(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(DatabaseHelper.TABLE_TIMETABLE,
                null,
                "id=?",
                new String[]{String.valueOf(id)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            edtDay.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DAY)));
            edtSubject.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SUBJECT)));
            edtTime.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TIME)));
            edtRemarks.setText(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_REMARKS)));
            cursor.close();
        }
    }

    private void updateTimetable(String day, String subject, String time, String remarks) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_DAY, day);
        values.put(DatabaseHelper.COLUMN_SUBJECT, subject);
        values.put(DatabaseHelper.COLUMN_TIME, time);
        values.put(DatabaseHelper.COLUMN_REMARKS, remarks);

        int result = db.update(DatabaseHelper.TABLE_TIMETABLE, values, "id=?", new String[]{String.valueOf(timetableId)});
        if (result > 0) {
            Toast.makeText(this, "Timetable Updated Successfully", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to Update Timetable", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteTimetable() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DatabaseHelper.TABLE_TIMETABLE, "id=?", new String[]{String.valueOf(timetableId)});

        if (result > 0) {
            Toast.makeText(this, "Timetable Deleted", Toast.LENGTH_SHORT).show();
            finish(); // Close the activity after deletion
        } else {
            Toast.makeText(this, "Failed to Delete Timetable", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        edtDay.setText("");
        edtSubject.setText("");
        edtTime.setText("");
        edtRemarks.setText("");
    }
}
