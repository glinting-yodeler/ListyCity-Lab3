package com.example.listycitygo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CityArrayAdapter extends ArrayAdapter<City> {
    public CityArrayAdapter(@NonNull Context context, List<City> cities) {
        super(context, 0, cities);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.content, parent, false);
        }

        City city = getItem(position);

        TextView cityText = view.findViewById(R.id.city_text);
        TextView provinceText = view.findViewById(R.id.province_text);

        cityText.setText(city.getName());
        provinceText.setText(city.getProvince());

        return view;
    }
}
