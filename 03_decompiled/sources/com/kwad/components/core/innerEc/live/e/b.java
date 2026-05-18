package com.kwad.components.core.innerEc.live.e;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.LiveLongConnectionServerException;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.LongConnectStatusListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    @NonNull
    private final ILiveLongConnection Uj;

    @NonNull
    private final c WQ;
    private boolean WR = true;
    private final LongConnectStatusListener WS;

    public b(@NonNull ILiveLongConnection iLiveLongConnection, @NonNull c cVar) {
        d dVar = new d() { // from class: com.kwad.components.core.innerEc.live.e.b.1
            @Override // com.kwad.components.core.innerEc.live.e.d, com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.LongConnectStatusListener
            public final void onServerException(LiveLongConnectionServerException liveLongConnectionServerException) {
                com.kwad.sdk.core.d.c.e("LiveLongConnectHelper", "onServerException errorCode: " + liveLongConnectionServerException.errorCode + " ,subCode:" + liveLongConnectionServerException.subCode + " ,errorMessage:" + liveLongConnectionServerException.errorMessage);
                if (b.this.WQ.rO()) {
                    if (a.aQ(liveLongConnectionServerException.errorCode) || a.aR(liveLongConnectionServerException.errorCode)) {
                        b.a(b.this, false);
                    } else {
                        com.kwad.sdk.core.d.c.e("LiveLongConnectHelper", "onServerException", liveLongConnectionServerException);
                    }
                    b.this.WQ.a(liveLongConnectionServerException);
                }
            }
        };
        this.WS = dVar;
        this.Uj = iLiveLongConnection;
        this.WQ = cVar;
        iLiveLongConnection.registerLongConnectStatusListener(dVar);
    }

    public final void destroy() {
        this.Uj.unregisterLongConnectStatusListener(this.WS);
        this.WR = true;
    }

    public static /* synthetic */ boolean a(b bVar, boolean z) {
        bVar.WR = false;
        return false;
    }
}
