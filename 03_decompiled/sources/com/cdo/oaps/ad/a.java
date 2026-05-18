package com.cdo.oaps.ad;

import android.util.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3958a = "Y29tLm9uZXBsdXMubWFya2V0";
    public static final String b = "Y29tLm9wcG8ubWFya2V0";
    public static final String c = "b3Bwbw==";

    public static String a() {
        return b(f3958a);
    }

    public static String b() {
        return b(b);
    }

    public static String c() {
        return b(c);
    }

    public static String a(String str) {
        return new String(Base64.encode(str.getBytes(), 0));
    }

    public static String b(String str) {
        return new String(Base64.decode(str, 0));
    }
}
