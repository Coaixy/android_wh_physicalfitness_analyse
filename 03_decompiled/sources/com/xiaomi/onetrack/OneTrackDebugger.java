package com.xiaomi.onetrack;

import android.content.Context;
import android.content.Intent;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.oaid.a;
import ijiami_1011.s.s.s;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class OneTrackDebugger {

    /* renamed from: a, reason: collision with root package name */
    private static volatile OneTrackDebugger f11855a;
    private static String b = s.d(new byte[]{6, 9, 88, Ascii.ETB, 73, 91, 0, 10, 95, 89, Ascii.EM, 9, 11, 3, 65, 75, 80, 81, 10, 75, 93, 68, 83, 3, 7, 19, 82, 94, 84, SignedBytes.MAX_POWER_OF_TWO, 79, 35, 94, 95, 86, Ascii.DC2, 50, 15, 91, 93, 94, 69, 50, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 0}, "ef5912");
    private ConcurrentHashMap<Long, Configuration> c = new ConcurrentHashMap<>();

    private OneTrackDebugger() {
    }

    public static OneTrackDebugger getInstance() {
        if (f11855a == null) {
            synchronized (OneTrackDebugger.class) {
                try {
                    if (f11855a == null) {
                        f11855a = new OneTrackDebugger();
                    }
                } finally {
                }
            }
        }
        return f11855a;
    }

    public String getInstanceId() {
        return o.a().b();
    }

    public String getOaid(Context context) {
        return a.a().a(context.getApplicationContext());
    }

    public ConcurrentHashMap<Long, Configuration> getSdkConfig() {
        return this.c;
    }

    public void setSdkConfig(Configuration configuration) {
        this.c.put(Long.valueOf(System.currentTimeMillis()), configuration);
    }

    public void startDebugger() {
        try {
            com.xiaomi.onetrack.f.a.b().startService(new Intent(com.xiaomi.onetrack.f.a.b(), Class.forName(b)));
        } catch (Throwable th) {
            th.getMessage();
            s.d(new byte[]{69, Ascii.ETB, 5, Ascii.DC4, Ascii.SYN, 33, 4, 7, 71, 87, 80, 3, 68}, "6cdfbe");
        }
    }
}
