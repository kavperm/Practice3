package com.example.practice3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecyclerViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        List<TeaItem> teaList = new ArrayList<>();
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        teaList.add(new TeaItem("Чёрный чай", R.drawable.ic_black_tea));
        teaList.add(new TeaItem("Зелёный чай", R.drawable.ic_green_tea));
        teaList.add(new TeaItem("Травяной чай", R.drawable.ic_herbal_tea));
        teaList.add(new TeaItem("Улун", R.drawable.ulun_tea));
        teaList.add(new TeaItem("Пуэр", R.drawable.puer_tea));
        // Добавьте сколько нужно

        TeaAdapter adapter = new TeaAdapter(teaList);
        recyclerView.setAdapter(adapter);
    }
}