package com.amap.api.navi.view.statusbar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.igexin.push.core.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TimeChangeBroadcastReceiver extends BroadcastReceiver {
    private static TimeChangeBroadcastReceiver mTimeChangeReceiver;
    private volatile boolean isRegister = false;
    private List<OnTimeChangeCallBack> mCallBackList = new ArrayList();

    public interface OnTimeChangeCallBack {
        void onUpdate();
    }

    private TimeChangeBroadcastReceiver() {
    }

    public static synchronized TimeChangeBroadcastReceiver getInstance() {
        TimeChangeBroadcastReceiver timeChangeBroadcastReceiver;
        synchronized (TimeChangeBroadcastReceiver.class) {
            try {
                if (mTimeChangeReceiver == null) {
                    mTimeChangeReceiver = new TimeChangeBroadcastReceiver();
                }
                timeChangeBroadcastReceiver = mTimeChangeReceiver;
            } catch (Throwable th) {
                throw th;
            }
        }
        return timeChangeBroadcastReceiver;
    }

    private void register(Context context) {
        if (context != null) {
            try {
                if (this.isRegister) {
                    return;
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.TIME_TICK");
                intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter.addAction("android.intent.action.DATE_CHANGED");
                intentFilter.addAction(b.N);
                context.getApplicationContext().registerReceiver(this, intentFilter);
                this.isRegister = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void unRegister(Context context) {
        if (context != null) {
            try {
                if (this.isRegister) {
                    context.getApplicationContext().unregisterReceiver(this);
                    this.isRegister = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (mTimeChangeReceiver != null) {
            mTimeChangeReceiver = null;
        }
    }

    public synchronized void addOnTimeChangeCallBack(Context context, OnTimeChangeCallBack onTimeChangeCallBack) {
        try {
            if (this.mCallBackList.isEmpty()) {
                register(context);
            }
            if (!this.mCallBackList.contains(onTimeChangeCallBack)) {
                this.mCallBackList.add(onTimeChangeCallBack);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (TextUtils.equals(action, "android.intent.action.TIME_TICK") || TextUtils.equals(action, "android.intent.action.TIMEZONE_CHANGED") || TextUtils.equals(action, "android.intent.action.DATE_CHANGED") || TextUtils.equals(action, b.N)) {
            for (OnTimeChangeCallBack onTimeChangeCallBack : this.mCallBackList) {
                if (onTimeChangeCallBack != null) {
                    try {
                        onTimeChangeCallBack.onUpdate();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public synchronized void removeOnTimeChangeCallBack(Context context, OnTimeChangeCallBack onTimeChangeCallBack) {
        if (this.mCallBackList.contains(onTimeChangeCallBack) && this.mCallBackList.remove(onTimeChangeCallBack) && this.mCallBackList.isEmpty()) {
            unRegister(context);
        }
    }
}
