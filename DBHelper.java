package com.example.crudoperations;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "UserDatabase.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_USERS = "users";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable =
                "CREATE TABLE " + TABLE_USERS + " (" +
                        "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "username TEXT NOT NULL," +
                        "email TEXT UNIQUE," +
                        "password TEXT," +
                        "dob TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // CREATE
    public boolean addUser(String username, String email, String password, String dob) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("username", username.trim());
        values.put("email", email.trim());
        values.put("password", password);
        values.put("dob", dob);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // READ (LOGIN)
    public boolean loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT _id FROM " + TABLE_USERS + " WHERE email=? AND password=?",
                new String[]{email.trim(), password}
        );

        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    // UPDATE
    public boolean changePassword(String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("password", newPassword);

        int rows = db.update(TABLE_USERS, values, "email=?", new String[]{email});
        return rows > 0;
    }

    // DELETE
    public boolean removeUser(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_USERS, "email=?", new String[]{email});
        return rows > 0;
    }
}
