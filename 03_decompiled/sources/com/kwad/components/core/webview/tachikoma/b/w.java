package com.kwad.components.core.webview.tachikoma.b;

import androidx.annotation.NonNull;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class w implements com.kwad.sdk.core.webview.c.a {
    protected com.kwad.sdk.core.webview.c.c ats;

    @NonNull
    protected CopyOnWriteArrayList<com.kwad.sdk.core.b> att = new CopyOnWriteArrayList<>();

    public void a(final com.kwad.sdk.core.b bVar) {
        if (this.ats != null) {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.b.w.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    com.kwad.sdk.core.webview.c.c cVar = w.this.ats;
                    if (cVar != null) {
                        cVar.b(bVar);
                    }
                }
            });
        } else {
            this.att.add(bVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public void onDestroy() {
        this.ats = null;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.ats = cVar;
        if (this.att.size() > 0) {
            Iterator<com.kwad.sdk.core.b> it = this.att.iterator();
            while (it.hasNext()) {
                com.kwad.sdk.core.b next = it.next();
                a(next);
                this.att.remove(next);
            }
        }
    }
}
