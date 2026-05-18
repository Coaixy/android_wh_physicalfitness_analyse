package com.kwad.components.ad.reward.presenter.f;

import com.kwad.components.ad.reward.g;
import com.kwad.components.core.webview.jshandler.az;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements g.a {
    private boolean Ax;
    private boolean Ay;
    private az de;

    private void kp() {
        az azVar = this.de;
        if (azVar == null || !this.Ay) {
            return;
        }
        if (this.Ax) {
            azVar.yA();
            return;
        }
        azVar.yw();
        this.de.yx();
        this.Ax = true;
    }

    public final void A(com.kwad.components.ad.reward.g gVar) {
        gVar.a(this);
    }

    public final void B(com.kwad.components.ad.reward.g gVar) {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        gVar.b(this);
    }

    public final void az() {
        kp();
    }

    public final void b(az azVar) {
        this.de = azVar;
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hk() {
        this.Ay = true;
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hl() {
        this.Ay = true;
        kp();
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hm() {
        this.Ay = false;
        az azVar = this.de;
        if (azVar != null) {
            azVar.yB();
        }
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hn() {
        this.Ay = false;
    }

    public final void kq() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
    }
}
