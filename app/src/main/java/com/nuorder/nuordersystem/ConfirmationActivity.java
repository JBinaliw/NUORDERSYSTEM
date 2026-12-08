package com.nuorder.nuordersystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        Intent in = getIntent();
        String name = in.getStringExtra("name");
        String address = in.getStringExtra("address");
        String email = in.getStringExtra("email");
        String contact = in.getStringExtra("contact");

        ((TextView) findViewById(R.id.tvStatus)).setText("✓ Registration complete");
        ((TextView) findViewById(R.id.tvConfirmName)).setText(name);
        ((TextView) findViewById(R.id.tvShareSummary)).setText(
                "Share summary:\n" + name + "\n" + address + "\n" + email + "\n" + contact);

        // Balik sa Home (login) at isara ang mga registration screens
        findViewById(R.id.btnHome).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ConfirmationActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}