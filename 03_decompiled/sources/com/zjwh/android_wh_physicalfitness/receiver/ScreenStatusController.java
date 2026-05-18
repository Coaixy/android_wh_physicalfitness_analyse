package com.zjwh.android_wh_physicalfitness.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.igexin.sdk.PushConsts;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ScreenStatusController {
    private Context mContext;
    private IntentFilter mScreenStatusFilter;
    private ScreenStatusListener mScreenStatusListener = null;
    private BroadcastReceiver mScreenStatusReceiver = null;

    public ScreenStatusController(Context context) {
        this.mScreenStatusFilter = null;
        this.mContext = context;
        IntentFilter intentFilter = new IntentFilter();
        this.mScreenStatusFilter = intentFilter;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        this.mScreenStatusFilter.addAction("android.intent.action.SCREEN_OFF");
        this.mScreenStatusFilter.addAction(PushConsts.ACTION_BROADCAST_USER_PRESENT);
    }

    public void setScreenStatusListener(ScreenStatusListener l) {
        this.mScreenStatusListener = l;
    }

    public void startListen() {
        if (this.mContext != null) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.zjwh.android_wh_physicalfitness.receiver.ScreenStatusController.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    if ("android.intent.action.SCREEN_ON".equals(action)) {
                        if (ScreenStatusController.this.mScreenStatusListener != null) {
                            ScreenStatusController.this.mScreenStatusListener.onScreenOn();
                        }
                    } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                        if (ScreenStatusController.this.mScreenStatusListener != null) {
                            ScreenStatusController.this.mScreenStatusListener.onScreenOff();
                        }
                    } else {
                        if (!PushConsts.ACTION_BROADCAST_USER_PRESENT.equals(action) || ScreenStatusController.this.mScreenStatusListener == null) {
                            return;
                        }
                        ScreenStatusController.this.mScreenStatusListener.userPresent();
                    }
                }
            };
            this.mScreenStatusReceiver = broadcastReceiver;
            this.mContext.registerReceiver(broadcastReceiver, this.mScreenStatusFilter);
        }
    }

    public void stopListen() {
        try {
            Context context = this.mContext;
            if (context != null) {
                context.unregisterReceiver(this.mScreenStatusReceiver);
                this.mScreenStatusReceiver = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
