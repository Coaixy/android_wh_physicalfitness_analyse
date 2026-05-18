package com.geetest.gtc4;

import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class q5 extends s1 {
    public final LinkedHashMap d;
    public final LinkedList e;

    public q5() {
        super(p5.MAP);
        this.e = new LinkedList();
        this.d = new LinkedHashMap();
    }

    @Override // com.geetest.gtc4.s1, com.geetest.gtc4.f3
    public final boolean equals(Object obj) {
        if (obj instanceof q5) {
            return super.equals(obj) && this.d.equals(((q5) obj).d);
        }
        return false;
    }

    @Override // com.geetest.gtc4.s1, com.geetest.gtc4.f3
    public final int hashCode() {
        return super.hashCode() ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.c) {
            sb.append("{_ ");
        } else {
            sb.append("{ ");
        }
        for (f3 f3Var : this.e) {
            sb.append(f3Var);
            sb.append(": ");
            sb.append(this.d.get(f3Var));
            sb.append(", ");
        }
        if (sb.toString().endsWith(", ")) {
            sb.setLength(sb.length() - 2);
        }
        sb.append(" }");
        return sb.toString();
    }

    public q5(int i) {
        super(p5.MAP);
        this.e = new LinkedList();
        this.d = new LinkedHashMap(i);
    }
}
