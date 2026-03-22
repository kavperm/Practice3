package com.example.practice3;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DetailActivity extends AppCompatActivity {

    private TextView tvCategoryTitle;
    private ListView listViewItems;
    private LinearLayout editPanel;
    private TextView tvNoEditMessage;
    private EditText editTextNewItem;
    private Button btnAdd, btnRemoveSelected;

    private ArrayList<String> itemsList;     // данные для текущей категории
    private ArrayAdapter<String> adapter;
    private boolean isEditable;              // разрешено ли редактирование

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Получаем переданные данные
        String categoryName = getIntent().getStringExtra("category_name");
        int categoryIndex = getIntent().getIntExtra("category_index", 0);

        tvCategoryTitle = findViewById(R.id.tvCategoryTitle);
        listViewItems = findViewById(R.id.listViewItems);
        editPanel = findViewById(R.id.editPanel);
        tvNoEditMessage = findViewById(R.id.tvNoEditMessage);
        editTextNewItem = findViewById(R.id.editTextNewItem);
        btnAdd = findViewById(R.id.btnAdd);
        btnRemoveSelected = findViewById(R.id.btnRemoveSelected);

        tvCategoryTitle.setText(categoryName);

        // Определяем, редактируемая ли категория (например, чёрный чай с индексом 0)
        isEditable = (categoryIndex == 0);
        if (isEditable) {
            editPanel.setVisibility(View.VISIBLE);
            tvNoEditMessage.setVisibility(View.GONE);
        } else {
            editPanel.setVisibility(View.GONE);
            tvNoEditMessage.setVisibility(View.VISIBLE);
        }

        loadDataForCategory(categoryIndex);

        // Создаём адаптер для ListView (с возможностью множественного выбора)
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_multiple_choice, itemsList);
        listViewItems.setAdapter(adapter);

        // Настройка кнопок (только если редактируемая)
        if (isEditable) {
            btnAdd.setOnClickListener(v -> {
                String newItem = editTextNewItem.getText().toString().trim();
                if (!newItem.isEmpty()) {
                    itemsList.add(newItem);
                    adapter.notifyDataSetChanged();
                    editTextNewItem.setText("");
                } else {
                    Toast.makeText(this, "Введите название", Toast.LENGTH_SHORT).show();
                }
            });

            btnRemoveSelected.setOnClickListener(v -> {
                // Собираем отмеченные позиции
                List<Integer> selectedPositions = new ArrayList<>();
                for (int i = 0; i < listViewItems.getCount(); i++) {
                    if (listViewItems.isItemChecked(i)) {
                        selectedPositions.add(i);
                    }
                }
                // Удаляем с конца, чтобы не сбивать индексы
                for (int i = selectedPositions.size() - 1; i >= 0; i--) {
                    int pos = selectedPositions.get(i);
                    itemsList.remove(pos);
                }
                adapter.notifyDataSetChanged();
                // Сбрасываем все отметки
                listViewItems.clearChoices();
                Toast.makeText(this, "Выбранные элементы удалены", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void loadDataForCategory(int index) {
        // Получаем строковый массив из ресурсов в зависимости от индекса
        String[] array;
        switch (index) {
            case 0: // Чёрный чай
                array = getResources().getStringArray(R.array.black_tea_types);
                break;
            case 1: // Зелёный чай
                array = getResources().getStringArray(R.array.green_tea_types);
                break;
            case 2: // Травяной чай
                array = getResources().getStringArray(R.array.herbal_tea_types);
                break;
            default:
                array = new String[0];
        }
        itemsList = new ArrayList<>(Arrays.asList(array));
    }
}