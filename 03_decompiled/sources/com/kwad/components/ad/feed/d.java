package com.kwad.components.ad.feed;

import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private static com.kwad.sdk.core.g.d hf;
    private static com.kwad.sdk.core.g.c hg;
    private static Vibrator hh;
    private static List<c> hi = new CopyOnWriteArrayList();
    private static List<a> hj = new CopyOnWriteArrayList();
    private static long hk;

    public static class a {
        private b hn;
        private Context mContext;

        public a(b bVar, Context context) {
            this.hn = bVar;
            this.mContext = context;
        }
    }

    public interface b {
        boolean s(String str);
    }

    public static class c {
        private InterfaceC0643d ho;
        private Context mContext;

        public c(InterfaceC0643d interfaceC0643d, Context context) {
            this.ho = interfaceC0643d;
            this.mContext = context;
        }
    }

    /* renamed from: com.kwad.components.ad.feed.d$d, reason: collision with other inner class name */
    public interface InterfaceC0643d {
        boolean b(double d);
    }

    public static void D(Context context) {
        try {
            com.kwad.sdk.core.g.c cVar = hg;
            if (cVar != null) {
                cVar.cb(context);
                hg = null;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void E(Context context) {
        try {
            com.kwad.sdk.core.g.d dVar = hf;
            if (dVar != null) {
                dVar.cb(context);
                hf = null;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Vibrator F(Context context) {
        if (hh == null) {
            hh = (Vibrator) context.getSystemService("vibrator");
        }
        return hh;
    }

    public static void a(float f, Context context, InterfaceC0643d interfaceC0643d) {
        if (hf == null) {
            a(f, context);
        }
        hi.add(new c(interfaceC0643d, context));
    }

    public static synchronized boolean bY() {
        synchronized (d.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - hk <= 500) {
                return false;
            }
            hk = elapsedRealtime;
            return true;
        }
    }

    public static void a(InterfaceC0643d interfaceC0643d) {
        for (c cVar : hi) {
            if (cVar != null && cVar.ho == interfaceC0643d) {
                hi.remove(cVar);
            }
        }
        com.kwad.sdk.core.d.c.d("KSFeedRotateAndShakeManager", "sShakeItems size " + hi.size());
    }

    private static void a(float f, Context context) {
        hf = new com.kwad.sdk.core.g.d(f);
        hi = new CopyOnWriteArrayList();
        hf.a(new com.kwad.sdk.core.g.b() { // from class: com.kwad.components.ad.feed.d.1
            @Override // com.kwad.sdk.core.g.b
            public final void a(double d) {
                if (d.hi != null) {
                    Iterator it = d.hi.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        c cVar = (c) it.next();
                        if (cVar != null && cVar.ho != null && cVar.ho.b(d)) {
                            by.a(cVar.mContext, d.F(cVar.mContext));
                            break;
                        }
                    }
                    by.a(new bi() { // from class: com.kwad.components.ad.feed.d.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            com.kwad.sdk.core.d.c.d("KSFeedRotateAndShakeManager", "onShakeEvent openGate2");
                            if (d.hf != null) {
                                d.hf.NB();
                            }
                        }
                    }, null, 500L);
                }
            }

            @Override // com.kwad.sdk.core.g.b
            public final void cd() {
            }
        });
        hf.m(f);
        hf.ca(context);
    }

    public static void a(AdMatrixInfo.RotateInfo rotateInfo, Context context, b bVar) {
        com.kwad.sdk.core.g.c cVar = hg;
        if (cVar == null) {
            a(rotateInfo, context);
        } else {
            cVar.a(rotateInfo);
        }
        hj.add(new a(bVar, context));
    }

    public static void a(b bVar) {
        for (a aVar : hj) {
            if (aVar != null && aVar.hn == bVar) {
                hj.remove(aVar);
            }
        }
        com.kwad.sdk.core.d.c.d("KSFeedRotateAndShakeManager", "sRotateItems size " + hj.size());
    }

    private static void a(AdMatrixInfo.RotateInfo rotateInfo, Context context) {
        com.kwad.sdk.core.g.c cVar = new com.kwad.sdk.core.g.c(rotateInfo);
        hg = cVar;
        cVar.a(new com.kwad.sdk.core.g.a() { // from class: com.kwad.components.ad.feed.d.2
            @Override // com.kwad.sdk.core.g.a
            public final void ce() {
            }

            @Override // com.kwad.sdk.core.g.a
            public final void r(String str) {
                a aVar;
                if (d.hj != null) {
                    Iterator it = d.hj.iterator();
                    while (it.hasNext() && ((aVar = (a) it.next()) == null || aVar.hn == null || !aVar.hn.s(str))) {
                    }
                    by.a(new bi() { // from class: com.kwad.components.ad.feed.d.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            com.kwad.sdk.core.d.c.d("KSFeedRotateAndShakeManager", "onRotateEvent openGate2");
                            if (d.hg != null) {
                                d.hg.NB();
                            }
                        }
                    }, null, 1000L);
                }
            }
        });
        hg.ca(context);
    }
}
