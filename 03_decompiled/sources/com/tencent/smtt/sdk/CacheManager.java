package com.tencent.smtt.sdk;

import java.io.File;
import java.io.InputStream;
import java.util.Map;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        x a2 = x.a();
        if (a2 != null && a2.b()) {
            return ((Boolean) a2.c().c()).booleanValue();
        }
        Object a3 = com.tencent.smtt.utils.i.a("android.webkit.CacheManager", "cacheDisabled");
        if (a3 == null) {
            return false;
        }
        return ((Boolean) a3).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            return null;
        }
        return a2.c().a(str, z);
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        x a2 = x.a();
        return (File) ((a2 == null || !a2.b()) ? com.tencent.smtt.utils.i.a("android.webkit.CacheManager", "getCacheFileBaseDir") : a2.c().g());
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        x a2 = x.a();
        if (a2 != null && a2.b()) {
            return a2.c().g();
        }
        try {
            return com.tencent.smtt.utils.i.a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }
}
