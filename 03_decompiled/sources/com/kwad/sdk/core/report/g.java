package com.kwad.sdk.core.report;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g extends b<n, f> {
    private static volatile boolean aUw = false;
    private static volatile g aUx;
    private static r<n, f> aUy;

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.b
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public f G(List<n> list) {
        r<n, f> rVar = aUy;
        if (rVar != null) {
            return rVar.Na();
        }
        String J = J(list);
        return !TextUtils.isEmpty(J) ? new f(J) : new f(list);
    }

    private static String J(List<n> list) {
        if (list.get(0) == null || TextUtils.isEmpty(list.get(0).aVM)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(",\"actionList\":[");
        Iterator<n> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().aVM);
            sb.append(',');
        }
        int length = sb.length();
        sb.replace(length - 1, length, "]");
        return sb.toString();
    }

    private static g MS() {
        if (aUx == null) {
            synchronized (g.class) {
                try {
                    if (aUx == null) {
                        aUx = new g();
                    }
                } finally {
                }
            }
        }
        aUx.checkInit();
        return aUx;
    }

    private static boolean ak(long j) {
        s sVar = (s) ServiceProvider.get(s.class);
        return sVar != null && sVar.ak(j);
    }

    private void b(final n nVar, boolean z) {
        if (nVar == null || !aUw) {
            return;
        }
        if (z || ak(nVar.actionType)) {
            aUx.b(new k<n>() { // from class: com.kwad.sdk.core.report.g.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.report.k
                /* renamed from: MT, reason: merged with bridge method [inline-methods] */
                public n MO() {
                    return nVar.MV();
                }
            });
        } else {
            aUx.a(new k<n>() { // from class: com.kwad.sdk.core.report.g.2
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.report.k
                /* renamed from: MT, reason: merged with bridge method [inline-methods] */
                public n MO() {
                    return nVar.MV();
                }
            });
        }
    }

    private synchronized void checkInit() {
        try {
            if (aUw) {
                return;
            }
            com.kwad.sdk.service.a.f fVar = (com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class);
            if (fVar == null) {
                return;
            }
            com.kwad.sdk.service.a.h hVar = (com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class);
            if (hVar == null) {
                return;
            }
            Context context = fVar.getContext();
            if (context == null) {
                return;
            }
            int be = hVar.be(context);
            j(context, be);
            t.init(context);
            t.Nb();
            com.kwad.sdk.core.d.c.d("BatchReporter", "cache type = " + be);
            if (be == 2) {
                a(q.bX(context));
            }
            aUw = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public static void a2(@NonNull n nVar) {
        a(nVar, false);
    }

    public static void a(@NonNull n nVar, boolean z) {
        MS().b(nVar, z);
    }

    @Override // com.kwad.sdk.core.report.b
    public final Runnable a(Context context, l<n> lVar, AtomicInteger atomicInteger) {
        u<n, f> MY;
        r<n, f> rVar = aUy;
        return (rVar == null || (MY = rVar.MY()) == null) ? super.a(context, lVar, atomicInteger) : MY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(n nVar) {
        r<n, f> rVar = aUy;
        if (rVar != null) {
            return rVar.MZ();
        }
        return (f) super.a((g) nVar);
    }
}
