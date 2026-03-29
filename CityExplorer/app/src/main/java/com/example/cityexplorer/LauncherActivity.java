package com.example.cityexplorer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

public class LauncherActivity extends AppCompatActivity {

    private static final String PERMISSION = "com.example.broadcastsender.RECEIVE_EVENTS";
    private static final String ACTION_ATTRACTIONS = "com.example.broadcastsender.ACTION_ATTRACTIONS";
    private static final String ACTION_RESTAURANTS = "com.example.broadcastsender.ACTION_RESTAURANTS";
    private static final int PERMISSION_REQUEST_CODE = 1;

    private AttractionsReceiver attractionsReceiver;
    private RestaurantReceiver restaurantReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launcher);

        checkPermission();

        attractionsReceiver = new AttractionsReceiver();
        restaurantReceiver = new RestaurantReceiver();

        ContextCompat.registerReceiver(this, attractionsReceiver,
                new IntentFilter(ACTION_ATTRACTIONS), PERMISSION, null,
                ContextCompat.RECEIVER_EXPORTED);
        ContextCompat.registerReceiver(this, restaurantReceiver,
                new IntentFilter(ACTION_RESTAURANTS), PERMISSION, null,
                ContextCompat.RECEIVER_EXPORTED);
    }

    private void checkPermission() {
        if (ActivityCompat.checkSelfPermission(this, PERMISSION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{PERMISSION}, PERMISSION_REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        if (results.length > 0 && results[0] != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Permission denied — broadcasts will not be received", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(attractionsReceiver);
        unregisterReceiver(restaurantReceiver);
    }
}
