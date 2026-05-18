package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import com.acse.ottn.p3;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bs {
    private static <T> T a(String str, T t, com.kwad.sdk.g.b<String, T> bVar) {
        String ig = ig(str);
        if (ig == null) {
            return t;
        }
        try {
            return bVar.apply(ig);
        } catch (Throwable unused) {
            return t;
        }
    }

    @SuppressLint({"PrivateApi"})
    private static Object b(String str, Class[] clsArr, Object... objArr) {
        try {
            return ab.a("android.os.SystemProperties", str, clsArr, objArr);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
            return null;
        }
    }

    public static String get(String str) {
        Object b = b(p3.f, new Class[]{String.class}, str);
        return b instanceof String ? (String) b : ig(str);
    }

    public static boolean getBoolean(String str, boolean z) {
        Object b = b("getBoolean", new Class[]{String.class, Boolean.TYPE}, str, Boolean.valueOf(z));
        return b instanceof Boolean ? ((Boolean) b).booleanValue() : ((Boolean) a(str, Boolean.valueOf(z), new com.kwad.sdk.g.b<String, Boolean>() { // from class: com.kwad.sdk.utils.bs.4
            private static Boolean ik(String str2) {
                return Boolean.valueOf(Boolean.parseBoolean(str2));
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ Boolean apply(String str2) {
                return ik(str2);
            }
        })).booleanValue();
    }

    public static int getInt(String str, int i) {
        Object b = b("getInt", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
        return b instanceof Integer ? ((Integer) b).intValue() : ((Integer) a(str, Integer.valueOf(i), new com.kwad.sdk.g.b<String, Integer>() { // from class: com.kwad.sdk.utils.bs.2
            private static Integer ii(String str2) {
                return Integer.valueOf(Integer.parseInt(str2));
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ Integer apply(String str2) {
                return ii(str2);
            }
        })).intValue();
    }

    public static long getLong(String str, long j) {
        Object b = b("getLong", new Class[]{String.class, Long.TYPE}, str, Long.valueOf(j));
        return b instanceof Long ? ((Long) b).longValue() : ((Long) a(str, Long.valueOf(j), new com.kwad.sdk.g.b<String, Long>() { // from class: com.kwad.sdk.utils.bs.3
            private static Long ij(String str2) {
                return Long.valueOf(Long.parseLong(str2));
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ Long apply(String str2) {
                return ij(str2);
            }
        })).longValue();
    }

    private static String ig(String str) {
        try {
            return com.kwad.sdk.crash.utils.h.c(Runtime.getRuntime().exec("getprop " + str).getInputStream());
        } catch (IOException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return null;
        }
    }

    public static String get(String str, String str2) {
        Object b = b(p3.f, new Class[]{String.class, String.class}, str, str2);
        if (b instanceof String) {
            return (String) b;
        }
        return (String) a(str, str2, new com.kwad.sdk.g.b<String, String>() { // from class: com.kwad.sdk.utils.bs.1
            private static String ih(String str3) {
                return str3;
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ String apply(String str3) {
                return ih(str3);
            }
        });
    }
}
