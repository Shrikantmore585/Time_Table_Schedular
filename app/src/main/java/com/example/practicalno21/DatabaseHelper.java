package com.example.practicalno21;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TimetableDB";
    private static final int DATABASE_VERSION = 3;  // Increment the version number to trigger upgrade

    // Timetable table
    public static final String TABLE_TIMETABLE = "timetable";
    public static final String COLUMN_TIMETABLE_ID = "id";
    public static final String COLUMN_DAY = "day";
    public static final String COLUMN_SUBJECT = "subject";
    public static final String COLUMN_TIME = "time";
    public static final String COLUMN_TIMETABLE_USERNAME = "username";  // Timetable column for username
    public static final String COLUMN_REMARKS = "remarks";  // Timetable column for remarks

    // Users table for Registration and Login
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_USER_ID = "user_id";
    public static final String COLUMN_USER_USERNAME = "username";  // Users table column for username
    public static final String COLUMN_USER_PASSWORD = "password";  // Users table column for password

    // SQL statement to create timetable table
    private static final String TABLE_TIMETABLE_CREATE =
            "CREATE TABLE " + TABLE_TIMETABLE + " (" +
                    COLUMN_TIMETABLE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_DAY + " TEXT, " +
                    COLUMN_SUBJECT + " TEXT, " +
                    COLUMN_TIME + " TEXT, " +
                    COLUMN_TIMETABLE_USERNAME + " TEXT, " +
                    COLUMN_REMARKS + " TEXT);";  // Added remarks column

    // SQL statement to create users table
    private static final String TABLE_USERS_CREATE =
            "CREATE TABLE " + TABLE_USERS + " (" +
                    COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_USER_USERNAME + " TEXT, " +
                    COLUMN_USER_PASSWORD + " TEXT);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create both tables
        db.execSQL(TABLE_TIMETABLE_CREATE);
        db.execSQL(TABLE_USERS_CREATE);

        // Insert pre-defined users into the database for testing
        db.execSQL("INSERT INTO " + TABLE_USERS + " (" + COLUMN_USER_USERNAME + ", " + COLUMN_USER_PASSWORD + ") VALUES ('user1', 'pass1')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " (" + COLUMN_USER_USERNAME + ", " + COLUMN_USER_PASSWORD + ") VALUES ('user2', 'pass2')");
        db.execSQL("INSERT INTO " + TABLE_USERS + " (" + COLUMN_USER_USERNAME + ", " + COLUMN_USER_PASSWORD + ") VALUES ('user3', 'pass3')");

        // Insert new user "Shrikant" with password "shri123"
        db.execSQL("INSERT INTO " + TABLE_USERS + " (" + COLUMN_USER_USERNAME + ", " + COLUMN_USER_PASSWORD + ") VALUES ('Shrikant', 'shri123')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 3) {  // Version check to add remarks column only when upgrading from older versions
            // Add the remarks column if not already present
            db.execSQL("ALTER TABLE " + TABLE_TIMETABLE + " ADD COLUMN " + COLUMN_REMARKS + " TEXT;");
        }
    }

    // Add timetable entry with username and remarks
    public void addTimetable(String day, String subject, String time, String username, String remarks) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DAY, day);
        values.put(COLUMN_SUBJECT, subject);
        values.put(COLUMN_TIME, time);
        values.put(COLUMN_TIMETABLE_USERNAME, username);
        values.put(COLUMN_REMARKS, remarks);  // Save remarks into database

        long result = db.insert(TABLE_TIMETABLE, null, values);
        db.close();
    }

    // Method to get all timetables for a specific user
    public Cursor getTimetablesByUser(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_TIMETABLE, null, COLUMN_TIMETABLE_USERNAME + " = ?",
                new String[]{username}, null, null, null);
    }

    // Method to delete a timetable by user and specific timetable details
    public void deleteTimetable(String day, String subject, String time, String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TIMETABLE,
                COLUMN_DAY + " = ? AND " +
                        COLUMN_SUBJECT + " = ? AND " +
                        COLUMN_TIME + " = ? AND " +
                        COLUMN_TIMETABLE_USERNAME + " = ?",
                new String[]{day, subject, time, username});
        db.close();
    }
}
