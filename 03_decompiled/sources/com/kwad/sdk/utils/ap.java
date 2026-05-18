package com.kwad.sdk.utils;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ap {
    private Map<String, com.kwad.sdk.core.webview.a> boH;
    private Map<String, com.kwad.sdk.core.webview.c.c> boI;

    public final void a(String str, com.kwad.sdk.core.webview.a aVar) {
        this.boH.put(str, aVar);
    }

    public final void b(String str, com.kwad.sdk.core.webview.c.c cVar) {
        this.boI.put(str, cVar);
    }

    public final com.kwad.sdk.core.webview.a hP(String str) {
        return this.boH.get(str);
    }

    public final com.kwad.sdk.core.webview.c.c hQ(String str) {
        return this.boI.get(str);
    }

    public final void release() {
        Iterator<com.kwad.sdk.core.webview.a> it = this.boH.values().iterator();
        while (it.hasNext()) {
            it.next().qo();
        }
        this.boH.clear();
        this.boI.clear();
    }
}
