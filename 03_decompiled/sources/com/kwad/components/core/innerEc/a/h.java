package com.kwad.components.core.innerEc.a;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    private final List<g> SF;

    public static class a {
        private static final h SG = new h(0);
    }

    public /* synthetic */ h(byte b) {
        this();
    }

    public static h rj() {
        return a.SG;
    }

    public final void a(g gVar) {
        this.SF.add(gVar);
    }

    public final void b(g gVar) {
        if (gVar != null) {
            this.SF.remove(gVar);
        }
    }

    public final void rk() {
        Iterator<g> it = this.SF.iterator();
        while (it.hasNext()) {
            it.next().dj();
        }
    }

    public final void rl() {
        Iterator<g> it = this.SF.iterator();
        while (it.hasNext()) {
            it.next().dk();
        }
    }

    private h() {
        this.SF = new CopyOnWriteArrayList();
    }
}
