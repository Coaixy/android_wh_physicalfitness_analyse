package com.hihonor.hianalytics.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.p2;
import com.hihonor.hianalytics.hnha.r3;
import com.hihonor.hianalytics.hnha.t3;
import com.hihonor.hianalytics.receiver.MonitorReceiver;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.hianalytics.util.j;
import com.igexin.push.core.b;
import com.igexin.sdk.PushConsts;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class MonitorReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5154a = false;
    private long b = 0;
    private String c = "";

    public String a(boolean z) {
        if (!TextUtils.isEmpty(this.c) && !"2G".equals(this.c)) {
            return this.c;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        if (!z && elapsedRealtime < com.heytap.mcssdk.constant.a.n) {
            return this.c;
        }
        this.b = SystemClock.elapsedRealtime();
        String a2 = j.a();
        this.c = a2;
        return a2;
    }

    public boolean b(boolean z) {
        if (!TextUtils.isEmpty(this.c) && !"2G".equals(this.c)) {
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        if (!z && elapsedRealtime < com.heytap.mcssdk.constant.a.n) {
            return false;
        }
        this.b = SystemClock.elapsedRealtime();
        String a2 = j.a();
        this.c = a2;
        return (TextUtils.isEmpty(a2) || "2G".equals(this.c)) ? false : true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        final String action = intent == null ? null : intent.getAction();
        t3.f(new r3() { // from class: uc0
            @Override // java.lang.Runnable
            public final void run() {
                MonitorReceiver.this.a(action, context);
            }
        });
    }

    public synchronized void a() {
        if (this.f5154a) {
            return;
        }
        this.f5154a = true;
        this.c = j.a();
        this.b = SystemClock.elapsedRealtime();
        j2.a("MonitorReceiver", "start networkType=" + this.c);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction(b.N);
        a.a(SystemUtils.getContext(), this, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Context context) {
        j2.a("MonitorReceiver", "onReceive action=" + str + ",context=" + context);
        if (PushConsts.ACTION_BROADCAST_NETWORK_CHANGE.equals(str)) {
            this.b = SystemClock.elapsedRealtime();
            this.c = j.a();
        }
        p2.e().c();
    }
}
