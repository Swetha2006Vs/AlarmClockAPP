package com.example.alarmclockapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TimePicker;

import androidx.appcompat.app.AppCompatActivity;

public class AddAlarmActivity extends AppCompatActivity {

    private TimePicker timePicker;
    private Button btnSaveAlarm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_alarm);

        timePicker = findViewById(R.id.timePicker);
        btnSaveAlarm = findViewById(R.id.btnSaveAlarm);

        btnSaveAlarm.setOnClickListener(v -> {

            int hour = timePicker.getHour();
            int minute = timePicker.getMinute();

            String time = String.format("%02d:%02d", hour, minute);

            Intent resultIntent = new Intent();
            resultIntent.putExtra("alarmTime", time);

            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}