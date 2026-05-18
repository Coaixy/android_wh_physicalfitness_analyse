package com.kwad.sdk.core.adlog.a;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.ar;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final c aLe;
    private final List<com.kwad.sdk.core.adlog.a.a> aLf;

    public static final class a {
        private static final b aLh = new b(0);
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static b IR() {
        return a.aLh;
    }

    @Nullable
    private synchronized com.kwad.sdk.core.adlog.a.a IT() {
        if (ar.R(this.aLf)) {
            return null;
        }
        return this.aLf.remove(0);
    }

    private boolean IV() {
        c cVar = this.aLe;
        return cVar == null || !cVar.aLi;
    }

    private boolean IW() {
        c cVar = this.aLe;
        return cVar != null && cVar.aLm;
    }

    private static boolean d(com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null) {
            return false;
        }
        int i = aVar.aJX;
        return i == 1 || i == 2;
    }

    public final void IS() {
        try {
            if (IV() || ar.R(this.aLf)) {
                return;
            }
            by.runOnUiThread(new bi() { // from class: com.kwad.sdk.core.adlog.a.b.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    com.kwad.sdk.core.adlog.b.IO();
                }
            });
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Nullable
    public final com.kwad.sdk.core.adlog.a.a IU() {
        com.kwad.sdk.core.adlog.a.a IT = IT();
        if (IT == null) {
            return null;
        }
        com.kwad.sdk.core.adlog.b.a.d(IT, this.aLe, this.aLf.size());
        long currentTimeMillis = System.currentTimeMillis() - IT.aLb;
        c cVar = this.aLe;
        if (currentTimeMillis <= cVar.aLk * 1000) {
            IT.retryCount++;
            com.kwad.sdk.core.adlog.b.a.a(IT, cVar, this.aLf.size(), currentTimeMillis);
            com.kwad.sdk.core.d.c.i("AdLogCacheManager", "getCache success：" + IT);
            return IT;
        }
        com.kwad.sdk.core.adlog.b.a.b(IT, cVar, this.aLf.size(), currentTimeMillis);
        com.kwad.sdk.core.d.c.i("AdLogCacheManager", "getCache fail expired cacheTime: " + currentTimeMillis + ", adLogCache：" + IT);
        return null;
    }

    public final void a(@Nullable com.kwad.sdk.core.adlog.a.a aVar, String str, JSONObject jSONObject, com.kwad.sdk.core.adlog.c.a aVar2, int i, String str2) {
        try {
            if (IV()) {
                return;
            }
            if (!IW() || d(aVar2)) {
                if (aVar == null) {
                    if (aVar2 != null) {
                        a.C0779a c0779a = aVar2.Jc() == null ? new a.C0779a() : aVar2.Jc();
                        c0779a.aKu = 1;
                        aVar2.a(c0779a);
                        ac.putValue(jSONObject, "clientExtData", aVar2.Ql.toJson().toString());
                    }
                    aVar = com.kwad.sdk.core.adlog.a.a.IQ().dU(str).j(jSONObject).c(aVar2).av(System.currentTimeMillis());
                }
                aVar.dz(i).dV(str2);
                com.kwad.sdk.core.adlog.b.a.a(aVar, this.aLe, this.aLf.size());
                int i2 = aVar.retryCount;
                c cVar = this.aLe;
                if (i2 >= cVar.aLj) {
                    com.kwad.sdk.core.adlog.b.a.c(aVar, cVar, this.aLf.size());
                    com.kwad.sdk.core.d.c.i("AdLogCacheManager", "addCache fail limit retryCount: " + aVar.retryCount + ", log: " + aVar);
                    return;
                }
                if (this.aLf.size() >= this.aLe.aLl) {
                    com.kwad.sdk.core.adlog.a.a IT = IT();
                    com.kwad.sdk.core.d.c.i("AdLogCacheManager", "addCache limit size: " + this.aLf.size() + ", remove log：" + IT);
                    com.kwad.sdk.core.adlog.b.a.e(IT, this.aLe, this.aLf.size());
                }
                a(aVar);
                com.kwad.sdk.core.d.c.i("AdLogCacheManager", "addCache success size: " + this.aLf.size() + ", log: " + aVar);
                com.kwad.sdk.core.adlog.b.a.b(aVar, this.aLe, this.aLf.size());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private b() {
        this.aLf = new CopyOnWriteArrayList();
        this.aLe = (c) ac.b(((h) ServiceProvider.get(h.class)).Gg(), new com.kwad.sdk.core.c<c>() { // from class: com.kwad.sdk.core.adlog.a.b.1
            private static c IX() {
                return new c();
            }

            @Override // com.kwad.sdk.core.c
            public final /* synthetic */ c Iw() {
                return IX();
            }
        });
    }

    private synchronized void a(com.kwad.sdk.core.adlog.a.a aVar) {
        this.aLf.add(aVar);
    }
}
