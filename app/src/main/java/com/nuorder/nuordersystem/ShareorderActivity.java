package com.nuorder.nuordersystem;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ShareorderActivity extends AppCompatActivity {

    private String orderText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shareorder);

        orderText = getIntent().getStringExtra("orderText");
        if (orderText == null) orderText = "";

        findViewById(R.id.tvMessages).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:"));
                intent.putExtra("sms_body", orderText);
                launch(intent);
            }
        });

        findViewById(R.id.tvEmail).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
                intent.putExtra(Intent.EXTRA_SUBJECT, "NU Ordering System - Order Summary");
                intent.putExtra(Intent.EXTRA_TEXT, orderText);
                launch(intent);
            }
        });

        findViewById(R.id.tvOtherApps).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, orderText);
                launch(Intent.createChooser(intent, "Share Order"));
            }
        });
    }

    private void launch(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No compatible app found", Toast.LENGTH_SHORT).show();
        }
    }
}