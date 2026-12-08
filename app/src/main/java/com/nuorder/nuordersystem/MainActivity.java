package com.nuorder.nuordersystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnSignup = findViewById(R.id.btnSignup);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString();

                // Account na ni-register sa Signup
                SharedPreferences prefs = getSharedPreferences("nu_users", MODE_PRIVATE);
                String savedName = prefs.getString("name", null);
                String savedEmail = prefs.getString("email", null);
                String savedPass = prefs.getString("password", null);

                boolean isDefault = username.equals("student") && password.equals("12345");
                boolean isRegistered = savedPass != null
                        && password.equals(savedPass)
                        && (username.equalsIgnoreCase(savedEmail)
                        || username.equalsIgnoreCase(savedName));

                if (isDefault || isRegistered) {
                    Toast.makeText(MainActivity.this,
                            "Login Successful!", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                    intent.putExtra("username", isRegistered ? savedName : username);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this,
                            "Invalid username or password!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RegistrationActivity.class));
            }
        });
    }
}