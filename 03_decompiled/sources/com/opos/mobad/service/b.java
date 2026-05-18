package com.opos.mobad.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f8659a = new AtomicBoolean(false);

    public static void a() {
        try {
            if (f8659a.compareAndSet(true, false)) {
                com.opos.cmn.an.f.a.a("LocationTool", MiPushClient.COMMAND_UNREGISTER);
                com.opos.mobad.d.b.b.a().b();
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("LocationTool", "", e);
        }
    }

    public static boolean b() {
        return f8659a.get();
    }

    public static double[] c() {
        try {
            return com.opos.mobad.d.b.b.a().c();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("LocationTool", "", e);
            return new double[]{0.0d, 0.0d};
        }
    }

    public static void a(Context context) {
        if (context != null) {
            try {
                if (f8659a.compareAndSet(false, true)) {
                    com.opos.cmn.an.f.a.a("LocationTool", MiPushClient.COMMAND_REGISTER);
                    com.opos.mobad.d.b.b.a().a(context);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("LocationTool", "", e);
            }
        }
    }
}
