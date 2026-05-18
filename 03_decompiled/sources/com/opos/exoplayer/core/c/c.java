package com.opos.exoplayer.core.c;

import com.opos.exoplayer.core.c.f.p;
import com.opos.exoplayer.core.c.f.t;
import java.lang.reflect.Constructor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final Constructor<? extends e> f7621a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f = 1;
    private int g;

    static {
        Constructor<? extends e> constructor = null;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(e.class).getConstructor(null);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f7621a = constructor;
    }

    @Override // com.opos.exoplayer.core.c.h
    public synchronized e[] a() {
        e[] eVarArr;
        Constructor<? extends e> constructor = f7621a;
        eVarArr = new e[constructor == null ? 11 : 12];
        eVarArr[0] = new com.opos.exoplayer.core.c.b.a(this.b);
        eVarArr[1] = new com.opos.exoplayer.core.c.d.b(this.d);
        eVarArr[2] = new com.opos.exoplayer.core.c.d.c(this.c);
        eVarArr[3] = new com.opos.exoplayer.core.c.c.a(this.e);
        eVarArr[4] = new com.opos.exoplayer.core.c.f.c();
        eVarArr[5] = new com.opos.exoplayer.core.c.f.a();
        eVarArr[6] = new t(this.f, this.g);
        eVarArr[7] = new com.opos.exoplayer.core.c.a.a();
        eVarArr[8] = new com.opos.exoplayer.core.c.e.a();
        eVarArr[9] = new p();
        eVarArr[10] = new com.opos.exoplayer.core.c.g.a();
        if (constructor != null) {
            try {
                eVarArr[11] = constructor.newInstance(null);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return eVarArr;
    }
}
