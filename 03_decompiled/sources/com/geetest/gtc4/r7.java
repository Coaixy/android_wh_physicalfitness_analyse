package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class r7 extends s1 {
    public final String d;

    public r7(String str) {
        super(p5.UNICODE_STRING);
        this.d = str;
    }

    @Override // com.geetest.gtc4.s1, com.geetest.gtc4.f3
    public final boolean equals(Object obj) {
        if (!(obj instanceof r7) || !super.equals(obj)) {
            return false;
        }
        r7 r7Var = (r7) obj;
        String str = this.d;
        return str == null ? r7Var.d == null : str.equals(r7Var.d);
    }

    @Override // com.geetest.gtc4.s1, com.geetest.gtc4.f3
    public final int hashCode() {
        if (this.d == null) {
            return 0;
        }
        return this.d.hashCode() + super.hashCode();
    }

    public final String toString() {
        String str = this.d;
        return str == null ? com.igexin.push.core.b.m : str;
    }
}
