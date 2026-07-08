package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.VideoView;
import android.widget.MediaController;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityD extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_d);

        VideoView videoView = findViewById(R.id.videoView);
        Button btnPlay = findViewById(R.id.btnPlayVideo);
        Button btnPause = findViewById(R.id.btnPauseVideo);
        Button btnRewind = findViewById(R.id.btnRewindVideo);
        Button btnForward = findViewById(R.id.btnForwardVideo);

        // Path video di res/raw
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.halo_guys;
        Uri uri = Uri.parse(videoPath);
        videoView.setVideoURI(uri);

        // Menambahkan controller (optional tapi bagus untuk ada progress bar)
        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        btnPlay.setOnClickListener(v -> videoView.start());
        btnPause.setOnClickListener(v -> videoView.pause());

        btnForward.setOnClickListener(v -> {
            int currentPos = videoView.getCurrentPosition();
            int duration = videoView.getDuration();
            if (currentPos + 5000 <= duration) {
                videoView.seekTo(currentPos + 5000);
            } else {
                videoView.seekTo(duration);
            }
        });

        btnRewind.setOnClickListener(v -> {
            int currentPos = videoView.getCurrentPosition();
            if (currentPos - 5000 >= 0) {
                videoView.seekTo(currentPos - 5000);
            } else {
                videoView.seekTo(0);
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> {
            onBackPressed();
        });
        findViewById(R.id.btnToGallery).setOnClickListener(v -> startActivity(new Intent(this, GalleryActivity.class)));
        findViewById(R.id.btnToSecond).setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}