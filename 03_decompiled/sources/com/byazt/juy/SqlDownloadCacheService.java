package com.byazt.juy;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

@com.byazt.od.st(st = {0, 1, 40, 1759})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SqlDownloadCacheService extends Service {
    public static final String st = "SqlDownloadCacheService";

    public static native void st(Context context, ServiceConnection serviceConnection);

    @Override // android.app.Service
    public native IBinder onBind(Intent intent);

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
