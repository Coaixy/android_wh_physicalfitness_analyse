package com.byazt.ch;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.byazt.ch.st;

@com.byazt.od.st(st = {0, 1, 792, 2160})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BinderPoolService extends Service {
    public Binder st = new st.BinderC0135st();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.st;
    }

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();
}
