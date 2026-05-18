package com.kwad.components.ad.i;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private final AtomicBoolean ru;
    private final List<com.kwad.components.ad.b.a.b> rv;

    public static class a {
        private static final e rw = new e(0);
    }

    public /* synthetic */ e(byte b) {
        this();
    }

    public static e gl() {
        return a.rw;
    }

    public final boolean V() {
        return this.ru.get();
    }

    public final void a(com.kwad.components.ad.b.a.b bVar) {
        if (bVar != null) {
            this.rv.add(bVar);
        }
    }

    public final void b(com.kwad.components.ad.b.a.b bVar) {
        if (bVar != null) {
            this.rv.remove(bVar);
        }
    }

    public final void gh() {
        this.ru.set(true);
        Iterator<com.kwad.components.ad.b.a.b> it = this.rv.iterator();
        while (it.hasNext()) {
            it.next().W();
        }
    }

    public final void gj() {
        this.ru.set(false);
        Iterator<com.kwad.components.ad.b.a.b> it = this.rv.iterator();
        while (it.hasNext()) {
            it.next().X();
        }
    }

    private e() {
        this.ru = new AtomicBoolean();
        this.rv = new CopyOnWriteArrayList();
    }
}
