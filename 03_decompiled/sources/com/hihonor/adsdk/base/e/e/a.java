package com.hihonor.adsdk.base.e.e;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.common.b.b;
import com.hihonor.adsdk.common.f.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsa = "SecInfoCache";
    private static String hnadsb;

    private a() {
    }

    public static synchronized void hnadsa(String str) {
        synchronized (a.class) {
            hnadsb = str;
            SharedPreferences.Editor hnadsb2 = t.hnadse().hnadsb();
            if (hnadsb2 != null && str != null) {
                hnadsb2.putString(c.x1.hnadsd, str);
                hnadsb2.putLong(c.x1.hnadse, System.currentTimeMillis());
                b.hnadsc(hnadsa, "save sec info.", new Object[0]);
                hnadsb2.apply();
            }
        }
    }

    public static synchronized String hnadsa() {
        String str;
        synchronized (a.class) {
            try {
                b.hnadsc(hnadsa, "get sec info.", new Object[0]);
                if (TextUtils.isEmpty(hnadsb)) {
                    hnadsb = t.hnadse().hnadsg(c.x1.hnadsd);
                }
                str = hnadsb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
