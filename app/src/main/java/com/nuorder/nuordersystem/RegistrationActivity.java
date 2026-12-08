package com.nuorder.nuordersystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        EditText etFullName = findViewById(R.id.etFullName);
        EditText etAddress = findViewById(R.id.etAddress);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etContact = findViewById(R.id.etContact);
        EditText etPassword = findViewById(R.id.etRegPassword);
        EditText etConfirm = findViewById(R.id.etConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etFullName.getText().toString().trim();
                String address = etAddress.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String contact = etContact.getText().toString().trim();
                String password = etPassword.getText().toString();
                String confirm = etConfirm.getText().toString();

                if (name.isEmpty() || address.isEmpty() || email.isEmpty()
                        || contact.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                    Toast.makeText(RegistrationActivity.this,
                            "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    etEmail.setError("Enter a valid email");
                    return;
                }
                if (!password.equals(confirm)) {
                    etConfirm.setError("Passwords do not match");
                    return;
                }

                // I-save ang account para magamit sa login
                SharedPreferences prefs = getSharedPreferences("nu_users", MODE_PRIVATE);
                prefs.edit()
                        .putString("name", name)
                        .putString("email", email)
                        .putString("password", password)
                        .apply();

                // Hindi ipinapasa ang password sa susunod na screen
                Intent intent = new Intent(RegistrationActivity.this, ProfileActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("address", address);
                intent.putExtra("email", email);
                intent.putExtra("contact", contact);
                startActivity(intent);
            }
        });
    }
}