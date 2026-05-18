package com.kwad.components.ad.reward;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.c.r;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private final Set<com.kwad.components.ad.reward.e.m> rF;

    public static class a {
        private static final c rI = new c(0);
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    public static c gu() {
        return a.rI;
    }

    public final void b(com.kwad.components.ad.reward.e.m mVar) {
        this.rF.remove(mVar);
    }

    public final void c(@Nullable final r rVar) {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                c.this.b(rVar);
            }
        });
    }

    private c() {
        this.rF = new HashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(@Nullable r rVar) {
        if (this.rF.size() == 0) {
            return;
        }
        Iterator<com.kwad.components.ad.reward.e.m> it = this.rF.iterator();
        while (it.hasNext()) {
            it.next().a(rVar);
        }
    }

    public final void a(com.kwad.components.ad.reward.e.m mVar) {
        if (mVar != null) {
            this.rF.add(mVar);
        }
    }
}
