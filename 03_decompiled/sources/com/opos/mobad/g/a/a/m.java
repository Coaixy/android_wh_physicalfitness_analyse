package com.opos.mobad.g.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f8270a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public m(int i, int i2, int i3, String str) {
        this.f8270a = i;
        this.b = i2;
        this.d = i3;
        this.c = a(i2, i3);
        this.e = str;
    }

    private static int a(int i, int i2) {
        if (i != 1001 || i2 < 101000) {
            return i2;
        }
        return -1;
    }

    public String toString() {
        return "ErrorObject{channel=" + this.f8270a + ", oriChannel=" + this.b + ", code=" + this.c + ", oriCode=" + this.d + ", msg='" + this.e + "'}";
    }

    public static m a(int i, int i2, int i3, String str) {
        return new m(i, i2, i3, str);
    }
}
