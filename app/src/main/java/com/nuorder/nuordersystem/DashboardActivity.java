package com.nuorder.nuordersystem;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private static final int SELECTED = Color.parseColor("#B2EBF2");

    private boolean burger, fries, tea;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        String name = getIntent().getStringExtra("username");
        if (name == null || name.isEmpty()) {
            name = "Guest";
        }
        final String customer = name;
        tvWelcome.setText("Welcome, " + customer + "!");

        View rowBurger = findViewById(R.id.rowBurger);
        View rowFries = findViewById(R.id.rowFries);
        View rowIcedTea = findViewById(R.id.rowIcedTea);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        rowBurger.setOnClickListener(v -> {
            burger = !burger;
            v.setBackgroundColor(burger ? SELECTED : Color.TRANSPARENT);
        });
        rowFries.setOnClickListener(v -> {
            fries = !fries;
            v.setBackgroundColor(fries ? SELECTED : Color.TRANSPARENT);
        });
        rowIcedTea.setOnClickListener(v -> {
            tea = !tea;
            v.setBackgroundColor(tea ? SELECTED : Color.TRANSPARENT);
        });

        btnViewOrder.setOnClickListener(v -> {
            StringBuilder items = new StringBuilder();
            int total = 0;

            if (burger) { items.append("Burger"); total += 65; }
            if (fries) {
                if (items.length() > 0) items.append(", ");
                items.append("Fries"); total += 45;
            }
            if (tea) {
                if (items.length() > 0) items.append(", ");
                items.append("Iced Tea"); total += 35;
            }

            if (items.length() == 0) {
                Toast.makeText(this, "Please choose at least one item",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra("username", customer);
            intent.putExtra("items", items.toString());
            intent.putExtra("total", total);
            startActivity(intent);
        });
    }
}