package com.kwad.sdk.core.view;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private List<c> baV = new CopyOnWriteArrayList();

    private boolean c(c cVar) {
        if (cVar != null) {
            return this.baV.contains(cVar);
        }
        return false;
    }

    public final void a(c cVar) {
        if (c(cVar)) {
            return;
        }
        this.baV.add(cVar);
    }

    public final void b(c cVar) {
        this.baV.remove(cVar);
    }

    public final void j(View view, boolean z) {
        Iterator<c> it = this.baV.iterator();
        while (it.hasNext()) {
            it.next().i(view, z);
        }
    }
}
