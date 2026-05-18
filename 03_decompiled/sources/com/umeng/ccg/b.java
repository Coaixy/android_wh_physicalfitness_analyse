package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f11330a = true;
    private static volatile boolean b = true;
    private static volatile boolean c = true;
    private static volatile boolean d = true;
    private static Map<String, Boolean> f = new HashMap();
    private static Object e = new Object();

    public static boolean a() {
        boolean z;
        synchronized (e) {
            z = f11330a;
        }
        return z;
    }

    public static boolean b() {
        boolean z;
        synchronized (e) {
            z = b;
        }
        return z;
    }

    public static boolean c() {
        boolean z;
        synchronized (e) {
            z = c;
        }
        return z;
    }

    public static boolean d() {
        boolean z;
        synchronized (e) {
            z = d;
        }
        return z;
    }

    public static void a(boolean z) {
        synchronized (e) {
            d = z;
            f.put(a.e, Boolean.valueOf(z));
        }
    }

    public static boolean a(String str) {
        boolean booleanValue;
        synchronized (e) {
            try {
                booleanValue = f.containsKey(str) ? f.get(str).booleanValue() : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }
}
