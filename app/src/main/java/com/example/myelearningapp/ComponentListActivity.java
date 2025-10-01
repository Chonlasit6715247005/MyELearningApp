package com.example.myelearningapp;


import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ComponentListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ComponentAdapter adapter;
    private List<Component> allComponents;
    private List<Component> filteredComponents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_component_list);

        // 1. ตั้งค่า Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_component_list);
        setSupportActionBar(toolbar);
        // แสดงปุ่ม back และตั้งค่าการทำงาน
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // 2. รับชื่อหมวดหมู่ที่ส่งมาจาก MainActivity
        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        getSupportActionBar().setTitle(categoryName); // ตั้งชื่อ Title ของ Toolbar

        // 3. เตรียมข้อมูล
        allComponents = DataSource.getAllComponents();
        filteredComponents = new ArrayList<>();

        // 4. กรองข้อมูลเฉพาะหมวดหมู่ที่เลือก
        for (Component component : allComponents) {
            if (component.getCategory().equals(categoryName)) {
                filteredComponents.add(component);
            }
        }

        // 5. ตั้งค่า RecyclerView
        recyclerView = findViewById(R.id.recycler_view_components);
        adapter = new ComponentAdapter(this, filteredComponents);
        recyclerView.setAdapter(adapter);
    }
}