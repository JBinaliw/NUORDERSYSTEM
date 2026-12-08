package com.nuorder.nuordersystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Intent in = getIntent();
        final String name = in.getStringExtra("name");
        final String address = in.getStringExtra("address");
        final String email = in.getStringExtra("email");
        final String contact = in.getStringExtra("contact");

        ((TextView) findViewById(R.id.tvProfileName)).setText(name);
        ((TextView) findViewById(R.id.tvProfileAddress)).setText(address);
        ((TextView) findViewById(R.id.tvProfileEmail)).setText(email);
        ((TextView) findViewById(R.id.tvProfileContact)).setText(contact);

        findViewById(R.id.btnConfirm).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("address", address);
                intent.putExtra("email", email);
                intent.putExtra("contact", contact);
                startActivity(intent);
            }
        });
    }
}