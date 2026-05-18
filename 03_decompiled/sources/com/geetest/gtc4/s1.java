package com.geetest.gtc4;

import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class s1 extends f3 {
    public boolean c;

    public s1(p5 p5Var) {
        super(p5Var);
        this.c = false;
    }

    @Override // com.geetest.gtc4.f3
    public boolean equals(Object obj) {
        if (obj instanceof s1) {
            return super.equals(obj) && this.c == ((s1) obj).c;
        }
        return false;
    }

    @Override // com.geetest.gtc4.f3
    public int hashCode() {
        return Objects.hash(this.f4454a, this.b) ^ Boolean.valueOf(this.c).hashCode();
    }
}
