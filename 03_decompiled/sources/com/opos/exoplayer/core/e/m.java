package com.opos.exoplayer.core.e;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f7733a = new m(new l[0]);
    public final int b;
    private final l[] c;
    private int d;

    public m(l... lVarArr) {
        this.c = lVarArr;
        this.b = lVarArr.length;
    }

    public int a(l lVar) {
        for (int i = 0; i < this.b; i++) {
            if (this.c[i] == lVar) {
                return i;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.b == mVar.b && Arrays.equals(this.c, mVar.c);
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = Arrays.hashCode(this.c);
        }
        return this.d;
    }

    public l a(int i) {
        return this.c[i];
    }
}
