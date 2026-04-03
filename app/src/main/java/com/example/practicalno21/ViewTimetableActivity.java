package com.example.practicalno21;

import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ViewTimetableActivity extends AppCompatActivity {

    private TableLayout tableTimetable;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_timetable);

        tableTimetable = findViewById(R.id.tableTimetable);
        dbHelper = new DatabaseHelper(this);

        // Load timetable data from database and populate the TableLayout
        loadTimetableData();
    }

    private void loadTimetableData() {
        // Clear the existing rows in the table before loading new data
        tableTimetable.removeAllViews();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // Query to select all timetable entries
        Cursor cursor = db.query(DatabaseHelper.TABLE_TIMETABLE,
                null, null, null, null, null, null);

        if (cursor != null) {
            // Table header row
            TableRow headerRow = new TableRow(this);
            addTextViewToRow(headerRow, "Day");
            addTextViewToRow(headerRow, "Subject");
            addTextViewToRow(headerRow, "Time");
            addTextViewToRow(headerRow, "Remarks");
            tableTimetable.addView(headerRow);

            // Iterate through each row of the cursor and populate the table
            while (cursor.moveToNext()) {
                String day = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DAY));
                String subject = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SUBJECT));
                String time = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TIME));
                String remarks = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_REMARKS));

                // Create a new TableRow
                TableRow row = new TableRow(this);
                row.setLayoutParams(new TableLayout.LayoutParams(
                        TableLayout.LayoutParams.MATCH_PARENT,
                        TableLayout.LayoutParams.WRAP_CONTENT));

                // Set the background for click interaction
                row.setBackgroundColor(getResources().getColor(android.R.color.white));
                row.setClickable(true);
                row.setFocusable(true);

                // Set click listener for row interaction
                row.setOnClickListener(v -> {
                    // Highlight selected row (For example, change the background color)
                    row.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
                });

                // Set long click listener for edit/delete options
                row.setOnLongClickListener(v -> {
                    showEditDeleteDialog(row, day, subject, time, remarks);
                    return true; // Indicates the long click has been handled
                });

                // Create TextViews for each column (Day, Subject, Time, Remarks)
                addTextViewToRow(row, day);
                addTextViewToRow(row, subject);
                addTextViewToRow(row, time);
                addTextViewToRow(row, remarks);

                // Add the TableRow to the TableLayout
                tableTimetable.addView(row);
            }
            cursor.close();
        }
    }

    private void addTextViewToRow(TableRow row, String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setPadding(8, 8, 8, 8);
        row.addView(textView);
    }

    // Show dialog for editing or deleting a row
    private void showEditDeleteDialog(TableRow row, String day, String subject, String time, String remarks) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit or Delete");
        builder.setMessage("What would you like to do?");

        builder.setPositiveButton("Edit", (dialog, which) -> {
            // Handle editing (for now, just show a Toast as a placeholder)
            Toast.makeText(ViewTimetableActivity.this, "Editing: " + day, Toast.LENGTH_SHORT).show();
            // You can replace this with actual edit functionality such as opening a dialog to edit the row details
        });

        builder.setNegativeButton("Delete", (dialog, which) -> {
            // Handle deleting the row (for now, just show a Toast as a placeholder)
            Toast.makeText(ViewTimetableActivity.this, "Deleting: " + day, Toast.LENGTH_SHORT).show();
            // You can replace this with actual delete functionality by removing the row from the database
        });

        builder.setNeutralButton("Cancel", (dialog, which) -> {
            // Dismiss the dialog if cancel is clicked
            dialog.dismiss();
        });

        builder.show();
    }
}
