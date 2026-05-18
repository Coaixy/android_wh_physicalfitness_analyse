package com.umeng.analytics.pro;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class cs {

    /* renamed from: a, reason: collision with root package name */
    public final String f11260a;
    public final byte b;
    public final int c;

    public cs() {
        this("", (byte) 0, 0);
    }

    public boolean a(cs csVar) {
        return this.f11260a.equals(csVar.f11260a) && this.b == csVar.b && this.c == csVar.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof cs) {
            return a((cs) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f11260a + "' type: " + ((int) this.b) + " seqid:" + this.c + ">";
    }

    public cs(String str, byte b, int i) {
        this.f11260a = str;
        this.b = b;
        this.c = i;
    }
}
