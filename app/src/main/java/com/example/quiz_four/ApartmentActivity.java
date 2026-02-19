package com.example.quiz_four;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ApartmentActivity extends AppCompatActivity {
    private EditText editApartmentId;
    private Button btnSave;
    private DatabaseHelper databaseHelper;
    private Apartment apartment;
    private boolean isUpdateMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_apartment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);

        // Initialize views
        editApartmentId = findViewById(R.id.editApartmentId);
        btnSave = findViewById(R.id.btnSave);

        // Check if we're in update mode
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("apartment")) {
            apartment = (Apartment) intent.getSerializableExtra("apartment");
            if (apartment != null) {
                isUpdateMode = true;
                populateFields();
                btnSave.setText("Update");
            }
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveOrUpdateApartment();
            }
        });
    }

    private void populateFields() {
        if (apartment != null && apartment.getApartmentId() != null) {
            editApartmentId.setText(String.valueOf(apartment.getApartmentId()));
        }
    }

    private void saveOrUpdateApartment() {
        String apartmentIdStr = editApartmentId.getText().toString().trim();

        // Validation
        if (apartmentIdStr.isEmpty()) {
            Toast.makeText(this, "Please enter apartment ID", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Integer apartmentId = Integer.parseInt(apartmentIdStr);

            if (isUpdateMode && apartment != null) {
                // Update existing apartment - keep existing data, just update ID if changed
                apartment.setApartmentId(apartmentId);
                int result = databaseHelper.updateApartment(apartment);
                if (result > 0) {
                    Toast.makeText(this, "Apartment updated successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to update apartment", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Create new apartment with only ID
                Apartment newApartment = new Apartment();
                newApartment.setApartmentId(apartmentId);
                // Other fields remain null/empty

                long result = databaseHelper.insertApartment(newApartment);
                if (result != -1) {
                    Toast.makeText(this, "Apartment saved successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to save apartment", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid apartment ID format", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
