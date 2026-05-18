package com.kwad.components.core.e.a;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends KSFrameLayout {
    private final d Pl;
    private a Pu;
    private final d Pw;
    private final com.kwad.components.core.widget.a.c fn;
    private final AdTemplate mAdTemplate;
    private Presenter mPresenter;
    private boolean rq;

    public g(@NonNull Context context, AdTemplate adTemplate, d dVar) {
        super(context);
        this.Pw = new d() { // from class: com.kwad.components.core.e.a.g.1
            @Override // com.kwad.components.core.e.a.d
            public final void pf() {
                g.this.eN();
            }
        };
        this.mAdTemplate = adTemplate;
        this.Pl = dVar;
        this.fn = new com.kwad.components.core.widget.a.c(this, 70);
        initMVP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eN() {
        if (this.rq) {
            return;
        }
        this.rq = true;
        this.Pl.pf();
    }

    private void initMVP() {
        this.Pu = pm();
        Presenter onCreatePresenter = onCreatePresenter();
        this.mPresenter = onCreatePresenter;
        onCreatePresenter.O(this);
        this.mPresenter.q(this.Pu);
    }

    private static Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.a(new f());
        return presenter;
    }

    private a pm() {
        a aVar = new a();
        aVar.Pj = this;
        aVar.mAdTemplate = this.mAdTemplate;
        aVar.Pk = this.fn;
        aVar.Pl = this.Pw;
        return aVar;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
        com.kwad.sdk.core.d.c.d("InstalledActivateView", "onViewAttached");
        this.fn.zZ();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        com.kwad.sdk.core.d.c.d("InstalledActivateView", "onViewDetached");
        this.fn.release();
        this.mPresenter.destroy();
        this.Pu.release();
        eN();
    }
}
