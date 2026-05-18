package com.kwad.components.core.proxy.launchdialog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.launchdialog.g;
import com.kwad.components.core.proxy.n;
import com.kwad.sdk.utils.by;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements n {
    private static long aiu = 7000;
    private DetectEventType aiv;

    @Nullable
    private WeakReference<com.kwad.components.core.proxy.a> aiw;

    @NonNull
    private List<g> aix = new ArrayList();
    private a aiy = new a(this, 0);
    private boolean started = false;

    public class a implements f {
        private f aiA;
        private boolean aiB;

        private a() {
            this.aiB = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stop() {
            vF();
            this.aiA = null;
        }

        private void vF() {
            this.aiB = true;
        }

        @Override // com.kwad.components.core.proxy.launchdialog.f
        public final void j(com.kwad.components.core.proxy.a aVar) {
            f fVar = this.aiA;
            if (fVar == null) {
                return;
            }
            fVar.j(aVar);
        }

        @Override // com.kwad.components.core.proxy.launchdialog.f
        public final void k(com.kwad.components.core.proxy.a aVar) {
            f fVar;
            if (this.aiB || (fVar = this.aiA) == null) {
                return;
            }
            fVar.k(aVar);
            vF();
        }

        @Override // com.kwad.components.core.proxy.launchdialog.f
        public final void l(com.kwad.components.core.proxy.a aVar) {
            f fVar;
            if (this.aiB || (fVar = this.aiA) == null) {
                return;
            }
            fVar.l(aVar);
            vF();
        }

        @Override // com.kwad.components.core.proxy.launchdialog.f
        public final void m(com.kwad.components.core.proxy.a aVar) {
            f fVar;
            if (this.aiB || (fVar = this.aiA) == null) {
                return;
            }
            fVar.m(aVar);
            vF();
        }

        public /* synthetic */ a(c cVar, byte b) {
            this();
        }
    }

    public c(DetectEventType detectEventType, com.kwad.components.core.proxy.a aVar, g... gVarArr) {
        this.aiv = detectEventType;
        this.aiw = new WeakReference<>(aVar);
        this.aix.addAll(Arrays.asList(gVarArr));
    }

    private d vA() {
        com.kwad.components.core.proxy.a aVar;
        WeakReference<com.kwad.components.core.proxy.a> weakReference = this.aiw;
        if (weakReference == null || weakReference.get() == null || (aVar = this.aiw.get()) == null) {
            return null;
        }
        return aVar.vA();
    }

    private boolean vD() {
        if (this.aix.size() != 0) {
            return false;
        }
        this.aiy.k(vE());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.kwad.components.core.proxy.a vE() {
        WeakReference<com.kwad.components.core.proxy.a> weakReference = this.aiw;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.kwad.components.core.proxy.k
    public final void d(com.kwad.components.core.proxy.a aVar) {
        com.kwad.sdk.core.d.c.d("LifecycleSequence", this.started + " LifecycleSequence onPause: " + aVar.getPageName() + " , type:" + this.aiv);
        if (this.started) {
            a(vA());
        }
    }

    @Override // com.kwad.components.core.proxy.k
    public final void e(com.kwad.components.core.proxy.a aVar) {
        com.kwad.sdk.core.d.c.d("LifecycleSequence", this.started + " LifecycleSequence onStop: " + aVar.getPageName() + " , type:" + this.aiv);
        if (this.started) {
            a(vA());
        }
    }

    @Override // com.kwad.components.core.proxy.k
    public final void f(com.kwad.components.core.proxy.a aVar) {
        if (this.started) {
            a(vA());
        }
    }

    @Override // com.kwad.components.core.proxy.n
    public final boolean g(com.kwad.components.core.proxy.a aVar) {
        WeakReference<com.kwad.components.core.proxy.a> weakReference;
        if (aVar == null || (weakReference = this.aiw) == null || weakReference.get() == null) {
            return false;
        }
        return this.aiw.get().equals(aVar);
    }

    public final void start() {
        this.started = true;
        com.kwad.sdk.core.d.c.d("LifecycleSequence", "start call: " + this.aiv);
        by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.proxy.launchdialog.c.1
            @Override // java.lang.Runnable
            public final void run() {
                c.this.aiy.l(c.this.vE());
                com.kwad.sdk.core.d.c.d("LifecycleSequence", "DETECT_TIMEOUT call: " + c.this.aiv);
                c.this.stop();
            }
        }, aiu);
        d vA = vA();
        com.kwad.sdk.core.d.c.d("LifecycleSequence", "start call current: " + vA + this.aiv);
        a(vA);
    }

    public final void stop() {
        com.kwad.sdk.core.d.c.d("LifecycleSequence", "stop call: " + this.aiv);
        this.aiy.stop();
        this.started = false;
    }

    public final void a(f fVar) {
        this.aiy.aiA = fVar;
    }

    public final boolean b(DetectEventType detectEventType) {
        return detectEventType != null && detectEventType.equals(this.aiv);
    }

    @Override // com.kwad.components.core.proxy.k
    public final void c(com.kwad.components.core.proxy.a aVar) {
        com.kwad.sdk.core.d.c.d("LifecycleSequence", "LifecycleSequence onResume: " + aVar.getPageName() + " , type:" + this.aiv);
        if (this.started) {
            a(vA());
        }
    }

    private void a(d dVar) {
        com.kwad.sdk.core.d.c.d("LifecycleSequence", "checkMatch event: " + dVar);
        WeakReference<com.kwad.components.core.proxy.a> weakReference = this.aiw;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        if (this.aix.size() == 0) {
            this.aiy.k(vE());
            return;
        }
        g gVar = this.aix.get(0);
        if (gVar instanceof g.a) {
            if (this.aix.size() < 2) {
                this.aiy.m(vE());
                return;
            }
            g gVar2 = this.aix.get(1);
            if (!(gVar2 instanceof g.b)) {
                this.aiy.m(vE());
                return;
            }
            d vz = this.aiw.get().vz();
            g.b bVar = (g.b) gVar2;
            long vH = vz.vH();
            com.kwad.sdk.core.d.c.d("LifecycleSequence", "checkMatch last: " + vz);
            g.a aVar = (g.a) gVar;
            if (aVar.N(vH) && bVar.b(dVar.vG())) {
                this.aix.remove(gVar);
                this.aix.remove(gVar2);
                com.kwad.sdk.core.d.c.d("LifecycleSequence", "DurationMoreThanItem remove first: " + gVar + this.aiv);
                com.kwad.sdk.core.d.c.d("LifecycleSequence", "DurationMoreThanItem remove second: " + gVar2 + this.aiv);
                if (vD()) {
                    return;
                }
                this.aiy.j(vE());
                return;
            }
            com.kwad.sdk.core.d.c.d("LifecycleSequence", "DurationMoreThanItem not match two: " + aVar.N(vH) + ", " + bVar.b(dVar.vG()));
            this.aiy.m(vE());
            return;
        }
        if (gVar instanceof g.b) {
            if (((g.b) gVar).b(dVar.vG())) {
                this.aix.remove(gVar);
                com.kwad.sdk.core.d.c.d("LifecycleSequence", "PageEventItem remove: " + gVar);
                if (vD()) {
                    return;
                }
                this.aiy.j(vE());
                return;
            }
            this.aiy.m(vE());
        }
    }

    @Override // com.kwad.components.core.proxy.k
    public final void b(com.kwad.components.core.proxy.a aVar) {
        if (this.started) {
            a(vA());
        }
    }

    @Override // com.kwad.components.core.proxy.k
    public final void a(com.kwad.components.core.proxy.a aVar) {
        if (this.started) {
            a(vA());
        }
    }
}
