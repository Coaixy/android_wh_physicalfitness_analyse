package com.hihonor.adsdk.common.f;

import android.app.Application;
import com.yfanads.android.qapp.Val;
import java.lang.ref.SoftReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsb = "AdtUtil";
    private SoftReference<Application> hnadsa;

    public static final class b {
        private static final a hnadsa = new a();

        private b() {
        }
    }

    private Application hnadsa() {
        try {
            return (Application) Class.forName(Val.AT).getMethod("currentApplication", null).invoke(null, null);
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsb, "currentApplication, getMethod currentApplication error, Exception: " + th.getMessage(), new Object[0]);
            return null;
        }
    }

    private Application hnadsc() {
        try {
            return (Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", null).invoke(null, null);
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsb, "getInitialApplication, getMethod getInitialApplication error, Exception: " + th.getMessage(), new Object[0]);
            return null;
        }
    }

    public static a hnadsd() {
        return b.hnadsa;
    }

    public Application hnadsb() {
        SoftReference<Application> softReference = this.hnadsa;
        if (softReference == null || softReference.get() == null) {
            Application hnadsa = hnadsa();
            if (hnadsa == null) {
                hnadsa = hnadsc();
            }
            this.hnadsa = new SoftReference<>(hnadsa);
        }
        return this.hnadsa.get();
    }

    private a() {
        this.hnadsa = null;
    }
}
