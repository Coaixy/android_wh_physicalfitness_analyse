package com.kwad.components.core.innerEc.live.b.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i extends com.kwad.components.core.innerEc.live.b.a.a {
    private com.kwad.components.core.innerEc.live.config.b Uh;
    private com.kwad.components.core.innerEc.live.end.a Ui;
    private final com.kwad.components.core.innerEc.live.end.c VC = new com.kwad.components.core.innerEc.live.end.c() { // from class: com.kwad.components.core.innerEc.live.b.c.i.1
        @Override // com.kwad.components.core.innerEc.live.end.c
        public final void sf() {
        }
    };
    private boolean Wx;

    private void rD() {
        this.Uh.rD();
    }

    private void sz() {
        if (this.Wx) {
            return;
        }
        com.kwad.components.core.innerEc.live.end.a aVar = this.Ui;
        if (aVar == null || !aVar.sC()) {
            this.Wx = true;
            rD();
        }
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.core.innerEc.live.b.a.b bVar = this.TC;
        com.kwad.components.core.innerEc.live.config.b bVar2 = bVar.Uh;
        this.Uh = bVar2;
        bVar2.a(bVar);
        com.kwad.components.core.innerEc.live.end.a aVar = this.TC.Ui;
        this.Ui = aVar;
        aVar.a(this.VC);
        sz();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.Ui.b(this.VC);
    }
}
