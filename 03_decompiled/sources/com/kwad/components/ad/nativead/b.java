package com.kwad.components.ad.nativead;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static long hk;
    private com.kwad.sdk.core.g.d hf;
    private com.kwad.sdk.core.g.c hg;
    private CopyOnWriteArrayList<d> oG = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<C0662b> oH = new CopyOnWriteArrayList<>();
    private int oI;

    public static final class a {
        private static final b oL = new b();
    }

    /* renamed from: com.kwad.components.ad.nativead.b$b, reason: collision with other inner class name */
    public static class C0662b {
        private Context mContext;
        private c oM;

        public C0662b(c cVar, Context context) {
            this.oM = cVar;
            this.mContext = context;
        }
    }

    public interface c {
        boolean s(String str);
    }

    public static class d {
        private final e oN;
        private final WeakReference<View> oO;

        public d(e eVar, View view) {
            this.oO = new WeakReference<>(view);
            this.oN = eVar;
        }
    }

    public interface e {
        boolean b(double d);
    }

    public static synchronized boolean bY() {
        synchronized (b.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - hk <= 500) {
                return false;
            }
            hk = elapsedRealtime;
            return true;
        }
    }

    public static b fo() {
        return a.oL;
    }

    public final void D(Context context) {
        try {
            com.kwad.sdk.core.g.c cVar = this.hg;
            if (cVar != null) {
                cVar.cb(context);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void N(Context context) {
        try {
            com.kwad.sdk.core.g.c cVar = this.hg;
            if (cVar != null) {
                cVar.ca(context);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void a(float f, View view, e eVar) {
        if (view == null || view.getContext() == null) {
            return;
        }
        if (this.hf == null) {
            this.oI = com.kwad.sdk.c.a.a.bz(view.getContext());
            a(f, view.getContext());
        }
        this.oG.add(new d(eVar, view));
    }

    public final void a(e eVar) {
        Iterator<d> it = this.oG.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (next.oN == eVar) {
                this.oG.remove(next);
            }
        }
        com.kwad.sdk.core.d.c.d("KSNativeAdRotateAndShakeManager", "sShakeItems size " + this.oG.size());
    }

    private void a(float f, Context context) {
        this.hf = new com.kwad.sdk.core.g.d(f);
        this.oG = new CopyOnWriteArrayList<>();
        this.hf.a(new com.kwad.sdk.core.g.b() { // from class: com.kwad.components.ad.nativead.b.1
            @Override // com.kwad.sdk.core.g.b
            public final void a(double d2) {
                d dVar;
                if (b.this.oG != null) {
                    Iterator it = b.this.oG.iterator();
                    while (it.hasNext() && ((dVar = (d) it.next()) == null || dVar.oN == null || !dVar.oN.b(d2))) {
                    }
                    by.a(new bi() { // from class: com.kwad.components.ad.nativead.b.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            com.kwad.sdk.core.d.c.d("KSNativeAdRotateAndShakeManager", "onShakeEvent openGate2");
                            if (b.this.hf != null) {
                                b.this.hf.NB();
                            }
                        }
                    }, null, 500L);
                }
            }

            @Override // com.kwad.sdk.core.g.b
            public final void cd() {
            }
        });
        this.hf.m(f);
        this.hf.ca(context);
    }

    public final void a(AdMatrixInfo.RotateInfo rotateInfo, Context context, c cVar) {
        com.kwad.sdk.core.g.c cVar2 = this.hg;
        if (cVar2 == null) {
            a(rotateInfo, context);
        } else {
            cVar2.a(rotateInfo);
        }
        this.oH.add(new C0662b(cVar, context));
    }

    public final void a(c cVar) {
        Iterator<C0662b> it = this.oH.iterator();
        while (it.hasNext()) {
            C0662b next = it.next();
            if (next != null && next.oM == cVar) {
                this.oH.remove(next);
            }
        }
        com.kwad.sdk.core.d.c.d("KSNativeAdRotateAndShakeManager", "sRotateItems size " + this.oH.size());
    }

    private void a(AdMatrixInfo.RotateInfo rotateInfo, Context context) {
        com.kwad.sdk.core.g.c cVar = new com.kwad.sdk.core.g.c(rotateInfo);
        this.hg = cVar;
        cVar.a(new com.kwad.sdk.core.g.a() { // from class: com.kwad.components.ad.nativead.b.2
            @Override // com.kwad.sdk.core.g.a
            public final void ce() {
            }

            @Override // com.kwad.sdk.core.g.a
            public final void r(String str) {
                if (b.this.oH != null) {
                    Iterator it = b.this.oH.iterator();
                    while (it.hasNext()) {
                        C0662b c0662b = (C0662b) it.next();
                        if (c0662b != null && c0662b.oM != null && c0662b.oM.s(str)) {
                            return;
                        }
                    }
                }
            }
        });
        this.hg.ca(context);
    }
}
