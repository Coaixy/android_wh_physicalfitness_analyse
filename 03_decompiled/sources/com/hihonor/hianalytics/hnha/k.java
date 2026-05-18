package com.hihonor.hianalytics.hnha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k {
    private static final k d = new k();

    /* renamed from: a, reason: collision with root package name */
    private r f5093a;
    private t b;
    private l c;

    private k() {
    }

    public static t a() {
        k kVar = d;
        t tVar = kVar.b;
        if (tVar != null) {
            return tVar;
        }
        synchronized (kVar) {
            try {
                t tVar2 = kVar.b;
                if (tVar2 != null) {
                    return tVar2;
                }
                t tVar3 = new t();
                kVar.b = tVar3;
                return tVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static l b() {
        k kVar = d;
        l lVar = kVar.c;
        if (lVar != null) {
            return lVar;
        }
        synchronized (kVar) {
            try {
                l lVar2 = kVar.c;
                if (lVar2 != null) {
                    return lVar2;
                }
                l lVar3 = new l();
                kVar.c = lVar3;
                return lVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static r c() {
        k kVar = d;
        r rVar = kVar.f5093a;
        if (rVar != null) {
            return rVar;
        }
        synchronized (kVar) {
            try {
                r rVar2 = kVar.f5093a;
                if (rVar2 != null) {
                    return rVar2;
                }
                r rVar3 = new r();
                kVar.f5093a = rVar3;
                return rVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
