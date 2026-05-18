package com.kwad.components.core.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.sdk.R;
import com.kwad.sdk.mvp.Presenter;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends d {
    private com.kwad.components.core.page.a.a acW;

    private c(Context context) {
        super(context);
        this.acW = null;
    }

    public static c a(Context context, AdWebViewActivityProxy.a aVar) {
        c cVar = new c(context);
        cVar.c(context, aVar);
        return cVar;
    }

    @Override // com.kwad.components.core.page.d, com.kwad.components.core.n.d
    @NonNull
    public final Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.a(new com.kwad.components.core.page.d.a());
        return presenter;
    }

    public final void setH5AuthListener(com.kwad.components.core.page.a.a aVar) {
        T t = this.aaN;
        if (t == 0) {
            this.acW = aVar;
        } else {
            ((com.kwad.components.core.page.d.a.b) t).setH5AuthListener(aVar);
        }
    }

    @Override // com.kwad.components.core.page.d, com.kwad.components.core.n.d
    /* renamed from: ua, reason: merged with bridge method [inline-methods] */
    public final com.kwad.components.core.page.d.a.b al() {
        com.kwad.components.core.page.d.a.b al = super.al();
        com.kwad.components.core.page.a.a aVar = this.acW;
        if (aVar != null) {
            al.setH5AuthListener(aVar);
            this.acW = null;
        }
        return al;
    }

    @Override // com.kwad.components.core.page.d, com.kwad.components.core.n.d
    public final void a(@NonNull ViewGroup viewGroup) {
        super.a(viewGroup);
        View findViewById = findViewById(R.id.ksad_web_tip_bar);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }
}
