package com.kwad.components.core.innerEc.a;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends KSFrameLayout {
    private final e Su;
    private a Sv;
    private final e Sw;
    private final com.kwad.components.core.widget.a.c fn;
    private final AdTemplate mAdTemplate;
    private Presenter mPresenter;
    private boolean rq;

    public b(@NonNull Context context, AdTemplate adTemplate, e eVar) {
        super(context);
        this.Sw = new e() { // from class: com.kwad.components.core.innerEc.a.b.1
            @Override // com.kwad.components.core.innerEc.a.e
            public final void oH() {
                if (b.this.Su != null) {
                    b.this.Su.oH();
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void oI() {
                if (b.this.Su != null) {
                    b.this.Su.oI();
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void pf() {
                b.this.eN();
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void ra() {
                if (b.this.Su != null) {
                    b.this.Su.ra();
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void re() {
                if (b.this.Su != null) {
                    b.this.Su.re();
                }
            }

            @Override // com.kwad.components.core.innerEc.a.e
            public final void rf() {
                if (b.this.Su != null) {
                    b.this.Su.rf();
                }
            }
        };
        this.mAdTemplate = adTemplate;
        this.Su = eVar;
        this.fn = new com.kwad.components.core.widget.a.c(this, 70);
        initMVP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eN() {
        if (this.rq) {
            return;
        }
        this.rq = true;
        this.Su.pf();
    }

    private void initMVP() {
        this.Sv = rd();
        Presenter onCreatePresenter = onCreatePresenter();
        this.mPresenter = onCreatePresenter;
        onCreatePresenter.O(this);
        this.mPresenter.q(this.Sv);
    }

    private static Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.a(new i());
        return presenter;
    }

    private a rd() {
        a aVar = new a();
        aVar.St = this;
        aVar.mAdTemplate = this.mAdTemplate;
        aVar.Pk = this.fn;
        aVar.Su = this.Sw;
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
        this.Sv.release();
        eN();
    }
}
