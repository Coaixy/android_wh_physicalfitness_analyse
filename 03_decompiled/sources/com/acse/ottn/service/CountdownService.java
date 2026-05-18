package com.acse.ottn.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class CountdownService extends Service {

    /* renamed from: a, reason: collision with root package name */
    public static String f2167a = "CountdownService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
