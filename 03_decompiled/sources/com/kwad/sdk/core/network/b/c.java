package com.kwad.sdk.core.network.b;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static b Mw() {
        h hVar = (h) ServiceProvider.get(h.class);
        return (hVar == null || !hVar.FO()) ? new a() : new d();
    }
}
