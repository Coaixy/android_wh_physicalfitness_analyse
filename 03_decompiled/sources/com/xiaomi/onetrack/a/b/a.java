package com.xiaomi.onetrack.a.b;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11863a = 0;
    public static final int b = 1;
    public static final int c = 2;
    private static final String d = s.d(new byte[]{118, 81, 121, 12, 12, 10, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO}, "754cbc");
    private int e;
    private String f;
    private long g;
    private String h = "";
    private String i = "";
    private String j = "";
    private int k = 0;

    public String a() {
        return this.j;
    }

    public int b() {
        return this.e;
    }

    public String c() {
        return this.f;
    }

    public long d() {
        return this.g;
    }

    public String e() {
        return this.h;
    }

    public String f() {
        return this.i;
    }

    public int g() {
        return this.k;
    }

    public boolean h() {
        try {
            if (TextUtils.isEmpty(this.f) || TextUtils.isEmpty(this.h)) {
                return false;
            }
            return !TextUtils.isEmpty(this.i);
        } catch (Exception e) {
            p.a(d, s.d(new byte[]{82, 88, 84, 5, 10, Ascii.ETB, 32, 1, Byte.MAX_VALUE, 95, 89, 15, 69, 95, 67, 70, 8, 68, 55, 4, 94, 89, 83, 70, 84, 66, 67, 9, 19, 13}, "101fa7") + e.getMessage());
            return false;
        }
    }

    public void a(int i) {
        this.e = i;
    }

    public void b(int i) {
        this.k = i;
    }

    public void c(String str) {
        this.h = str;
    }

    public void d(String str) {
        this.i = str;
    }

    public void a(long j) {
        this.g = j;
    }

    public void b(String str) {
        this.f = str;
    }

    public void a(String str) {
        this.j = str;
    }
}
