package com.example.timepicker_alarm;

import static androidx.core.content.ContextCompat.startActivity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class AlarmReceiver extends BroadcastReceiver {


    @Override
    public void onReceive(Context context, Intent intent) {


        Intent activityIntent = new Intent(context, WakeUpActivity.class);
        activityIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // Required since not from Activity

        context.startActivity(activityIntent);
    }



}