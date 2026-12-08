package com.nuorder.nuordersystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private static final int PRICE_BURGER = 65;
    private static final int PRICE_FRIES = 45;
    private static final int PRICE_TEA = 35;

    // 0 = Burger, 1 = Fries, 2 = Iced Tea
    private final int[] qty = {0, 0, 0};
    private TextView[] qtyViews;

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

        qtyViews = new TextView[]{
                findViewById(R.id.tvBurgerQty),
                findViewById(R.id.tvFriesQty),
                findViewById(R.id.tvTeaQty)
        };

        setupControls(0, R.id.btnBurgerMinus, R.id.btnBurgerPlus);
        setupControls(1, R.id.btnFriesMinus, R.id.btnFriesPlus);
        setupControls(2, R.id.btnTeaMinus, R.id.btnTeaPlus);

        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        btnViewOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StringBuilder items = new StringBuilder();
                int total = 0;

                if (qty[0] > 0) {
                    items.append("Burger x").append(qty[0]).append("\n");
                    total += qty[0] * PRICE_BURGER;
                }
                if (qty[1] > 0) {
                    items.append("Fries x").append(qty[1]).append("\n");
                    total += qty[1] * PRICE_FRIES;
                }
                if (qty[2] > 0) {
                    items.append("Iced Tea x").append(qty[2]).append("\n");
                    total += qty[2] * PRICE_TEA;
                }

                if (items.length() == 0) {
                    Toast.makeText(DashboardActivity.this,
                            "Please choose at least one item", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
                intent.putExtra("username", customer);
                intent.putExtra("items", items.toString().trim());
                intent.putExtra("total", total);
                startActivity(intent);
            }
        });
    }

    private void setupControls(final int index, int minusId, int plusId) {
        findViewById(minusId).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (qty[index] > 0) {
                    qty[index]--;
                    qtyViews[index].setText(String.valueOf(qty[index]));
                }
            }
        });

        findViewById(plusId).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                qty[index]++;
                qtyViews[index].setText(String.valueOf(qty[index]));
            }
        });
    }
}