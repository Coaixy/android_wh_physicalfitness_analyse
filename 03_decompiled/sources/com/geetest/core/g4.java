package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class g4 extends h4 {
    public boolean c;

    public g4(l4 l4Var) {
        super(l4Var);
        this.c = false;
    }

    @Override // com.geetest.core.h4
    public boolean equals(Object obj) {
        if (obj instanceof g4) {
            return super.equals(obj) && this.c == ((g4) obj).c;
        }
        return false;
    }

    @Override // com.geetest.core.h4
    public int hashCode() {
        return super.hashCode() ^ Boolean.valueOf(this.c).hashCode();
    }
}
