package com.kwad.components.core.l;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private CopyOnWriteArrayList<b> aaD = new CopyOnWriteArrayList<>();
    private volatile boolean aaE;

    /* renamed from: com.kwad.components.core.l.a$a, reason: collision with other inner class name */
    public static final class C0721a {
        private static final a aaF = new a();
    }

    public static class b {
        private final c aaG;
        public boolean aaH;

        public b(c cVar) {
            this.aaG = cVar;
        }
    }

    public interface c {
        void bF();
    }

    public static boolean b(b bVar) {
        if (bVar == null) {
            return true;
        }
        return bVar.aaH;
    }

    public static a tl() {
        return C0721a.aaF;
    }

    public final void a(b bVar) {
        if (this.aaD.contains(bVar)) {
            return;
        }
        if (!this.aaE) {
            this.aaE = true;
            bVar.aaH = true;
        }
        this.aaD.add(bVar);
    }

    public final void c(b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar.aaH) {
            bVar.aaH = false;
            this.aaE = false;
        }
        this.aaD.remove(bVar);
        if (this.aaD.size() == 0 || this.aaE) {
            return;
        }
        this.aaD.get(0).aaH = true;
        this.aaE = true;
        this.aaD.get(0).aaG.bF();
    }
}
