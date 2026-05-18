package com.kwad.components.core.s.b;

import android.view.View;
import android.widget.FrameLayout;
import com.kwad.components.core.proxy.f;
import com.kwad.sdk.R;
import com.kwad.sdk.components.o;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends Presenter {
    private FrameLayout aks;
    private com.kwad.components.core.s.a.b akv;
    private o aky;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.akv = (com.kwad.components.core.s.a.b) Sr();
        this.aks = (FrameLayout) findViewById(R.id.ksad_js_container);
        this.aky = this.akv.akm.a(null);
        this.akv.aaL.add(new com.kwad.components.core.n.a.a() { // from class: com.kwad.components.core.s.b.b.1
            @Override // com.kwad.components.core.n.a.a
            public final void c(f fVar) {
            }

            @Override // com.kwad.components.core.n.a.a
            public final void d(f fVar) {
            }

            @Override // com.kwad.components.core.n.a.a
            public final void hf() {
            }

            @Override // com.kwad.components.core.n.a.a
            public final void hg() {
                if (b.this.akv.akl != null) {
                    b.this.akv.akl.callbackDismiss();
                }
            }
        });
        if (this.aky == null) {
            if (getActivity() != null) {
                getActivity().finish();
            }
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            View view = this.aky.getView();
            view.setLayoutParams(layoutParams);
            this.aks.addView(view);
            this.aky.bindActivity(getActivity());
            this.aky.render();
        }
    }

    public final boolean onBackPressed() {
        o oVar = this.aky;
        return oVar != null && oVar.onBackPressed();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
