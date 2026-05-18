package com.kwad.sdk.core.network;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h {
    private static volatile h aSG;
    private List<a> aSF = new CopyOnWriteArrayList();

    public interface a {
        void a(f fVar, int i);
    }

    private h() {
    }

    public static h Ma() {
        if (aSG == null) {
            synchronized (h.class) {
                try {
                    if (aSG == null) {
                        aSG = new h();
                    }
                } finally {
                }
            }
        }
        return aSG;
    }

    public final void a(a aVar) {
        this.aSF.add(aVar);
    }

    public final void b(f fVar, int i) {
        Iterator<a> it = this.aSF.iterator();
        while (it.hasNext()) {
            it.next().a(fVar, i);
        }
    }
}
