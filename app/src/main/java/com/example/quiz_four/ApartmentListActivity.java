package com.example.quiz_four;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ApartmentListActivity extends AppCompatActivity {
    private ListView listViewApartments;
    private Button btnAddNew;
    private DatabaseHelper databaseHelper;
    private ApartmentAdapter adapter;
    private List<Apartment> apartmentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_apartment_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);

        listViewApartments = findViewById(R.id.listViewApartments);
        btnAddNew = findViewById(R.id.btnAddNew);

        btnAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ApartmentListActivity.this, ApartmentActivity.class);
                startActivity(intent);
            }
        });

        loadApartments();
    }

    public void refreshList() {
        loadApartments();
    }

    private void loadApartments() {
        apartmentList = databaseHelper.getAllApartments();
        adapter = new ApartmentAdapter(this, apartmentList, this);
        listViewApartments.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadApartments(); // Refresh list when returning from ApartmentActivity
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
