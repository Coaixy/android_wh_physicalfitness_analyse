package com.kuaishou.weapon.p0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cp {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f6378a = false;
    private static volatile boolean b = true;

    static {
        try {
            f6378a = ((Boolean) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("is64Bit", null).invoke(Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getRuntime", null).invoke(null, null), null)).booleanValue();
        } catch (Exception unused) {
            f6378a = false;
        }
        b = System.getProperty("java.vm.version").startsWith("2");
    }

    public static boolean a() {
        return f6378a;
    }

    public static boolean b() {
        return b;
    }
}
