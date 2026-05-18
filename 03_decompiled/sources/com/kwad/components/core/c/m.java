package com.kwad.components.core.c;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.bi;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m implements c {
    @Nullable
    @WorkerThread
    public static AdResultData e(com.kwad.components.core.request.model.a aVar) {
        a os = a.os();
        if (os == null) {
            return null;
        }
        int adNum = aVar.getAdNum();
        List<i> a2 = os.a(String.valueOf(aVar.getPosId()), System.currentTimeMillis() / 1000, e.x(aVar.getPosId()).oB());
        if (com.kwad.sdk.core.config.e.Kn()) {
            l(a2);
        }
        if (a2 == null || a2.size() <= 0) {
            return null;
        }
        Collections.sort(a2);
        return i.k(a2.subList(0, Math.min(a2.size(), adNum)));
    }

    private static void l(List<i> list) {
        if (list == null) {
            return;
        }
        Iterator<i> it = list.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (g.oF().a(next)) {
                com.kwad.sdk.core.d.c.d("StrategyLocalCacheFirst", "filterByMemCached contain: " + next.oO());
                it.remove();
            }
        }
    }

    @Override // com.kwad.components.core.c.c
    public final void d(final com.kwad.components.core.request.model.a aVar) {
        GlobalThreadPools.NT().submit(new bi() { // from class: com.kwad.components.core.c.m.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                AdResultData e = m.e(aVar);
                if (e != null && !e.isAdResultDataEmpty()) {
                    com.kwad.components.core.request.model.a.a(aVar, e, true);
                } else {
                    com.kwad.components.core.request.model.a aVar2 = aVar;
                    o.a(aVar2, new k(aVar2));
                }
            }
        });
    }

    @Override // com.kwad.components.core.c.c
    public final String getName() {
        return "StrategyLocalCacheFirst";
    }
}
