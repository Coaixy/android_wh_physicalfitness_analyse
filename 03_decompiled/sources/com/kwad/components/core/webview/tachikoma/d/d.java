package com.kwad.components.core.webview.tachikoma.d;

import android.view.View;
import android.widget.FrameLayout;
import com.kwad.sdk.R;
import com.kwad.sdk.components.o;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends Presenter {
    private FrameLayout aks;
    private o aky;
    private e arS;
    protected b atX;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        b bVar = (b) Sr();
        this.atX = bVar;
        e eVar = bVar.arS;
        this.arS = eVar;
        if (eVar != null) {
            eVar.a(new com.kwad.components.core.webview.tachikoma.f.e() { // from class: com.kwad.components.core.webview.tachikoma.d.d.1
                @Override // com.kwad.components.core.webview.tachikoma.f.e
                public final void hh() {
                }

                @Override // com.kwad.components.core.webview.tachikoma.f.e
                public final void hp() {
                }
            });
        }
        o a2 = this.atX.aua.a(null);
        this.aky = a2;
        if (a2 == null) {
            this.atX.atZ.callbackPageStatus(false, null);
            this.arS.getDialog().dismiss();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View view = this.aky.getView();
        view.setLayoutParams(layoutParams);
        this.aks.addView(view);
        this.aky.render();
        this.atX.atZ.callbackPageStatus(true, null);
    }

    public final boolean onBackPressed() {
        o oVar = this.aky;
        return oVar != null && oVar.onBackPressed();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.aks = (FrameLayout) findViewById(R.id.ksad_tk_dialog_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
