package com.kwad.components.core.e.e;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    private final List<f> Rd;

    public static class a {
        private static final g Re = new g(0);
    }

    public /* synthetic */ g(byte b) {
        this();
    }

    public static g qw() {
        return a.Re;
    }

    public final void a(f fVar) {
        this.Rd.add(fVar);
    }

    public final void b(f fVar) {
        if (fVar != null) {
            this.Rd.remove(fVar);
        }
    }

    public final void qx() {
        Iterator<f> it = this.Rd.iterator();
        while (it.hasNext()) {
            it.next().show();
        }
    }

    public final void qy() {
        Iterator<f> it = this.Rd.iterator();
        while (it.hasNext()) {
            it.next().dismiss();
        }
    }

    private g() {
        this.Rd = new CopyOnWriteArrayList();
    }
}
