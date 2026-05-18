package com.zjwh.android_wh_physicalfitness.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.service.DaemonService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class WakeUpReceiver extends BroadcastReceiver {
    public static final String ACTION_CANCEL_JOB_ALARM_SUB = "com.zjwh.android_wh_physicalfitness.CANCEL_JOB_ALARM_SUB";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !ACTION_CANCEL_JOB_ALARM_SUB.equals(intent.getAction())) {
            return;
        }
        DaemonService.cancelJobAlarmSub();
        context.stopService(new Intent(context, (Class<?>) DaemonService.class));
    }
}
