package com.kwad.components.core.innerEc.live.g;

import com.kwad.components.core.innerEc.f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCShopEntranceControl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e extends a<PbSCShopEntranceControl> {
    private static PbSCShopEntranceControl i(byte[] bArr) {
        return (PbSCShopEntranceControl) f.qU().parseFrom(bArr, PbSCShopEntranceControl.class);
    }

    @Override // com.kwad.components.core.innerEc.live.g.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void g(PbSCShopEntranceControl pbSCShopEntranceControl) {
    }

    @Override // com.kwad.components.core.innerEc.live.g.a
    public final /* synthetic */ PbSCShopEntranceControl e(byte[] bArr) {
        return i(bArr);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        return f.qU().getPbPayloadType().getScShopEntranceControl();
    }
}
