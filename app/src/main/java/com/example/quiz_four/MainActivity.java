package com.example.quiz_four;

/**
 * MainActivity handles CRUD operations for Apartment entities
 * Provides UI for Create, Read, Update, and Delete operations
 */
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private View formCreate;
    private View formUpdate;
    private View formDelete;
    private EditText editUnitNumber;
    private EditText editSquareFootage;
    private EditText editRentAmount;
    private CheckBox checkIsAirBnb;
    private CheckBox checkAllowsPets;
    private EditText editLocation;
    private EditText editApartmentIdUpdate;
    private EditText editUnitNumberUpdate;
    private EditText editSquareFootageUpdate;
    private EditText editRentAmountUpdate;
    private CheckBox checkIsAirBnbUpdate;
    private CheckBox checkAllowsPetsUpdate;
    private EditText editLocationUpdate;
    private EditText editDeleteId;
    private TextView txtResults;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);

        formCreate = findViewById(R.id.formCreate);
        formUpdate = findViewById(R.id.formUpdate);
        formDelete = findViewById(R.id.formDelete);
        editUnitNumber = findViewById(R.id.editUnitNumber);
        editSquareFootage = findViewById(R.id.editSquareFootage);
        editRentAmount = findViewById(R.id.editRentAmount);
        checkIsAirBnb = findViewById(R.id.checkIsAirBnb);
        checkAllowsPets = findViewById(R.id.checkAllowsPets);
        editLocation = findViewById(R.id.editLocation);
        editApartmentIdUpdate = findViewById(R.id.editApartimentId);
        editUnitNumberUpdate = findViewById(R.id.editUnitNumberUpdate);
        editSquareFootageUpdate = findViewById(R.id.editSquareFootageUpdate);
        editRentAmountUpdate = findViewById(R.id.editRentAmountUpdate);
        checkIsAirBnbUpdate = findViewById(R.id.checkIsAirBnbUpdate);
        checkAllowsPetsUpdate = findViewById(R.id.checkAllowsPetsUpdate);
        editLocationUpdate = findViewById(R.id.editLocationUpdate);
        editDeleteId = findViewById(R.id.editDeleteId);
        txtResults = findViewById(R.id.txtResults);

        Button btnCreate = findViewById(R.id.btnCreate);
        Button btnRead = findViewById(R.id.btnRead);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnSaveCreate = findViewById(R.id.btnSaveCreate);
        Button btnSaveUpdate = findViewById(R.id.btnSaveUpdate);
        Button btnConfirmDelete = findViewById(R.id.btnConfirmDelete);

        btnCreate.setOnClickListener(v -> showCreateForm());
        btnRead.setOnClickListener(v -> showReadAll());
        btnUpdate.setOnClickListener(v -> showUpdateForm());
        btnDelete.setOnClickListener(v -> showDeleteForm());
        btnSaveCreate.setOnClickListener(v -> createApartment());
        btnSaveUpdate.setOnClickListener(v -> updateApartment());
        btnConfirmDelete.setOnClickListener(v -> deleteApartment());
    }

    /**
     * Hides all form views to show only results
     */
    private void hideAllForms() {
        formCreate.setVisibility(View.GONE);
        formUpdate.setVisibility(View.GONE);
        formDelete.setVisibility(View.GONE);
    }

    private void showCreateForm() {
        hideAllForms();
        formCreate.setVisibility(View.VISIBLE);
        txtResults.setText("Fill the form and tap Save to create an apartment.");
        clearCreateFields();
    }

    private void showReadAll() {
        hideAllForms();
        readAllApartments();
    }

    private void showUpdateForm() {
        hideAllForms();
        formUpdate.setVisibility(View.VISIBLE);
        txtResults.setText("Enter Apartment ID and update the fields, then tap Update.");
        clearUpdateFields();
    }

    private void showDeleteForm() {
        hideAllForms();
        formDelete.setVisibility(View.VISIBLE);
        txtResults.setText("Enter Apartment ID and tap Delete to remove it.");
        editDeleteId.setText("");
    }

    /**
     * Creates a new apartment record in the database
     * Validates input fields before insertion
     */
    private void createApartment() {
        String unitNumber = editUnitNumber.getText().toString().trim();
        String squareFootageStr = editSquareFootage.getText().toString().trim();
        String rentAmountStr = editRentAmount.getText().toString().trim();
        String location = editLocation.getText().toString().trim();

        if (unitNumber.isEmpty()) {
            Toast.makeText(this, "Please enter unit number", Toast.LENGTH_SHORT).show();
            return;
        }

        Float squareFootage = null;
        if (!squareFootageStr.isEmpty()) {
            try {
                squareFootage = Float.parseFloat(squareFootageStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid square footage format", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        Double rentAmount = null;
        if (!rentAmountStr.isEmpty()) {
            try {
                rentAmount = Double.parseDouble(rentAmountStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid rent amount format", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        Apartment apartment = new Apartment();
        apartment.setUnitNumber(unitNumber);
        apartment.setSquareFootage(squareFootage);
        apartment.setRentAmount(rentAmount);
        apartment.setIsAirBnb(checkIsAirBnb.isChecked());
        apartment.setAllowsPets(checkAllowsPets.isChecked());
        apartment.setLocation(location);

        long result = databaseHelper.insertApartment(apartment);

        if (result != -1) {
            Toast.makeText(this, "Apartment created successfully!", Toast.LENGTH_SHORT).show();
            clearCreateFields();
            txtResults.setText("Apartment created. Total: " + databaseHelper.getApartmentCount());
        } else {
            Toast.makeText(this, "Failed to create Apartment", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Reads all apartments from database and displays them
     * Updates the results TextView with apartment details
     */
    private void readAllApartments() {
        List<Apartment> apartmentList = databaseHelper.getAllApartments();
        StringBuilder result = new StringBuilder();
        result.append("Total Apartments: ").append(apartmentList.size()).append("\n\n");

        if (apartmentList.isEmpty()) {
            result.append("No Apartments found in database.");
        } else {
            result.append("Apartment List:\n\n");
            for (Apartment apartment : apartmentList) {
                result.append("ID: ").append(apartment.getApartmentId()).append("\n");
                result.append("Unit Number: ").append(apartment.getUnitNumber() != null ? apartment.getUnitNumber() : "N/A").append("\n");
                result.append("Square Footage: ").append(apartment.getSquareFootage() != null ? apartment.getSquareFootage() : "N/A").append(" sq ft\n");
                result.append("Rent Amount: $").append(apartment.getRentAmount() != null ? apartment.getRentAmount() : "N/A").append("\n");
                result.append("Is AirBnB: ").append(apartment.getIsAirBnb() != null && apartment.getIsAirBnb() ? "Yes" : "No").append("\n");
                result.append("Allows Pets: ").append(apartment.getAllowsPets() != null && apartment.getAllowsPets() ? "Yes" : "No").append("\n");
                result.append("Location: ").append(apartment.getLocation() != null ? apartment.getLocation() : "N/A").append("\n");
                result.append("---\n\n");
            }
        }

        txtResults.setText(result.toString());
    }

    /**
     * Updates an existing apartment record
     * Requires apartment ID and updated field values
     */
    private void updateApartment() {
        String idStr = editApartmentIdUpdate.getText().toString().trim();
        if (idStr.isEmpty()) {
            Toast.makeText(this, "Please enter an Apartment ID to update", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Integer apartmentId = Integer.parseInt(idStr);
            Apartment existingApartment = databaseHelper.getApartmentById(apartmentId);

            if (existingApartment != null) {
                String unitNumber = editUnitNumberUpdate.getText().toString().trim();
                String squareFootageStr = editSquareFootageUpdate.getText().toString().trim();
                String rentAmountStr = editRentAmountUpdate.getText().toString().trim();
                String location = editLocationUpdate.getText().toString().trim();

                if (!unitNumber.isEmpty()) existingApartment.setUnitNumber(unitNumber);
                if (!squareFootageStr.isEmpty()) {
                    try {
                        existingApartment.setSquareFootage(Float.parseFloat(squareFootageStr));
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Invalid square footage format", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }
                if (!rentAmountStr.isEmpty()) {
                    try {
                        existingApartment.setRentAmount(Double.parseDouble(rentAmountStr));
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Invalid rent amount format", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }
                existingApartment.setIsAirBnb(checkIsAirBnbUpdate.isChecked());
                existingApartment.setAllowsPets(checkAllowsPetsUpdate.isChecked());
                if (!location.isEmpty()) existingApartment.setLocation(location);

                int result = databaseHelper.updateApartment(existingApartment);

                if (result > 0) {
                    Toast.makeText(this, "Apartment updated successfully!", Toast.LENGTH_SHORT).show();
                    clearUpdateFields();
                    readAllApartments();
                } else {
                    Toast.makeText(this, "Failed to update Apartment", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Apartment not found", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid ID format", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Deletes an apartment from the database
     * Requires apartment ID for deletion
     */
    private void deleteApartment() {
        String idStr = editDeleteId.getText().toString().trim();
        if (idStr.isEmpty()) {
            Toast.makeText(this, "Please enter an Apartment ID to delete", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Integer apartimentId = Integer.parseInt(idStr);
            Apartment existingApartment = databaseHelper.getApartmentById(apartimentId);

            if (existingApartment != null) {
                databaseHelper.deleteApartment(apartimentId);
                Toast.makeText(this, "Apartment deleted successfully!", Toast.LENGTH_SHORT).show();
                editDeleteId.setText("");
                readAllApartments();
            } else {
                Toast.makeText(this, "Apartment not found", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid ID format", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Clears all input fields in the create form
     */
    private void clearCreateFields() {
        editUnitNumber.setText("");
        editSquareFootage.setText("");
        editRentAmount.setText("");
        checkIsAirBnb.setChecked(false);
        checkAllowsPets.setChecked(false);
        editLocation.setText("");
    }

    /**
     * Clears all input fields in the update form
     */
    private void clearUpdateFields() {
        editApartmentIdUpdate.setText("");
        editUnitNumberUpdate.setText("");
        editSquareFootageUpdate.setText("");
        editRentAmountUpdate.setText("");
        checkIsAirBnbUpdate.setChecked(false);
        checkAllowsPetsUpdate.setChecked(false);
        editLocationUpdate.setText("");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}