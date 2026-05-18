package com.yfanads.android.oaid.impl;

import android.os.IBinder;
import android.util.Log;
import com.acse.ottn.p3;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f12559a;

    public q() {
        Method declaredMethod;
        this.f12559a = null;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            if (!((String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, "ro.build.uiversion", "")).contains("360UI") || (declaredMethod = Class.forName("android.os.ServiceManager").getDeclaredMethod("getService", String.class)) == null) {
                return;
            }
            this.f12559a = (IBinder) declaredMethod.invoke(null, "qikuid");
        } catch (Exception e) {
            Log.e("QikuIdmanager", "Failure get qikuid service", e);
        }
    }
}
