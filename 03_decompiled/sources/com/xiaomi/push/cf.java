package com.xiaomi.push;

import java.net.InetSocketAddress;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class cf {

    /* renamed from: a, reason: collision with root package name */
    private int f12102a;

    /* renamed from: a, reason: collision with other field name */
    private String f225a;

    public cf(String str, int i) {
        this.f225a = str;
        this.f12102a = i;
    }

    public final int a() {
        return this.f12102a;
    }

    public final String toString() {
        if (this.f12102a <= 0) {
            return this.f225a;
        }
        return this.f225a + ":" + this.f12102a;
    }

    public static cf a(String str, int i) {
        int lastIndexOf = str.lastIndexOf(":");
        if (lastIndexOf != -1) {
            String substring = str.substring(0, lastIndexOf);
            try {
                int parseInt = Integer.parseInt(str.substring(lastIndexOf + 1));
                if (parseInt > 0) {
                    i = parseInt;
                }
            } catch (NumberFormatException unused) {
            }
            str = substring;
        }
        return new cf(str, i);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final String m309a() {
        return this.f225a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m308a(String str, int i) {
        cf a2 = a(str, i);
        return new InetSocketAddress(a2.m309a(), a2.a());
    }
}
