package com.kwad.components.core.innerEc.live.video.reconnect;

import com.kwad.sdk.h;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.core.innerEc.b.a {
    public b(com.kwad.components.core.innerEc.live.base.b bVar, Map<String, String> map) {
        super(map);
        putBody("liveParam", bVar);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return h.Fk();
    }
}
