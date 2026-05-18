package com.kwad.components.core.webview.tachikoma.e;

import com.kwad.components.core.webview.tachikoma.f.g;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private final Set<g> aux;

    public static class a {
        private static final c auD = new c(0);
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str, String str2) {
        if (this.aux.size() == 0) {
            return;
        }
        Iterator it = new HashSet(this.aux).iterator();
        while (it.hasNext()) {
            ((g) it.next()).v(str2);
        }
    }

    public static c zF() {
        return a.auD;
    }

    public final void b(g gVar) {
        this.aux.remove(gVar);
    }

    public final void c(final String str, final long j, final long j2, final long j3) {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.e.c.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                c.this.b(str, j, j2, j3);
            }
        });
    }

    public final void u(final String str, final String str2) {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.e.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                c.this.t(str, str2);
            }
        });
    }

    public final void zG() {
        this.aux.clear();
    }

    private c() {
        this.aux = new CopyOnWriteArraySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, long j, long j2, long j3) {
        if (this.aux.size() == 0) {
            return;
        }
        Iterator it = new HashSet(this.aux).iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(str, j, j2, j3);
        }
    }

    public final void a(g gVar) {
        if (gVar != null) {
            this.aux.add(gVar);
        }
    }
}
