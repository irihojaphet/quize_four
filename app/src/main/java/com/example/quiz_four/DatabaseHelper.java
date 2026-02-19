package com.example.quiz_four;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    // Database configuration constants
    private static final String DATABASE_NAME = "apartment_db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "apartment";
    private static final String COLUMN_ID = "apartmentId";
    private static final String COLUMN_UNIT_NUMBER = "unitNumber";
    private static final String COLUMN_SQUARE_FOOTAGE = "squareFootage";
    private static final String COLUMN_RENT_AMOUNT = "rentAmount";
    private static final String COLUMN_IS_AIRBNB = "isAirBnb";
    private static final String COLUMN_ALLOWS_PETS = "allowsPets";
    private static final String COLUMN_LOCATION = "location";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_UNIT_NUMBER + " TEXT, " +
                COLUMN_SQUARE_FOOTAGE + " REAL, " +
                COLUMN_RENT_AMOUNT + " REAL, " +
                COLUMN_IS_AIRBNB + " INTEGER, " +
                COLUMN_ALLOWS_PETS + " INTEGER, " +
                COLUMN_LOCATION + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    /**
     * CREATE operation - Insert a new Apartment into the database
     * @param apartment The apartment object to insert
     * @return The row ID of the newly inserted apartment, or -1 if an error occurred
     */
    public long insertApartment(Apartment apartment) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        if (apartment.getApartmentId() != null) {
            values.put(COLUMN_ID, apartment.getApartmentId());
        }
        values.put(COLUMN_UNIT_NUMBER, apartment.getUnitNumber());
        values.put(COLUMN_SQUARE_FOOTAGE, apartment.getSquareFootage());
        values.put(COLUMN_RENT_AMOUNT, apartment.getRentAmount());
        values.put(COLUMN_IS_AIRBNB, apartment.getIsAirBnb() != null && apartment.getIsAirBnb() ? 1 : 0);
        values.put(COLUMN_ALLOWS_PETS, apartment.getAllowsPets() != null && apartment.getAllowsPets() ? 1 : 0);
        values.put(COLUMN_LOCATION, apartment.getLocation());
        long id = db.insert(TABLE_NAME, null, values);
        db.close();
        return id;
    }

    /**
     * READ operation - Retrieve all apartments from the database
     * @return List of all Apartment objects in the database
     */
    public List<Apartment> getAllApartments() {
        List<Apartment> apartmentList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Apartment apartment = new Apartment();
                apartment.setApartmentId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                apartment.setUnitNumber(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UNIT_NUMBER)));
                apartment.setSquareFootage(cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_SQUARE_FOOTAGE)) ? null : cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_SQUARE_FOOTAGE)));
                apartment.setRentAmount(cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_RENT_AMOUNT)) ? null : cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_RENT_AMOUNT)));
                apartment.setIsAirBnb(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_AIRBNB)) == 1);
                apartment.setAllowsPets(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ALLOWS_PETS)) == 1);
                apartment.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION)));
                apartmentList.add(apartment);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return apartmentList;
    }

    /**
     * READ operation - Retrieve a single apartment by ID
     * @param apartmentId The ID of the apartment to retrieve
     * @return Apartment object if found, null otherwise
     */
    public Apartment getApartmentById(Integer apartmentId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME,
                new String[]{COLUMN_ID, COLUMN_UNIT_NUMBER, COLUMN_SQUARE_FOOTAGE, COLUMN_RENT_AMOUNT, 
                        COLUMN_IS_AIRBNB, COLUMN_ALLOWS_PETS, COLUMN_LOCATION},
                COLUMN_ID + "=?",
                new String[]{String.valueOf(apartmentId)},
                null, null, null, null);

        Apartment apartment = null;
        if (cursor != null && cursor.moveToFirst()) {
            apartment = new Apartment();
            apartment.setApartmentId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            apartment.setUnitNumber(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UNIT_NUMBER)));
            apartment.setSquareFootage(cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_SQUARE_FOOTAGE)) ? null : cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_SQUARE_FOOTAGE)));
            apartment.setRentAmount(cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_RENT_AMOUNT)) ? null : cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_RENT_AMOUNT)));
            apartment.setIsAirBnb(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_AIRBNB)) == 1);
            apartment.setAllowsPets(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ALLOWS_PETS)) == 1);
            apartment.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION)));
            cursor.close();
        }
        db.close();
        return apartment;
    }

    /**
     * UPDATE operation - Update an existing apartment in the database
     * @param apartment The apartment object with updated values
     * @return Number of rows affected (should be 1 if successful)
     */
    public int updateApartment(Apartment apartment) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_UNIT_NUMBER, apartment.getUnitNumber());
        values.put(COLUMN_SQUARE_FOOTAGE, apartment.getSquareFootage());
        values.put(COLUMN_RENT_AMOUNT, apartment.getRentAmount());
        values.put(COLUMN_IS_AIRBNB, apartment.getIsAirBnb() != null && apartment.getIsAirBnb() ? 1 : 0);
        values.put(COLUMN_ALLOWS_PETS, apartment.getAllowsPets() != null && apartment.getAllowsPets() ? 1 : 0);
        values.put(COLUMN_LOCATION, apartment.getLocation());
        int rowsAffected = db.update(TABLE_NAME, values, COLUMN_ID + "=?",
                new String[]{String.valueOf(apartment.getApartmentId())});
        db.close();
        return rowsAffected;
    }

    /**
     * DELETE operation - Remove an apartment from the database by ID
     * @param apartmentId The ID of the apartment to delete
     */
    public void deleteApartment(Integer apartmentId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + "=?", new String[]{String.valueOf(apartmentId)});
        db.close();
    }

    // DELETE - Delete all Apartments
    public void deleteAllApartments() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, null, null);
        db.close();
    }

    // Get count of Apartments
    public int getApartmentCount() {
        String countQuery = "SELECT * FROM " + TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count;
    }
}
