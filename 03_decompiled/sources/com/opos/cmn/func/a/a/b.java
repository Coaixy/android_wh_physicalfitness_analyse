package com.opos.cmn.func.a.a;

import android.content.Context;
import com.opos.cmn.func.a.b.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements com.opos.cmn.func.a.b.d, com.opos.cmn.func.a.b.e {
    private static b b;

    /* renamed from: a, reason: collision with root package name */
    f f7404a = com.opos.cmn.func.a.b.a.b.a();

    private b() {
    }

    public static b a() {
        b bVar;
        b bVar2 = b;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (b.class) {
            try {
                if (b == null) {
                    b = new b();
                }
                bVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // com.opos.cmn.func.a.b.e
    public e a(Context context, d dVar) {
        f fVar = this.f7404a;
        if (fVar != null) {
            return fVar.a(context, dVar);
        }
        return null;
    }

    @Override // com.opos.cmn.func.a.b.d
    public void a(Context context) {
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        f fVar = this.f7404a;
        if (fVar != null) {
            fVar.a(context);
        }
    }
}
