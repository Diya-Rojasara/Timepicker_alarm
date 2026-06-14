package com.example.timepicker_alarm;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;

public class WakeUpActivity extends AppCompatActivity {
    MediaPlayer mediaPlayer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wake_up);
        Button stopBtn = findViewById(R.id.b1);
        mediaPlayer = MediaPlayer.create(this, R.raw.morning_flower);
        mediaPlayer.setLooping(true); // Keep repeating until stopped
        mediaPlayer.start();
        stopBtn.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
            finish(); // close activity

        });
    }
}