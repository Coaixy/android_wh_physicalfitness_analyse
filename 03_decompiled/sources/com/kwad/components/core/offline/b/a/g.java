package com.kwad.components.core.offline.b.a;

import com.kwad.components.offline.api.core.adInnerEc.IFullLive;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IHostLivePlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g implements IFullLive {
    @Override // com.kwad.components.offline.api.core.adInnerEc.IFullLive
    public final IHostLivePlayer getAdLivePlayModule(String str) {
        return com.kwad.components.core.innerEc.f.a(com.kwad.sdk.core.c.b.LQ().getApplication(), str);
    }
}
