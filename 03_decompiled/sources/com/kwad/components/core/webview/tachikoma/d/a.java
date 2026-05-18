package com.kwad.components.core.webview.tachikoma.d;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.n;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.i;
import com.kwad.components.core.webview.tachikoma.j;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a extends Presenter implements j {
    protected b atX;
    protected i gb;

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(o oVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public void aA() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        b bVar = (b) Sr();
        this.atX = bVar;
        a(bVar);
        if (this.gb == null) {
            this.gb = jf();
        }
        StyleTemplate styleTemplate = this.atX.aki;
        if (styleTemplate != null) {
            this.gb.a(styleTemplate);
        }
        i iVar = this.gb;
        b bVar2 = this.atX;
        iVar.a(bVar2.mActivity, bVar2.mAdResultData, this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public g getTouchCoordsView() {
        return this.atX.atY;
    }

    public i jf() {
        return new i(this.atX.BK, getContext());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.gb.kQ();
        this.gb = null;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public void a(p pVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(n nVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public void a(u uVar) {
    }

    public void a(b bVar) {
    }

    public void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
    }

    public void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
    }

    public void a(WebCloseStatus webCloseStatus) {
        e eVar = this.atX.arS;
        if (eVar != null) {
            eVar.dismiss();
        }
    }
}
