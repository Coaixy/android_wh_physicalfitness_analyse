package com.kwad.components.core.innerEc.live.end;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements a {
    private final List<c> WA = new CopyOnWriteArrayList();
    private boolean WB;

    @Override // com.kwad.components.core.innerEc.live.end.a
    public final void a(@NonNull c cVar) {
        this.WA.add(cVar);
    }

    @Override // com.kwad.components.core.innerEc.live.end.a
    public final void b(@NonNull c cVar) {
        this.WA.remove(cVar);
    }

    @Override // com.kwad.components.core.innerEc.live.end.a
    public final boolean sC() {
        return this.WB;
    }

    @Override // com.kwad.components.core.innerEc.live.end.a
    public final void a(@NonNull LiveAudienceEndReason liveAudienceEndReason) {
        this.WB = true;
        Iterator<c> it = this.WA.iterator();
        while (it.hasNext()) {
            it.next().sf();
        }
    }
}
