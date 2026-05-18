package com.tianmu.e;

import com.tianmu.e.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class n<CHILD extends n<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.e.u.l.c<? super TranscodeType> f10855a = com.tianmu.e.u.l.a.a();

    public final com.tianmu.e.u.l.c<? super TranscodeType> a() {
        return this.f10855a;
    }

    public final CHILD b() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return com.tianmu.e.w.l.b(this.f10855a, ((n) obj).f10855a);
        }
        return false;
    }

    public int hashCode() {
        com.tianmu.e.u.l.c<? super TranscodeType> cVar = this.f10855a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }
}
