package com.example.alarmclockapp;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class AlarmRingActivity extends AppCompatActivity {

    ImageView imgAlarm;
    Button btnStop;
    LinearLayout rootLayout;

    ObjectAnimator shakeAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm_ring);

        imgAlarm = findViewById(R.id.imgAlarm);
        btnStop = findViewById(R.id.btnStop);
        rootLayout = findViewById(R.id.rootLayout);

        // Shake animation
        shakeAnimation = ObjectAnimator.ofFloat(
                imgAlarm,
                "rotation",
                -15f, 15f, -15f, 15f, 0f
        );

        shakeAnimation.setDuration(500);
        shakeAnimation.setRepeatCount(ValueAnimator.INFINITE);
        shakeAnimation.start();

        // Background color animation
        ValueAnimator colorAnimator = ValueAnimator.ofArgb(
                Color.parseColor("#4A90E2"),
                Color.parseColor("#FF5252"),
                Color.parseColor("#4CAF50"),
                Color.parseColor("#4A90E2")
        );

        colorAnimator.setDuration(3000);
        colorAnimator.setRepeatCount(ValueAnimator.INFINITE);

        colorAnimator.addUpdateListener(animation ->
                rootLayout.setBackgroundColor((Integer) animation.getAnimatedValue()));

        colorAnimator.start();

        btnStop.setOnClickListener(v -> {
            shakeAnimation.cancel();
            finish();
        });
    }
}