package com.kwad.components.core.innerEc.live.g;

import com.kwad.components.core.innerEc.f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCActivityLiveInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b extends a<PbSCActivityLiveInfo> {
    private static PbSCActivityLiveInfo f(byte[] bArr) {
        return (PbSCActivityLiveInfo) f.qU().parseFrom(bArr, PbSCActivityLiveInfo.class);
    }

    @Override // com.kwad.components.core.innerEc.live.g.a
    public final /* synthetic */ PbSCActivityLiveInfo e(byte[] bArr) {
        return f(bArr);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        return f.qU().getPbPayloadType().getScActivityLiveInfo();
    }
}
