package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            if (username.equals("Bagas") && password.equals("Bagas")) {
                Intent intent = new Intent(LoginActivity.this, SecondActivity.class);
                intent.putExtra("FULL_NAME", "Bagas Prasetyo Hadi Utomo");
                startActivity(intent);
            } else {
                android.widget.Toast.makeText(this, "Username atau Password Salah", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }
}