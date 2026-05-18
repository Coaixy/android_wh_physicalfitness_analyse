package com.byazt.stf;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

@com.byazt.od.st(st = {0, 1, 314, com.umeng.analytics.pro.k.b})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloadHandleService extends Service {
    public static final String st = "DownloadHandleService";

    @com.byazt.od.st(st = {0, 1, 314, 1269})
    /* renamed from: com.byazt.stf.DownloadHandleService$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int st;

        public AnonymousClass1(int i) {
            this.st = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.byazt.juy.k.st().ek(this.st);
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    private native void st(Intent intent);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
