package com.example.practice3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ListView listViewCategories;
    private String[] categories;   // массив названий категорий

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Получаем массив категорий из ресурсов
        categories = getResources().getStringArray(R.array.tea_categories);

        listViewCategories = findViewById(R.id.listViewCategories);
        // Используем стандартный адаптер для списка
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, categories);
        listViewCategories.setAdapter(adapter);

        // Обработка нажатия на элемент списка категорий
        listViewCategories.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Открываем DetailActivity с выбранной категорией
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("category_name", categories[position]);
                intent.putExtra("category_index", position);
                startActivity(intent);
            }
        });

        // Кнопка для перехода к RecyclerView
        findViewById(R.id.btnRecyclerView).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RecyclerViewActivity.class));
        });

        // Кнопка для ScrollView
        findViewById(R.id.btnScrollView).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ScrollViewActivity.class));
        });

        // Кнопка для Spinner
        findViewById(R.id.btnSpinner).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SpinnerActivity.class));
        });
    }
}