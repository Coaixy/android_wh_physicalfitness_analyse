package com.oplus.log.d;

import android.text.TextUtils;
import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f7147a = {null, null, null, null, null, null, null, null, null, null, "9.0", "9.5", "10.0", "10.5", null};

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final String f7148a = d.b("ro.rom.version");
    }

    public static int a() {
        new StringBuilder(" getOSVERSION ").append(a.f7148a);
        for (int length = f7147a.length - 2; length >= 0; length--) {
            StringBuilder sb = new StringBuilder(" VERSIONS[ ");
            sb.append(length);
            sb.append("]");
            String[] strArr = f7147a;
            sb.append(strArr[length]);
            String str = a.f7148a;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strArr[length])) {
                if (!str.startsWith(strArr[length])) {
                    if (!str.startsWith(g.o + strArr[length])) {
                        if (str.startsWith(g.p + strArr[length])) {
                        }
                    }
                }
                return length + 1;
            }
        }
        return 0;
    }

    public static String b() {
        return b("ro.rom.version");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception e) {
            if (!com.oplus.log.b.c()) {
                return "unknown";
            }
            e.printStackTrace();
            return "unknown";
        }
    }
}
