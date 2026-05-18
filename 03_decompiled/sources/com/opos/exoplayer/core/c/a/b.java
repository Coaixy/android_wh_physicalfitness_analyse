package com.opos.exoplayer.core.c.a;

import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected final n f7611a;

    public static final class a extends o {
        public a(String str) {
            super(str);
        }

        @Override // com.opos.exoplayer.core.o, com.opos.exoplayer.core.i.c
        public String a() {
            return "UnsupportedFormatException";
        }
    }

    public b(n nVar) {
        this.f7611a = nVar;
    }

    public final void a(p pVar, long j) {
        if (a(pVar)) {
            b(pVar, j);
        }
    }

    public abstract boolean a(p pVar);

    public abstract void b(p pVar, long j);
}
