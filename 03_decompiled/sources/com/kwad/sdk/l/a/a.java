package com.kwad.sdk.l.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private final List<b> blI = new ArrayList();

    public final void addBackPressable(b bVar) {
        if (bVar != null) {
            this.blI.add(bVar);
        }
    }

    public final boolean onBackPressed() {
        Iterator<b> it = this.blI.iterator();
        while (it.hasNext()) {
            if (it.next().onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    public final void removeBackPressable(b bVar) {
        if (bVar != null) {
            this.blI.remove(bVar);
        }
    }

    public final void addBackPressable(b bVar, int i) {
        if (bVar != null) {
            this.blI.add(i, bVar);
        }
    }
}
