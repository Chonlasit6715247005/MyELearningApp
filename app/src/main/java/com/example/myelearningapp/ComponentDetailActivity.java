package com.example.myelearningapp;


import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.appbar.CollapsingToolbarLayout;

import java.util.List;
import java.util.Objects;

public class ComponentDetailActivity extends AppCompatActivity {

    private ImageView ivSymbol, ivCircuit;
    private TextView tvDescription, tvParameters;
    private CollapsingToolbarLayout collapsingToolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_component_detail);

        // --- 1. เชื่อม View ---
        Toolbar toolbar = findViewById(R.id.toolbar_detail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true); // แสดงปุ่ม Back
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        ivSymbol = findViewById(R.id.iv_component_symbol);
        ivCircuit = findViewById(R.id.iv_example_circuit);
        tvDescription = findViewById(R.id.tv_description);
        tvParameters = findViewById(R.id.tv_parameters);


        // --- 2. รับชื่ออุปกรณ์ที่ส่งมา ---
        String componentName = getIntent().getStringExtra("COMPONENT_NAME");
        if (componentName == null) {
            Toast.makeText(this, "Error: Component not found", Toast.LENGTH_SHORT).show();
            finish(); // ปิดหน้าถ้าไม่มีข้อมูล
            return;
        }

        // --- 3. ค้นหาข้อมูลอุปกรณ์จากชื่อ ---
        Component component = findComponentByName(componentName);

        // --- 4. นำข้อมูลไปแสดงผล ---
        if (component != null) {
            populateUI(component);
        } else {
            Toast.makeText(this, "Error: Could not load component data", Toast.LENGTH_SHORT).show();
        }
    }

    private Component findComponentByName(String name) {
        List<Component> allComponents = DataSource.getAllComponents();
        for (Component c : allComponents) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null; // ไม่เจอ
    }

    private void populateUI(Component component) {
        collapsingToolbar.setTitle(component.getName());
        tvDescription.setText(component.getLongDescription());
        tvParameters.setText(component.getParameters());

        if (component.getSymbolImageResId() != 0) {
            ivSymbol.setImageResource(component.getSymbolImageResId());
        }
        if (component.getCircuitImageResId() != 0) {
            ivCircuit.setImageResource(component.getCircuitImageResId());
        }
    }
}