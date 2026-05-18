package com.geetest.core;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class e4 extends g4 {
    public final ArrayList<h4> d;

    public e4() {
        super(l4.ARRAY);
        this.d = new ArrayList<>();
    }

    public e4 a(h4 h4Var) {
        this.d.add(h4Var);
        return this;
    }

    @Override // com.geetest.core.g4, com.geetest.core.h4
    public boolean equals(Object obj) {
        if (obj instanceof e4) {
            return super.equals(obj) && this.d.equals(((e4) obj).d);
        }
        return false;
    }

    @Override // com.geetest.core.g4, com.geetest.core.h4
    public int hashCode() {
        return super.hashCode() ^ this.d.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (this.c) {
            sb.append("_ ");
        }
        sb.append(Arrays.toString(this.d.toArray()).substring(1));
        return sb.toString();
    }

    public e4(int i) {
        super(l4.ARRAY);
        this.d = new ArrayList<>(i);
    }
}
