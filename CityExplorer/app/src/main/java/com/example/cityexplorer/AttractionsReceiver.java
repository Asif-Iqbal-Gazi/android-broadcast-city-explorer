package com.example.cityexplorer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AttractionsReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Intent launch = new Intent(context, AttractionsActivity.class);
        launch.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(launch);
    }
}
