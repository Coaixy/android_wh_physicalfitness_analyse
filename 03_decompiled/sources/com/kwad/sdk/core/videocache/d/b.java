package com.kwad.sdk.core.videocache.d;

import com.kwad.sdk.core.videocache.n;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements c {
    private HashMap<String, n> aZK = new HashMap<>();

    @Override // com.kwad.sdk.core.videocache.d.c
    public final void a(String str, n nVar) {
        this.aZK.put(str, nVar);
    }

    @Override // com.kwad.sdk.core.videocache.d.c
    public final n fE(String str) {
        if (this.aZK.containsKey(str)) {
            return this.aZK.get(str);
        }
        return null;
    }
}
