package com.kwad.components.core.innerEc.live.g;

import com.kwad.components.core.innerEc.f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCFeedPush;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c extends a<PbSCFeedPush> {
    private static PbSCFeedPush g(byte[] bArr) {
        return (PbSCFeedPush) f.qU().parseFrom(bArr, PbSCFeedPush.class);
    }

    @Override // com.kwad.components.core.innerEc.live.g.a
    public final /* synthetic */ PbSCFeedPush e(byte[] bArr) {
        return g(bArr);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        return f.qU().getPbPayloadType().getScFeedPush();
    }
}
