package com.example.quiz_four;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class ApartmentAdapter extends BaseAdapter {
    private Context context;
    private List<Apartment> apartmentList;
    private ApartmentListActivity listActivity;

    public ApartmentAdapter(Context context, List<Apartment> apartmentList, ApartmentListActivity listActivity) {
        this.context = context;
        this.apartmentList = apartmentList;
        this.listActivity = listActivity;
    }

    @Override
    public int getCount() {
        return apartmentList.size();
    }

    @Override
    public Object getItem(int position) {
        return apartmentList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return apartmentList.get(position).getApartmentId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_apartment, parent, false);
            holder = new ViewHolder();
            holder.txtUnitNumber = convertView.findViewById(R.id.txtUnitNumber);
            holder.txtSquareFootage = convertView.findViewById(R.id.txtSquareFootage);
            holder.txtDailyRent = convertView.findViewById(R.id.txtDailyRent);
            holder.txtIsAirBnb = convertView.findViewById(R.id.txtIsAirBnb);
            holder.txtAllowsPets = convertView.findViewById(R.id.txtAllowsPets);
            holder.btnEdit = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Apartment apartment = apartmentList.get(position);

        holder.txtUnitNumber.setText("Unit No: " + (apartment.getUnitNumber() != null ? apartment.getUnitNumber() : "N/A"));
        
        if (apartment.getSquareFootage() != null) {
            holder.txtSquareFootage.setText("Square Footage: " + apartment.getSquareFootage() + " sq ft");
        } else {
            holder.txtSquareFootage.setText("Square Footage: N/A");
        }

        // Calculate daily rent (assuming rentAmount is monthly, divide by 30)
        if (apartment.getRentAmount() != null) {
            double dailyRent = apartment.getRentAmount() / 30.0;
            holder.txtDailyRent.setText(String.format("Daily Rent: $%.2f", dailyRent));
        } else {
            holder.txtDailyRent.setText("Daily Rent: N/A");
        }

        holder.txtIsAirBnb.setText("Is AirBnB: " + (apartment.getIsAirBnb() != null && apartment.getIsAirBnb() ? "Yes" : "No"));
        holder.txtAllowsPets.setText("Allows Pets: " + (apartment.getAllowsPets() != null && apartment.getAllowsPets() ? "Yes" : "No"));

        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ApartmentActivity.class);
                intent.putExtra("apartment", apartment);
                context.startActivity(intent);
            }
        });

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatabaseHelper dbHelper = new DatabaseHelper(context);
                dbHelper.deleteApartment(apartment.getApartmentId());
                dbHelper.close();
                Toast.makeText(context, "Apartment deleted successfully!", Toast.LENGTH_SHORT).show();
                listActivity.refreshList();
            }
        });

        return convertView;
    }

    private static class ViewHolder {
        TextView txtUnitNumber;
        TextView txtSquareFootage;
        TextView txtDailyRent;
        TextView txtIsAirBnb;
        TextView txtAllowsPets;
        Button btnEdit;
        Button btnDelete;
    }
}
