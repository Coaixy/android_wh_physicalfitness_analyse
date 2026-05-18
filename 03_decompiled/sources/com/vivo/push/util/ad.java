package com.vivo.push.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ad extends c {
    private static ad b;
    private static com.vivo.push.f.a d;
    private Map<String, byte[]> c = new ConcurrentHashMap();

    private synchronized void b(Context context) {
        try {
            if (!b("data_clear") && context != null) {
                Iterator<Map.Entry<String, ?>> it = a().getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(key)) {
                        if (!key.contains("_sub_") && !key.contains("_cache_")) {
                        }
                        c(key);
                    }
                }
                t.c("SharePreferenceManager", " old data clear ");
                a("data_clear");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized ad c() {
        ad adVar;
        synchronized (ad.class) {
            try {
                if (b == null) {
                    b = new ad();
                }
                if (d == null) {
                    d = new com.vivo.push.f.a();
                }
                adVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return adVar;
    }

    private List<String> e(String str) {
        Object a2;
        String[] split;
        if (this.f11720a == null) {
            t.c("SharePreferenceManager", " parsLocalIv error mContext is null ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Context context = this.f11720a;
            a2 = ah.a(context, context.getPackageName(), str);
        } catch (Exception e) {
            t.c("SharePreferenceManager", " parsLocalIv error e =" + e.getMessage());
        }
        if (a2 == null) {
            return null;
        }
        String str2 = new String(Base64.decode(a2.toString(), 2));
        if (!TextUtils.isEmpty(str2) && (split = str2.split(",#@")) != null && split.length >= 4) {
            for (String str3 : split) {
                arrayList.add(str3.replace(",#@", ""));
            }
            if (arrayList.size() >= 4) {
                return arrayList;
            }
        }
        return null;
    }

    public final synchronized void a(Context context) {
        try {
            if (this.f11720a == null) {
                this.f11720a = context;
                a(context, "com.vivo.push_preferences");
                List<String> e = e("local_iv");
                if (e != null && e.size() >= 4) {
                    this.c.put("com.vivo.push.a", d(e.get(1)));
                    this.c.put("com.vivo.push.b", d(e.get(2)));
                    this.c.put("com.vivo.push.c", d(e.get(3)));
                    this.c.put("com.vivo.push.d", d(e.get(0)));
                    b(this.f11720a);
                }
                t.a("SharePreferenceManager", " initSecureCode error list is null ");
                b(this.f11720a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final byte[] d() {
        byte[] bArr = this.c.get("com.vivo.push.c");
        return (bArr == null || bArr.length <= 0) ? d.a(this.f11720a) : bArr;
    }

    private static byte[] d(String str) {
        int i;
        byte[] bArr = null;
        try {
            String[] split = str.split(",");
            if (split.length > 0) {
                bArr = new byte[split.length];
                i = split.length;
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = Byte.parseByte(split[i2].trim());
            }
        } catch (Exception e) {
            t.a("SharePreferenceManager", "getCodeBytes error:" + e.getMessage());
        }
        return bArr;
    }

    public final byte[] e() {
        byte[] bArr = this.c.get("com.vivo.push.d");
        return (bArr == null || bArr.length <= 0) ? d.b(this.f11720a) : bArr;
    }
}
