package com.kwad.components.core.innerEc.live.d;

import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final Set<a> WN = new HashSet();

    public final void b(a aVar) {
        if (aVar == null) {
            return;
        }
        this.WN.remove(aVar);
    }

    public final void sI() {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.d.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                Iterator it = b.this.WN.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).az();
                }
            }
        });
    }

    public final void a(a aVar) {
        if (aVar == null) {
            return;
        }
        this.WN.add(aVar);
    }

    public final void b(final TKRenderFailReason tKRenderFailReason) {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.d.b.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                Iterator it = b.this.WN.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).sc();
                }
            }
        });
    }
}
