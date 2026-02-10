package com.example.listycitygo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {

    private static final String ARG_CITY = "city";

    public interface CityDialogListener {
        void onCityAdded(City city);
        void onCityEdited(City city);
    }

    private CityDialogListener listener;

    public static AddCityFragment newInstance(City city) {
        Bundle args = new Bundle();
        args.putSerializable(ARG_CITY, city);

        AddCityFragment fragment = new AddCityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof CityDialogListener) {
            listener = (CityDialogListener) context;
        } else {
            throw new RuntimeException(context + " must implement CityDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.fragment_add_city, null);
        EditText editTextCity = view.findViewById(R.id.edit_text_city_text);
        EditText editTextProvince = view.findViewById(R.id.edit_text_province_text);

        final City city = getArguments() != null ? (City) getArguments().getSerializable(ARG_CITY) : null;

        if (city != null) {
            editTextCity.setText(city.getName());
            editTextProvince.setText(city.getProvince());
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        return builder
                .setView(view)
                .setTitle(city != null ? "Edit City" : "Add City")
                .setPositiveButton(city != null ? "Save" : "Add", (dialog, which) -> {
                    String cityName = editTextCity.getText().toString().trim();
                    String provinceName = editTextProvince.getText().toString().trim();

                    if (cityName.isEmpty() || provinceName.isEmpty()) {
                        Toast.makeText(getContext(), "City and province cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (city != null) {
                        city.setName(cityName);
                        city.setProvince(provinceName);
                        listener.onCityEdited(city);
                    } else {
                        listener.onCityAdded(new City(cityName, provinceName));
                    }
                })
                .setNegativeButton("Cancel", null)
                .create();
    }
}
