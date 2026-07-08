package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityC extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_c);

        findViewById(R.id.btnBack).setOnClickListener(v -> {
            onBackPressed();
        });
        findViewById(R.id.btnToA).setOnClickListener(v -> startActivity(new Intent(this, ActivityA.class)));
        findViewById(R.id.btnToB).setOnClickListener(v -> startActivity(new Intent(this, ActivityB.class)));
        findViewById(R.id.btnToD).setOnClickListener(v -> startActivity(new Intent(this, ActivityD.class)));
        findViewById(R.id.btnToSecond).setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}