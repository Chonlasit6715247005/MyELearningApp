package com.example.myelearningapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // --- Views ---
    private RecyclerView recyclerView;
    private EditText searchEditText;

    // --- Adapters ---
    private CategoryAdapter categoryAdapter;
    private ComponentAdapter searchResultAdapter; // Adapter สำหรับแสดงผลการค้นหา

    // --- Data Lists ---
    private List<Category> categoryList;
    private List<Component> allComponentsList;
    private ArrayList<Component> filteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. โหลดข้อมูลทั้งหมดที่จำเป็น
        loadData();

        // 2. เชื่อม Views จาก Layout
        initViews();

        // 3. ตั้งค่า RecyclerView ให้แสดงหมวดหมู่เป็นค่าเริ่มต้น
        setupCategoryRecyclerView();

        // 4. ตั้งค่าให้ช่องค้นหาทำงาน
        setupSearch();
    }

    /**
     * โหลดข้อมูลทั้งหมดจาก DataSource มาเก็บไว้ใน List
     */
    private void loadData() {
        allComponentsList = DataSource.getAllComponents();
        categoryList = new ArrayList<>();
        categoryList.add(new Category("Transistors", R.drawable.ic_transistor));
        categoryList.add(new Category("Diodes", R.drawable.ic_diode));
        categoryList.add(new Category("Resistors", R.drawable.ic_resistor));
        categoryList.add(new Category("Capacitors", R.drawable.ic_capacitor));
        categoryList.add(new Category("Inductors", R.drawable.ic_inductor));
        categoryList.add(new Category("ICs", R.drawable.ic_integrated_circuit));
    }

    /**
     * เชื่อมตัวแปรเข้ากับ View ID ในไฟล์ XML
     */
    private void initViews() {
        searchEditText = findViewById(R.id.et_search);
        recyclerView = findViewById(R.id.recycler_view_categories); // ใช้ RecyclerView ตัวเดียวกัน
    }

    /**
     * ตั้งค่า RecyclerView ให้แสดงหมวดหมู่ (Category)
     */
    private void setupCategoryRecyclerView() {
        categoryAdapter = new CategoryAdapter(this, categoryList);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(categoryAdapter);
    }

    /**
     * ตั้งค่า TextWatcher เพื่อดักจับการพิมพ์ในช่องค้นหา
     */
    private void setupSearch() {
        filteredList = new ArrayList<>();
        searchResultAdapter = new ComponentAdapter(this, filteredList);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // ไม่ต้องทำอะไรก่อนพิมพ์
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // เรียกเมธอด filter ทุกครั้งที่ข้อความเปลี่ยนแปลง
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
                // ไม่ต้องทำอะไรหลังพิมพ์
            }
        });
    }

    private void filter(String text) {
        // ถ้าช่องค้นหาว่างเปล่า
        if (text.isEmpty()) {
            // สลับกลับไปแสดงหมวดหมู่
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            recyclerView.setAdapter(categoryAdapter);
        } else {
            // ถ้ามีข้อความในช่องค้นหา
            filteredList.clear(); // ล้างรายการผลลัพธ์เก่าก่อน
            // วนลูปเพื่อหาข้อมูลที่ตรงกัน
            for (Component item : allComponentsList) {
                // เปรียบเทียบชื่ออุปกรณ์ (ทำให้เป็นตัวพิมพ์เล็กทั้งคู่)
                if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                    filteredList.add(item);
                }
            }
            // สลับไปแสดงผลการค้นหา
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(searchResultAdapter);
            searchResultAdapter.notifyDataSetChanged(); // แจ้ง Adapter ว่าข้อมูลมีการเปลี่ยนแปลง
        }
    }
}