package com.hihonor.hianalytics.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.p2;
import com.hihonor.hianalytics.util.SystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class UserUnLockedBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5155a = false;

    public synchronized void a() {
        j2.a("UserUnLockedBroadcastReceiver_TAG", "start, isStarted:" + this.f5155a);
        if (this.f5155a) {
            return;
        }
        this.f5155a = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        a.a(SystemUtils.getContext(), this, intentFilter, false);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j2.c("UserUnLockedBroadcastReceiver_TAG", "Received action: " + intent.getAction());
        p2.a().h();
    }
}
