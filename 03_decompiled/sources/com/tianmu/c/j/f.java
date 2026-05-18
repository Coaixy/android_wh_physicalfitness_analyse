package com.tianmu.c.j;

import android.text.TextUtils;
import com.tianmu.ad.entity.AdSize;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private String f10673a;
    private String b;
    private int c;
    private int d;
    private int e;
    private int f;
    private AdSize g = new AdSize(640, 100);
    private int h;
    private int i;
    private int j;
    private boolean k;
    private double l;
    private int m;

    public f(String str, String str2, boolean z, int i, int i2, int i3, String str3, String str4, int i4, int i5, int i6, int i7, int i8, int i9, double d, int i10) {
        this.f10673a = str;
        this.b = str2;
        this.k = z;
        this.c = i;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.l = d;
        this.m = i10;
        a(str3);
    }

    public AdSize a() {
        return this.g;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.j;
    }

    public int f() {
        return this.h;
    }

    public String g() {
        return this.f10673a;
    }

    public int h() {
        return this.d;
    }

    public int i() {
        return this.i;
    }

    public int j() {
        return this.f;
    }

    public long k() {
        return (long) (this.l * 1000.0d);
    }

    public boolean l() {
        return this.m == 1;
    }

    public boolean m() {
        return this.k;
    }

    private void a(String str) {
        String[] strArr;
        String str2 = ":";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (str.contains("*")) {
                str2 = "\\*";
            } else if (!str.contains(":")) {
                strArr = null;
                if (strArr == null && strArr.length == 2) {
                    int parseInt = Integer.parseInt(strArr[0].trim());
                    int parseInt2 = Integer.parseInt(strArr[1].trim());
                    if (parseInt <= 0 || parseInt2 <= 0) {
                        return;
                    }
                    this.g = new AdSize(parseInt, parseInt2);
                    return;
                }
            }
            strArr = str.split(str2);
            if (strArr == null) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
