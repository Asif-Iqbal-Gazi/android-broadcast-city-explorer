package com.example.broadcastsender;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    static final String PERMISSION = "com.example.broadcastsender.RECEIVE_EVENTS";
    static final String ACTION_ATTRACTIONS = "com.example.broadcastsender.ACTION_ATTRACTIONS";
    static final String ACTION_RESTAURANTS = "com.example.broadcastsender.ACTION_RESTAURANTS";

    private static final int PERMISSION_REQUEST_CODE = 1;

    private Intent pendingBroadcast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.aButton).setOnClickListener(v -> {
            Intent intent = new Intent(ACTION_ATTRACTIONS);
            intent.setFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
            checkPermissionAndSend(intent);
        });

        findViewById(R.id.rButton).setOnClickListener(v -> {
            Intent intent = new Intent(ACTION_RESTAURANTS);
            intent.setFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
            checkPermissionAndSend(intent);
        });
    }

    private void checkPermissionAndSend(Intent intent) {
        if (ActivityCompat.checkSelfPermission(this, PERMISSION) == PackageManager.PERMISSION_GRANTED) {
            sendBroadcast(intent, PERMISSION);
            Toast.makeText(this, "Broadcast sent", Toast.LENGTH_SHORT).show();
        } else {
            pendingBroadcast = intent;
            requestPermissions(new String[]{PERMISSION}, PERMISSION_REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        if (results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED) {
            if (pendingBroadcast != null) {
                sendBroadcast(pendingBroadcast, PERMISSION);
                Toast.makeText(this, "Broadcast sent", Toast.LENGTH_SHORT).show();
                pendingBroadcast = null;
            }
        } else {
            Toast.makeText(this, "Permission denied — broadcast not sent", Toast.LENGTH_SHORT).show();
        }
    }
}
