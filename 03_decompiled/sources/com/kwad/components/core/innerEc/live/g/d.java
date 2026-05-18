package com.kwad.components.core.innerEc.live.g;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbKwaishopResourceLivePendantInfo;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PbSCKwaishopResourceLivePendantSignalData;
import com.kwad.sdk.utils.br;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d extends a<PbSCKwaishopResourceLivePendantSignalData> {
    protected final com.kwad.components.core.innerEc.live.b.a.b TC;

    public d(com.kwad.components.core.innerEc.live.b.a.b bVar) {
        this.TC = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.innerEc.live.g.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void g(@NonNull PbSCKwaishopResourceLivePendantSignalData pbSCKwaishopResourceLivePendantSignalData) {
        List<PbKwaishopResourceLivePendantInfo> pendantInfo;
        com.kwad.sdk.core.d.c.d("SCLiveShopStateMessage", "SC_LIVE_SHOP_STATE onMessageReceived");
        if (aM(pbSCKwaishopResourceLivePendantSignalData.getLiveStreamId()) && (pendantInfo = pbSCKwaishopResourceLivePendantSignalData.getPendantInfo()) != null) {
            com.kwad.components.core.innerEc.live.f.a aVar = new com.kwad.components.core.innerEc.live.f.a();
            aVar.liveStreamId = pbSCKwaishopResourceLivePendantSignalData.getLiveStreamId();
            aVar.WU = String.valueOf(pbSCKwaishopResourceLivePendantSignalData.getSellerId());
            ArrayList arrayList = new ArrayList();
            for (PbKwaishopResourceLivePendantInfo pbKwaishopResourceLivePendantInfo : pendantInfo) {
                if (pbKwaishopResourceLivePendantInfo != null) {
                    com.kwad.components.core.innerEc.live.f.b bVar = new com.kwad.components.core.innerEc.live.f.b();
                    bVar.WW = pbKwaishopResourceLivePendantInfo.getAreaCode();
                    bVar.WX = pbKwaishopResourceLivePendantInfo.getPendantResourceId();
                    bVar.WY = pbKwaishopResourceLivePendantInfo.getPendantCode();
                    bVar.action = pbKwaishopResourceLivePendantInfo.getAction();
                    bVar.WZ = pbKwaishopResourceLivePendantInfo.getEventData();
                    bVar.Xa = pbKwaishopResourceLivePendantInfo.getThroughInfo();
                    bVar.Xb = pbKwaishopResourceLivePendantInfo.isNeedServerProcess();
                    bVar.Xc = pbKwaishopResourceLivePendantInfo.isNeedBusinessHandle();
                    bVar.Xd = pbKwaishopResourceLivePendantInfo.getCallbackApi();
                    bVar.Xe = pbKwaishopResourceLivePendantInfo.isNeedRandomCall();
                    bVar.Xf = pbKwaishopResourceLivePendantInfo.getRandomRangeMillis();
                    bVar.Xg = pbKwaishopResourceLivePendantInfo.isNeedSignalFallback();
                    bVar.Xh = pbKwaishopResourceLivePendantInfo.getCallbackPath();
                    arrayList.add(bVar);
                }
            }
            aVar.WV = arrayList;
            if (arrayList.isEmpty()) {
                return;
            }
            a(aVar);
        }
    }

    private boolean aM(String str) {
        return br.isEquals(com.kwad.components.core.innerEc.live.i.e.aI(this.TC.mAdTemplate), str);
    }

    private static PbSCKwaishopResourceLivePendantSignalData h(byte[] bArr) {
        return (PbSCKwaishopResourceLivePendantSignalData) f.qU().parseFrom(bArr, PbSCKwaishopResourceLivePendantSignalData.class);
    }

    public abstract void a(com.kwad.components.core.innerEc.live.f.a aVar);

    @Override // com.kwad.components.core.innerEc.live.g.a
    public final /* synthetic */ PbSCKwaishopResourceLivePendantSignalData e(byte[] bArr) {
        return h(bArr);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public int getPayloadType() {
        try {
            return f.qU().getPbPayloadType().getScKwaishopResourceLivePendantSignalData();
        } catch (Exception unused) {
            return 960;
        }
    }
}
