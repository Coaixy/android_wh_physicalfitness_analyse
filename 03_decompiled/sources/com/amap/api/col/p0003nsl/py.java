package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class py {
    py c;

    public py() {
    }

    public int a() {
        py pyVar = this.c;
        return Math.min(Integer.MAX_VALUE, pyVar != null ? pyVar.a() : Integer.MAX_VALUE);
    }

    public void a_(boolean z) {
        py pyVar = this.c;
        if (pyVar != null) {
            pyVar.a_(z);
        }
    }

    public abstract boolean c();

    public final boolean d() {
        py pyVar = this.c;
        if (pyVar != null ? pyVar.d() : true) {
            return c();
        }
        return false;
    }

    public py(py pyVar) {
        this.c = pyVar;
    }

    public void a_(int i) {
        py pyVar = this.c;
        if (pyVar != null) {
            pyVar.a_(i);
        }
    }
}
