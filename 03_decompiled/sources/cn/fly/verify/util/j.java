package cn.fly.verify.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import cn.fly.verify.ai;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static ConnectivityManager f1652a;
    private static j c;
    public volatile Network b;
    private ConnectivityManager.NetworkCallback d;

    private j(Context context) {
        try {
            f1652a = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable unused) {
        }
    }

    public static j a(Context context) {
        if (c == null) {
            synchronized (j.class) {
                try {
                    if (c == null) {
                        c = new j(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a() {
        try {
            if (f1652a != null && this.d != null) {
                this.b = null;
                f1652a.unregisterNetworkCallback(this.d);
            }
            ai.b();
            cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "release cell");
        } catch (Throwable unused) {
        }
    }
}
