package com.amap.api.navi.view.statusbar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.huawei.openalliance.ad.constant.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class StatusBarVolumeReceiver extends BroadcastReceiver {
    private OnVolumeChangeCallBack mOnVolumeChangeCallBack = null;

    public interface OnVolumeChangeCallBack {
        void onVolumeUpdate();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        OnVolumeChangeCallBack onVolumeChangeCallBack;
        if (!TextUtils.equals(intent.getAction(), x.co) || (onVolumeChangeCallBack = this.mOnVolumeChangeCallBack) == null) {
            return;
        }
        onVolumeChangeCallBack.onVolumeUpdate();
    }

    public void register(Context context) {
        if (context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(x.co);
            try {
                context.registerReceiver(this, intentFilter);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void setOnVolumeChangeCallBack(OnVolumeChangeCallBack onVolumeChangeCallBack) {
        this.mOnVolumeChangeCallBack = onVolumeChangeCallBack;
    }

    public void unRegister(Context context) {
        if (context != null) {
            try {
                context.unregisterReceiver(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
