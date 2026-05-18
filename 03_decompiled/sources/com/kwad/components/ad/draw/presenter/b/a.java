package com.kwad.components.ad.draw.presenter.b;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private InterfaceC0641a eO;

    @Nullable
    private b eP;
    private boolean eQ = false;
    private AdTemplate mAdTemplate;

    /* renamed from: com.kwad.components.ad.draw.presenter.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0641a {
        void aV();
    }

    public interface b {
        boolean aW();
    }

    public a(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    @MainThread
    public final void a(InterfaceC0641a interfaceC0641a) {
        this.eO = interfaceC0641a;
    }

    public final void aU() {
        InterfaceC0641a interfaceC0641a;
        if (this.eQ) {
            return;
        }
        this.eQ = true;
        if (e.eM(this.mAdTemplate).status == 1 || e.eM(this.mAdTemplate).status == 2 || e.eM(this.mAdTemplate).status == 3) {
            return;
        }
        b bVar = this.eP;
        if ((bVar == null || !bVar.aW()) && (interfaceC0641a = this.eO) != null) {
            interfaceC0641a.aV();
        }
    }

    @MainThread
    public final void a(b bVar) {
        this.eP = bVar;
    }
}
