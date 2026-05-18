package com.kwad.components.core.c;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {
    private static volatile d Ox = null;
    private static boolean Oy = true;

    @NonNull
    private final SparseArray<c> Ow;

    private d() {
        SparseArray<c> sparseArray = new SparseArray<>();
        this.Ow = sparseArray;
        sparseArray.append(0, new o());
        sparseArray.append(1, new n());
        sparseArray.append(2, new m());
    }

    public static d ow() {
        if (Ox == null) {
            synchronized (d.class) {
                try {
                    if (Ox == null) {
                        Ox = new d();
                    }
                } finally {
                }
            }
        }
        return Ox;
    }

    private static boolean ox() {
        if (!Oy) {
            return false;
        }
        try {
        } catch (ClassNotFoundException unused) {
            Oy = false;
        }
        if (com.kwad.sdk.components.g.dN("KEY_ENABLE_FORCE_ENABLE_AD_CACHE")) {
            return false;
        }
        Class.forName("com.kwad.devTools.PosConfigFetcher");
        Oy = true;
        return Oy;
    }

    public final void d(final com.kwad.components.core.request.model.a aVar) {
        GlobalThreadPools.NU().submit(new bi() { // from class: com.kwad.components.core.c.d.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                final e x = e.x(aVar.getPosId());
                by.runOnUiThread(new bi() { // from class: com.kwad.components.core.c.d.1.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        b.b(x);
                    }
                });
                c cVar = (d.a(d.this) || !(x.isDefault() || x.isEnable())) ? (c) d.this.Ow.get(0) : (c) d.this.Ow.get(x.oA());
                if (cVar == null) {
                    cVar = (c) d.this.Ow.get(1);
                }
                com.kwad.components.core.request.j wa = aVar.wa();
                if (wa != null) {
                    cVar.getName();
                    wa.ai();
                }
                d dVar = d.this;
                d.a(aVar, cVar);
                com.kwad.components.core.request.model.a aVar2 = aVar;
                com.kwad.sdk.commercial.convert.e.c(aVar2.aaO.adScene, aVar2.wb());
                cVar.d(aVar);
            }
        });
    }

    public static /* synthetic */ boolean a(d dVar) {
        return ox();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(com.kwad.components.core.request.model.a aVar, c cVar) {
        String name = cVar.getName();
        name.hashCode();
        if (name.equals("StrategyNetworkFirst")) {
            aVar.bg("network_first");
        } else if (!name.equals("StrategyLocalCacheFirst")) {
            aVar.bg("network_only");
        } else {
            aVar.bg("cache_first");
        }
    }
}
