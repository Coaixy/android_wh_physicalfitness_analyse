package com.kwad.components.core.t;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private Set<b> akL;

    public static class a {
        private static c akM = new c(0);
    }

    public interface b {
        void onPageClose();
    }

    public /* synthetic */ c(byte b2) {
        this();
    }

    public static c wF() {
        return a.akM;
    }

    public final void a(b bVar) {
        this.akL.add(bVar);
    }

    public final void b(b bVar) {
        this.akL.remove(bVar);
    }

    public final void wG() {
        if (this.akL.size() == 0) {
            return;
        }
        Iterator<b> it = this.akL.iterator();
        while (it.hasNext()) {
            it.next().onPageClose();
        }
    }

    private c() {
        this.akL = new HashSet();
    }
}
