package com.umeng.analytics.pro;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cp {

    /* renamed from: a, reason: collision with root package name */
    public final String f11257a;
    public final byte b;
    public final short c;

    public cp() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(cp cpVar) {
        return this.b == cpVar.b && this.c == cpVar.c;
    }

    public String toString() {
        return "<TField name:'" + this.f11257a + "' type:" + ((int) this.b) + " field-id:" + ((int) this.c) + ">";
    }

    public cp(String str, byte b, short s) {
        this.f11257a = str;
        this.b = b;
        this.c = s;
    }
}
