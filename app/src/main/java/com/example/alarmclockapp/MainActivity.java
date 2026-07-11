package com.example.alarmclockapp;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    TextView tvTime, tvDate;
    RecyclerView recyclerViewAlarms;

    ArrayList<Alarm> alarmList;
    AlarmAdapter alarmAdapter;

    Handler handler = new Handler();

    ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK &&
                                result.getData() != null) {

                            String time = result.getData().getStringExtra("alarmTime");

                            // Display alarm on home screen
                            alarmList.add(new Alarm(time));
                            alarmAdapter.notifyDataSetChanged();

                            // Schedule alarm
                            String[] parts = time.split(":");
                            int hour = Integer.parseInt(parts[0]);
                            int minute = Integer.parseInt(parts[1]);

                            scheduleAlarm(hour, minute);
                        }
                    });

    Runnable runnable = new Runnable() {
        @Override
        public void run() {

            Date date = new Date();

            tvTime.setText(new SimpleDateFormat(
                    "hh:mm:ss a",
                    Locale.getDefault()).format(date));

            tvDate.setText(new SimpleDateFormat(
                    "EEEE, dd MMMM yyyy",
                    Locale.getDefault()).format(date));

            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTime = findViewById(R.id.tvTime);
        tvDate = findViewById(R.id.tvDate);

        Button btnSetAlarm = findViewById(R.id.btnSetAlarm);
        Button btnTestAlarm = findViewById(R.id.btnTestAlarm);

        recyclerViewAlarms = findViewById(R.id.recyclerViewAlarms);

        alarmList = new ArrayList<>();

        alarmAdapter = new AlarmAdapter(alarmList, position -> {
            alarmList.remove(position);
            alarmAdapter.notifyItemRemoved(position);
        });

        recyclerViewAlarms.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewAlarms.setAdapter(alarmAdapter);

        btnSetAlarm.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddAlarmActivity.class);
            launcher.launch(intent);
        });

        btnTestAlarm.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AlarmRingActivity.class);
            startActivity(intent);
        });

        handler.post(runnable);
    }

    private void scheduleAlarm(int hour, int minute) {

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        if (calendar.before(Calendar.getInstance())) {
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        Intent intent = new Intent(this, AlarmReceiver.class);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this,
                hour * 100 + minute,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager alarmManager =
                (AlarmManager) getSystemService(ALARM_SERVICE);

        if (alarmManager != null) {
            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    calendar.getTimeInMillis(),
                    pendingIntent
            );
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
    }

}