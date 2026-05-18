package com.igexin.push.config;

import android.os.Bundle;
import com.igexin.push.g.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static b f6049a;

    private b() {
    }

    public static synchronized b a() {
        b bVar;
        synchronized (b.class) {
            try {
                if (f6049a == null) {
                    f6049a = new b();
                }
                bVar = f6049a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public static boolean b() {
        try {
            Bundle bundle = o.b(com.igexin.push.core.e.l).metaData;
            if (bundle == null || !bundle.keySet().contains("PUSH_DOMAIN")) {
                return true;
            }
            com.igexin.c.a.c.a.b(h.f6054a, "PUSH_DOMAIN:" + bundle.getString("PUSH_DOMAIN"));
            String string = bundle.getString("PUSH_DOMAIN");
            SDKUrlConfig.setXfrAddressIps(new String[]{"socket://xfr." + string + ":5224"});
            StringBuilder sb = new StringBuilder("XFR_ADDRESS_IPS:");
            sb.append(SDKUrlConfig.getXfrAddress()[0]);
            com.igexin.c.a.c.a.b(h.f6054a, sb.toString());
            SDKUrlConfig.XFR_ADDRESS_BAK = new String[]{"socket://xfr_bak." + string + ":5224"};
            StringBuilder sb2 = new StringBuilder("XFR_ADDRESS_IPS_BAK:");
            sb2.append(SDKUrlConfig.XFR_ADDRESS_BAK[0]);
            com.igexin.c.a.c.a.a(sb2.toString(), new Object[0]);
            SDKUrlConfig.BI_ADDRESS_IPS = new String[]{"https://bi." + string + "/api.php"};
            StringBuilder sb3 = new StringBuilder("BI_ADDRESS_IPS:");
            sb3.append(SDKUrlConfig.BI_ADDRESS_IPS[0]);
            com.igexin.c.a.c.a.b(h.f6054a, sb3.toString());
            SDKUrlConfig.CONFIG_ADDRESS_IPS = new String[]{"https://config." + string + "/api.php"};
            StringBuilder sb4 = new StringBuilder("CONFIG_ADDRESS_IPS:");
            sb4.append(SDKUrlConfig.CONFIG_ADDRESS_IPS[0]);
            com.igexin.c.a.c.a.b(h.f6054a, sb4.toString());
            return true;
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            com.igexin.c.a.c.a.a(e.toString(), new Object[0]);
            return true;
        }
    }

    private static String c() {
        return null;
    }

    private static int d() {
        return 0;
    }
}
