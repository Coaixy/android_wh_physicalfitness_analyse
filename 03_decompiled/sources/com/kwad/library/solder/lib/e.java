package com.kwad.library.solder.lib;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements com.kwad.library.solder.lib.a.d {
    private final com.kwad.library.solder.lib.ext.c aDE;
    private final com.kwad.library.solder.lib.a.c aDG;
    private final com.kwad.library.solder.lib.a.f aDH;
    private final com.kwad.library.solder.lib.a.b aDI;
    private final com.kwad.library.solder.lib.ext.a aDJ;
    private Map<String, b> aDK;

    public static abstract class a {
        final com.kwad.library.solder.lib.a.d aDO;

        /* renamed from: com.kwad.library.solder.lib.e$a$a, reason: collision with other inner class name */
        public static class C0769a extends a {
            public C0769a(com.kwad.library.solder.lib.a.d dVar) {
                super(dVar);
            }

            @Override // com.kwad.library.solder.lib.e.a
            public final void j(com.kwad.library.solder.lib.a.e eVar) {
                this.aDO.DK().g(eVar);
            }
        }

        public static class b extends a {
            public b(com.kwad.library.solder.lib.a.d dVar) {
                super(dVar);
            }

            @Override // com.kwad.library.solder.lib.e.a
            public final void j(com.kwad.library.solder.lib.a.e eVar) {
                this.aDO.DL().k(eVar);
            }
        }

        public a(com.kwad.library.solder.lib.a.d dVar) {
            this.aDO = dVar;
        }

        public static a a(com.kwad.library.solder.lib.a.d dVar, int i) {
            return i != 1 ? new C0769a(dVar) : new b(dVar);
        }

        public abstract void j(com.kwad.library.solder.lib.a.e eVar);
    }

    public static class b {
        private final com.kwad.library.solder.lib.a.e aDP;
        private final Future<com.kwad.library.solder.lib.a.e> aDQ;

        public b(com.kwad.library.solder.lib.a.e eVar, Future<com.kwad.library.solder.lib.a.e> future) {
            this.aDP = eVar;
            this.aDQ = future;
        }

        public final void cancel() {
            this.aDP.cancel();
            this.aDQ.cancel(true);
        }
    }

    public e(com.kwad.library.solder.lib.a.c cVar, com.kwad.library.solder.lib.a.f fVar, com.kwad.library.solder.lib.a.b bVar, com.kwad.library.solder.lib.ext.c cVar2, com.kwad.library.solder.lib.ext.a aVar) {
        this.aDG = cVar;
        this.aDH = fVar;
        this.aDI = bVar;
        this.aDE = cVar2;
        this.aDJ = aVar;
    }

    private b b(@NonNull final com.kwad.library.solder.lib.a.e eVar, @NonNull final a aVar) {
        b cx = cx(eVar.Ea());
        if (cx != null) {
            cx.cancel();
        }
        eVar.a(this);
        b bVar = new b(eVar, this.aDE.Et().submit(new Callable<com.kwad.library.solder.lib.a.e>() { // from class: com.kwad.library.solder.lib.e.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* renamed from: DO, reason: merged with bridge method [inline-methods] */
            public com.kwad.library.solder.lib.a.e call() {
                return e.this.a(eVar, aVar);
            }
        }));
        a(eVar.Ea(), bVar);
        return bVar;
    }

    @Nullable
    private synchronized b cx(String str) {
        Map<String, b> e = e(this.aDK);
        this.aDK = e;
        if (str == null) {
            return null;
        }
        return e.get(str);
    }

    private static Map<String, b> e(Map<String, b> map) {
        return (map == null || map == Collections.EMPTY_MAP) ? new HashMap() : map;
    }

    @Override // com.kwad.library.solder.lib.a.d
    public final com.kwad.library.solder.lib.ext.c DJ() {
        return this.aDE;
    }

    @Override // com.kwad.library.solder.lib.a.d
    public final com.kwad.library.solder.lib.a.c DK() {
        return this.aDG;
    }

    @Override // com.kwad.library.solder.lib.a.d
    public final com.kwad.library.solder.lib.a.f DL() {
        return this.aDH;
    }

    @Override // com.kwad.library.solder.lib.a.d
    public final com.kwad.library.solder.lib.a.b DM() {
        return this.aDI;
    }

    @Override // com.kwad.library.solder.lib.a.d
    public final com.kwad.library.solder.lib.ext.a DN() {
        return this.aDJ;
    }

    public final com.kwad.library.solder.lib.a.e a(@NonNull com.kwad.library.solder.lib.a.e eVar, @NonNull a aVar) {
        if (eVar.DW() == null) {
            eVar.a(this);
        }
        eVar.Ea();
        eVar.DX();
        aVar.j(eVar);
        return eVar;
    }

    public final void i(@NonNull com.kwad.library.solder.lib.a.e eVar) {
        b cx = cx(eVar.Ea());
        if (cx != null) {
            cx.cancel();
        }
        a(eVar.Ea(), (b) null);
    }

    public final b a(@NonNull com.kwad.library.solder.lib.a.e eVar, @NonNull int i) {
        return b(eVar, a.a(this, 16));
    }

    private synchronized void a(String str, b bVar) {
        Map<String, b> e = e(this.aDK);
        this.aDK = e;
        if (str != null) {
            e.put(str, bVar);
        }
    }
}
