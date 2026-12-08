package com.nuorder.nuordersystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TextView tvItems = findViewById(R.id.tvItems);
        TextView tvPrice = findViewById(R.id.tvPrice);
        TextView tvCustomer = findViewById(R.id.tvCustomer);
        Button btnShareOrder = findViewById(R.id.btnShareOrder);

        String username = getIntent().getStringExtra("username");
        String items = getIntent().getStringExtra("items");
        int total = getIntent().getIntExtra("total", 0);

        if (username == null || username.isEmpty()) username = "Guest";
        if (items == null || items.isEmpty()) items = "No items selected";

        final String finalItems = items;
        final String finalUser = username;
        final String priceText = String.format(Locale.US, "Price: ₱%.2f", (double) total);
        final String customerText = "Customer: " + finalUser;

        tvItems.setText(finalItems);
        tvPrice.setText(priceText);
        tvCustomer.setText(customerText);

        // Text na ishe-share sa susunod na screen
        final String orderText = "NU Ordering System\n"
                + "Order Summary\n"
                + finalItems + "\n"
                + priceText + "\n"
                + customerText;

        btnShareOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(OrderSummaryActivity.this, ShareorderActivity.class);
                intent.putExtra("orderText", orderText);
                startActivity(intent);
            }
        });
    }
}