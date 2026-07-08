package com.example.myapplication;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);


        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.tittle_screen_wii);
        } catch (Exception e) {
            Toast.makeText(this, "Gagal memuat file musik", Toast.LENGTH_SHORT).show();
        }

        String fullName = getIntent().getStringExtra("FULL_NAME");
        TextView tvName = findViewById(R.id.tvName);
        if (fullName != null) {
            tvName.setText("Nama : " + fullName);
        } else {
            tvName.setText("Nama : Bagas Prasetyo Hadi Utomo");
        }

        findViewById(R.id.btnActA).setOnClickListener(v -> startActivity(new Intent(this, ActivityA.class)));
        findViewById(R.id.btnActB).setOnClickListener(v -> startActivity(new Intent(this, ActivityB.class)));
        findViewById(R.id.btnActC).setOnClickListener(v -> startActivity(new Intent(this, ActivityC.class)));
        findViewById(R.id.btnActD).setOnClickListener(v -> startActivity(new Intent(this, ActivityD.class)));
        findViewById(R.id.btnData).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));

        // Kontrol Musik
        findViewById(R.id.btnPlay).setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.start();
                Toast.makeText(this, "Memutar Musik", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Gagal memutar musik", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnPause).setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                Toast.makeText(this, "Musik Dipause", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnForward).setOnClickListener(v -> {
            if (mediaPlayer != null) {
                int currentPos = mediaPlayer.getCurrentPosition();
                int duration = mediaPlayer.getDuration();
                if (currentPos + 10000 <= duration) {
                    mediaPlayer.seekTo(currentPos + 10000);
                } else {
                    mediaPlayer.seekTo(duration);
                }
            }
        });

        findViewById(R.id.btnRewind).setOnClickListener(v -> {
            if (mediaPlayer != null) {
                int currentPos = mediaPlayer.getCurrentPosition();
                if (currentPos - 10000 >= 0) {
                    mediaPlayer.seekTo(currentPos - 10000);
                } else {
                    mediaPlayer.seekTo(0);
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}