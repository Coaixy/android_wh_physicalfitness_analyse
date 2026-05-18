package com.opos.cmn.an.f.b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Boolean f7222a;
    private static volatile Boolean b;

    public static synchronized void a(boolean z) {
        synchronized (a.class) {
            b = Boolean.valueOf(z);
        }
    }

    public static synchronized boolean b(Context context) {
        Boolean bool;
        boolean booleanValue;
        synchronized (a.class) {
            try {
                if (f7222a == null) {
                    try {
                        if (Build.VERSION.SDK_INT > 29) {
                            if (context != null) {
                                if (Settings.Global.getInt(context.getApplicationContext().getContentResolver(), "oplus_customize_system_stable_plan_switch") == 0) {
                                    bool = Boolean.FALSE;
                                    f7222a = bool;
                                }
                            }
                        }
                        bool = Boolean.TRUE;
                        f7222a = bool;
                    } catch (Throwable unused) {
                    }
                }
                if (f7222a == null) {
                    f7222a = Boolean.TRUE;
                }
                booleanValue = f7222a.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    public static synchronized boolean a(Context context) {
        synchronized (a.class) {
            if (Build.VERSION.SDK_INT <= 29) {
                return true;
            }
            if (b != null) {
                return b.booleanValue();
            }
            return b(context);
        }
    }
}
