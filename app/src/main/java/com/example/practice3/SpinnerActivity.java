package com.example.practice3;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SpinnerActivity extends AppCompatActivity {

    private Spinner spinnerTea;
    private TextView tvSelected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        spinnerTea = findViewById(R.id.spinnerTea);
        tvSelected = findViewById(R.id.tvSelected);

        // Массив из ресурсов
        String[] teaTypes = getResources().getStringArray(R.array.black_tea_types);

        // Создаём адаптер для Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, teaTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTea.setAdapter(adapter);

        // Обработка выбора
        spinnerTea.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                tvSelected.setText("Выбрано: " + selected);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvSelected.setText("Ничего не выбрано");
            }
        });
    }
}