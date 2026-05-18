package com.kwad.components.ad.i;

import android.app.Activity;
import com.kwad.components.core.proxy.f;
import com.kwad.components.core.proxy.l;
import com.kwad.components.core.proxy.m;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements com.kwad.components.core.internal.api.b {
    private static volatile b qV;
    private Set<Integer> qW = new HashSet();
    private List<c> qX = new ArrayList();
    private Map<com.kwad.components.core.internal.api.a, Object> qY = new WeakHashMap();
    private Map<f, Object> qZ = new WeakHashMap();
    private m ra = new m() { // from class: com.kwad.components.ad.i.b.1
        @Override // com.kwad.components.core.proxy.m, com.kwad.sdk.core.c.c
        /* renamed from: a */
        public final void d(f fVar) {
            super.d(fVar);
            b.this.qZ.put(fVar, b.qU);
        }

        @Override // com.kwad.components.core.proxy.m, com.kwad.sdk.core.c.c
        /* renamed from: b */
        public final void c(f fVar) {
            super.c(fVar);
            b.this.qZ.remove(fVar);
            if (b.this.qZ.isEmpty()) {
                b.this.fZ();
            }
        }
    };
    private static final Object qU = new Object();
    private static final Map<Activity, Object> rb = new WeakHashMap();
    private static a rc = null;

    public interface a {
    }

    private b() {
        l.vB().a(this.ra);
        this.qW.add(2);
        this.qW.add(3);
        this.qW.add(13);
        this.qW.add(6);
    }

    private boolean J(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return false;
        }
        return this.qW.contains(Integer.valueOf(adTemplate.adStyle));
    }

    private void e(com.kwad.components.core.internal.api.a aVar) {
        this.qY.put(aVar, qU);
        if (g(aVar)) {
            c cVar = new c(aVar);
            cVar.gc();
            this.qX.add(cVar);
        }
    }

    private void f(com.kwad.components.core.internal.api.a aVar) {
        this.qY.remove(aVar);
        Iterator<c> it = this.qX.iterator();
        while (it.hasNext()) {
            it.next().d(aVar);
        }
        if (J(aVar.getAdTemplate())) {
            fZ();
        }
    }

    public static b fY() {
        if (qV == null) {
            synchronized (b.class) {
                try {
                    if (qV == null) {
                        qV = new b();
                    }
                } finally {
                }
            }
        }
        return qV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fZ() {
        boolean ga = ga();
        com.kwad.sdk.core.d.c.d("KsAdGlobalWatcher", "checkCurrentPage noSDKPage: " + ga);
        if (ga) {
            Iterator<c> it = this.qX.iterator();
            while (it.hasNext()) {
                it.next().ge();
            }
        }
    }

    private static boolean g(com.kwad.components.core.internal.api.a aVar) {
        if (aVar.supportPushAd()) {
            return com.kwad.sdk.core.response.b.a.df(com.kwad.sdk.core.response.b.e.eM(aVar.getAdTemplate()));
        }
        return false;
    }

    @Override // com.kwad.components.core.internal.api.b
    public final void c(com.kwad.components.core.internal.api.a aVar) {
        e(aVar);
        if (rc != null) {
            if (!this.qZ.isEmpty()) {
                Iterator<f> it = this.qZ.keySet().iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } else {
                Map<Activity, Object> map = rb;
                if (map.isEmpty()) {
                    return;
                }
                Iterator<Activity> it2 = map.keySet().iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }

    @Override // com.kwad.components.core.internal.api.b
    public final void d(com.kwad.components.core.internal.api.a aVar) {
        f(aVar);
        b(aVar);
    }

    public final synchronized boolean ga() {
        Iterator<com.kwad.components.core.internal.api.a> it = this.qY.keySet().iterator();
        while (it.hasNext()) {
            if (J(it.next().getAdTemplate())) {
                return false;
            }
        }
        return this.qZ.isEmpty();
    }

    public final void a(com.kwad.components.core.internal.api.a aVar) {
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public final void b(com.kwad.components.core.internal.api.a aVar) {
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public final void a(c cVar) {
        if (cVar != null) {
            this.qX.remove(cVar);
        }
    }
}
