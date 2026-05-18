package com.kwad.components.core.innerEc;

import com.kwad.sdk.core.request.model.g;
import com.kwad.sdk.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.core.network.d {
    public b(String str, String str2) {
        g Np = g.Np();
        Np.fh(str);
        Np.fj(str2);
        putBody("userInfo", Np);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return h.EZ();
    }
}
