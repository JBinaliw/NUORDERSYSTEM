package com.nuorder.nuordersystem;

import android.content.Intent;
import android.os.Bundle;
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
        TextView tvTotal = findViewById(R.id.tvTotal);
        TextView tvCustomer = findViewById(R.id.tvCustomer);
        Button btnShare = findViewById(R.id.btnShare);

        String username = getIntent().getStringExtra("username");
        String items = getIntent().getStringExtra("items");
        int total = getIntent().getIntExtra("total", 0);

        if (username == null || username.isEmpty()) username = "Guest";
        if (items == null || items.isEmpty()) items = "No items selected";

        final String finalItems = items;
        final String finalUser = username;
        final String totalText = String.format(Locale.US, "₱%.2f", (double) total);

        tvItems.setText(finalItems);
        tvTotal.setText("Total: " + totalText);
        tvCustomer.setText("Customer: " + finalUser);

        btnShare.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "Order for " + finalUser + ": " + finalItems + " (Total: " + totalText + ")");
            startActivity(Intent.createChooser(share, "Share Order"));
        });
    }
}