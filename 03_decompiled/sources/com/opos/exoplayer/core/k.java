package com.opos.exoplayer.core;

import java.util.HashSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f7849a = new HashSet<>();
    private static String b = "goog.exo.core";

    public static synchronized String a() {
        String str;
        synchronized (k.class) {
            str = b;
        }
        return str;
    }

    public static synchronized void a(String str) {
        synchronized (k.class) {
            if (f7849a.add(str)) {
                b += ", " + str;
            }
        }
    }
}
