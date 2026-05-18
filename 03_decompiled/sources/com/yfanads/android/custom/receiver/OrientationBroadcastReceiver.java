package com.yfanads.android.custom.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class OrientationBroadcastReceiver extends BroadcastReceiver {
    private final OrientationCallback callback;
    private int oldOrientation;

    public interface OrientationCallback {
        void onOrientationChanged(boolean z);
    }

    public OrientationBroadcastReceiver(OrientationCallback orientationCallback) {
        this.callback = orientationCallback;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED")) {
            return;
        }
        Configuration configuration = context.getResources().getConfiguration();
        YFLog.high("onReceive old:" + this.oldOrientation + "|new:" + configuration.orientation);
        int i = configuration.orientation;
        if (i != this.oldOrientation) {
            this.oldOrientation = i;
            boolean z = i == 2;
            OrientationCallback orientationCallback = this.callback;
            if (orientationCallback != null) {
                orientationCallback.onOrientationChanged(z);
            }
        }
    }
}
