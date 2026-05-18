package com.opos.mobad.template.cmn;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.efs.sdk.base.core.util.NetworkUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class af {

    public interface a {
        void a();

        void a(Bitmap bitmap);
    }

    public static int a(Context context, float f) {
        if (context == null) {
            com.opos.cmn.an.f.a.a("Utils", "compareToScreenRatio but null context");
            return -1;
        }
        float c = com.opos.cmn.an.h.f.a.c(context) / com.opos.cmn.an.h.f.a.b(context);
        com.opos.cmn.an.f.a.b("Utils", "ratio = " + c + ", targetRatio =" + f);
        if (f > c) {
            return 1;
        }
        return c == f ? 0 : -1;
    }

    public static boolean b(Context context) {
        return context != null && context.getResources().getConfiguration().densityDpi > DisplayMetrics.DENSITY_DEVICE_STABLE;
    }

    public static String a(Context context) {
        char c;
        String h = com.opos.cmn.an.h.c.a.h(context);
        int hashCode = h.hashCode();
        if (hashCode == -1068855134) {
            if (h.equals("mobile")) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode == 1653) {
            if (h.equals(NetworkUtil.NETWORK_CLASS_2G)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 1684) {
            if (h.equals(NetworkUtil.NETWORK_CLASS_3G)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 1715) {
            if (h.equals(NetworkUtil.NETWORK_CLASS_4G)) {
                c = 5;
            }
            c = 65535;
        } else if (hashCode == 1746) {
            if (h.equals(NetworkUtil.NETWORK_CLASS_5G)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 3387192) {
            if (hashCode == 3649301 && h.equals(NetworkUtil.NETWORK_TYPE_WIFI)) {
                c = 3;
            }
            c = 65535;
        } else {
            if (h.equals("none")) {
                c = 6;
            }
            c = 65535;
        }
        return c != 0 ? c != 1 ? c != 2 ? c != 3 ? "4G" : "WLAN" : "5G" : "3G" : "2G";
    }

    public static void a(final com.opos.mobad.d.d.a aVar, final String str, final a aVar2) {
        if (aVar2 == null) {
            return;
        }
        if (aVar == null) {
            aVar2.a();
            return;
        }
        if (TextUtils.isEmpty(str)) {
            aVar2.a();
        }
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.template.cmn.af.1
            @Override // java.lang.Runnable
            public void run() {
                Bitmap b = com.opos.mobad.d.d.a.this.b(str);
                if (b == null) {
                    aVar2.a();
                } else {
                    aVar2.a(b);
                }
            }
        });
    }

    public static void a(Object obj, String str, Object obj2) {
        com.opos.cmn.b.b.a aVar = new com.opos.cmn.b.b.a(obj.getClass());
        aVar.a(aVar.a(str), obj, obj2);
    }
}
