package com.kwad.components.ad.draw.presenter.c;

import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.ad.l.b;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.draw.b.a {

    @Nullable
    private com.kwad.components.ad.l.b dM;
    private com.kwad.sdk.core.webview.d.a.a fa = new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.draw.presenter.c.b.1
        @Override // com.kwad.sdk.core.webview.d.a.a
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            if (b.this.dG.f1do != null) {
                b.this.dG.f1do.onAdClicked();
            }
        }
    };
    private FrameLayout fk;

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.l.b bVar = this.dG.dM;
        this.dM = bVar;
        if (bVar == null) {
            return;
        }
        bVar.a(this.fa);
        com.kwad.components.ad.l.b bVar2 = this.dM;
        FrameLayout frameLayout = this.fk;
        com.kwad.components.ad.draw.b.b bVar3 = this.dG;
        bVar2.a(frameLayout, bVar3.mRootContainer, bVar3.mAdTemplate, bVar3.mApkDownloadHelper);
        this.dM.a((b.InterfaceC0660b) null);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.fk = (FrameLayout) findViewById(R.id.ksad_play_end_web_card_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.ad.l.b bVar = this.dM;
        if (bVar != null) {
            bVar.nP();
        }
    }
}
