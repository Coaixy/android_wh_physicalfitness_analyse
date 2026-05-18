package com.kwad.components.core.internal.api;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {

    @NonNull
    private List<b> aaA = new CopyOnWriteArrayList();
    private boolean aaB = false;
    private boolean aaC = false;

    public final void a(b bVar) {
        if (bVar == null) {
            return;
        }
        this.aaA.add(bVar);
    }

    public final void b(b bVar) {
        if (bVar == null) {
            return;
        }
        this.aaA.remove(bVar);
    }

    public final void h(a aVar) {
        com.kwad.sdk.core.d.c.d("KsAdListenerHolder", "notifyAdEnter: " + aVar + ", hadNotifiedEnter: " + this.aaC);
        if (this.aaC) {
            return;
        }
        Iterator<b> it = this.aaA.iterator();
        while (it.hasNext()) {
            it.next().c(aVar);
        }
        this.aaC = true;
    }

    public final void i(a aVar) {
        com.kwad.sdk.core.d.c.d("KsAdListenerHolder", "notifyAdExit: " + aVar + ", hadNotifiedExit: " + this.aaB);
        if (this.aaB) {
            return;
        }
        Iterator<b> it = this.aaA.iterator();
        while (it.hasNext()) {
            it.next().d(aVar);
        }
        this.aaB = true;
    }
}
