package com.kwad.components.core.pfmonitor;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.pfmonitor.model.e;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private static volatile boolean ahG = false;

    public static String M(long j) {
        if (j >= 1024) {
            return j < 1048576 ? String.format("%.1f KB", Double.valueOf(j / 1024.0d)) : j < 1073741824 ? String.format("%.1f MB", Double.valueOf(j / 1048576.0d)) : String.format("%.1f GB", Double.valueOf(j / 1.073741824E9d));
        }
        return j + " B";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public static com.kwad.components.core.pfmonitor.model.c a(Context context, com.kwad.components.core.pfmonitor.model.a aVar, int i) {
        e j = e.j(context, aVar.ahI);
        if (j != null) {
            a aVar2 = new a(j, i);
            aVar2.run();
            if (aVar2.getStatus() == 2) {
                return aVar2.vq();
            }
        }
        return null;
    }

    public static void aE(final Context context) {
        int KQ = com.kwad.sdk.core.config.e.KQ();
        com.kwad.sdk.core.d.c.d("DiskScanner", "startByConfig delay: " + KQ + "ms, context: " + context);
        if (KQ <= 0) {
            return;
        }
        by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.pfmonitor.d.1
            @Override // java.lang.Runnable
            public final void run() {
                d.aF(context);
            }
        }, KQ);
    }

    public static void aF(final Context context) {
        String KR = com.kwad.sdk.core.config.e.KR();
        com.kwad.sdk.core.d.c.d("DiskScanner", "startByConfig confStr: " + KR);
        final com.kwad.components.core.pfmonitor.model.b bd = com.kwad.components.core.pfmonitor.model.b.bd(KR);
        GlobalThreadPools.NM().submit(new Runnable() { // from class: com.kwad.components.core.pfmonitor.d.2
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.c.d("DiskScanner", "startByConfig run call hadStarted: " + d.ahG);
                if (d.ahG) {
                    return;
                }
                d.access$002(true);
                ArrayList<com.kwad.components.core.pfmonitor.model.c> arrayList = new ArrayList();
                com.kwad.components.core.pfmonitor.model.b bVar = com.kwad.components.core.pfmonitor.model.b.this;
                if (bVar != null) {
                    for (com.kwad.components.core.pfmonitor.model.a aVar : bVar.vr()) {
                        long currentTimeMillis = System.currentTimeMillis();
                        com.kwad.components.core.pfmonitor.model.c a2 = d.a(context, aVar, com.kwad.components.core.pfmonitor.model.b.this.ahK);
                        int currentTimeMillis2 = (int) (System.currentTimeMillis() - currentTimeMillis);
                        if (a2 != null) {
                            arrayList.add(a2);
                            com.kwad.sdk.core.d.c.d("DiskScanner", "startByConfig result: " + a2 + " , duration: " + currentTimeMillis2);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (com.kwad.components.core.pfmonitor.model.c cVar : arrayList) {
                    arrayList2.add(cVar.vs());
                    arrayList3.addAll(cVar.vt());
                }
                c.r(arrayList2);
                c.s(arrayList3);
            }
        });
    }

    public static /* synthetic */ boolean access$002(boolean z) {
        ahG = true;
        return true;
    }
}
