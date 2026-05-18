package com.kwad.components.core.innerEc.live.b.c;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ILiveLongConnection;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.core.innerEc.live.b.a.a {
    private ILiveLongConnection Uj;
    private com.kwad.components.core.innerEc.live.config.b Uw;
    private com.kwad.components.core.innerEc.live.e.b Uy;
    private boolean Ux = false;
    private final com.kwad.components.core.innerEc.live.config.a Uz = new com.kwad.components.core.innerEc.live.config.a() { // from class: com.kwad.components.core.innerEc.live.b.c.b.2
        @Override // com.kwad.components.core.innerEc.live.config.a
        public final void a(@NonNull com.kwad.components.core.innerEc.live.config.net.g gVar) {
        }

        @Override // com.kwad.components.core.innerEc.live.config.a
        public final void b(@NonNull com.kwad.components.core.innerEc.live.config.net.g gVar) {
            b.this.rN();
        }
    };

    private void aI(String str) {
        if (this.Ux) {
            return;
        }
        this.Ux = true;
        com.kwad.sdk.core.d.c.i("LiveAudienceLongConnectionPresenter", "destroyConnection , reason" + str);
        ILiveLongConnection iLiveLongConnection = this.Uj;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.release();
        }
        com.kwad.components.core.innerEc.live.e.b bVar = this.Uy;
        if (bVar != null) {
            bVar.destroy();
        }
    }

    private void rK() {
        this.Uy = new com.kwad.components.core.innerEc.live.e.b(this.Uj, new com.kwad.components.core.innerEc.live.e.c() { // from class: com.kwad.components.core.innerEc.live.b.c.b.1
            @Override // com.kwad.components.core.innerEc.live.e.c
            public final void a(ServerException serverException) {
                b.this.TC.Ul.h(serverException);
            }

            @Override // com.kwad.components.core.innerEc.live.e.c
            public final boolean rO() {
                return b.this.TC.Ue.isAdded();
            }
        });
    }

    private void rL() {
        ILiveLongConnection iLiveLongConnection = this.Uj;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.attached();
        }
    }

    private void rM() {
        ILiveLongConnection iLiveLongConnection = this.Uj;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.detached();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rN() {
        ILiveLongConnection iLiveLongConnection = this.Uj;
        if (iLiveLongConnection != null) {
            iLiveLongConnection.resume();
            this.Ux = false;
        }
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.core.innerEc.live.b.a.b bVar = this.TC;
        this.Uj = bVar.Uj;
        this.Uw = bVar.Uh;
        rK();
        this.Uw.a(this.Uz);
        rL();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        rM();
        this.Uw.b(this.Uz);
        aI("onUnbind");
    }
}
