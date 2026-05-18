package com.byazt.juy;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

@com.byazt.od.st(st = {0, 1, 40, 957})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CSJDownloadService extends Service {
    public static final String ix = "CSJDownloadService";
    public ek st;

    @com.byazt.od.st(st = {0, 1, 40, 2294})
    /* renamed from: com.byazt.juy.CSJDownloadService$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int ix;
        public final /* synthetic */ int l;
        public final /* synthetic */ Intent st;

        public AnonymousClass1(Intent intent, int i, int i2) {
            this.st = intent;
            this.ix = i;
            this.l = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ek ekVar = CSJDownloadService.this.st;
            if (ekVar != null) {
                ekVar.st(this.st, this.ix, this.l);
            }
        }
    }

    @Override // android.app.Service
    public native IBinder onBind(Intent intent);

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
