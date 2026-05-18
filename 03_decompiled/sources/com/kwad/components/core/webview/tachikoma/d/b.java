package com.kwad.components.core.webview.tachikoma.d;

import android.app.Activity;
import com.kwad.components.core.webview.tachikoma.d.e;
import com.kwad.components.core.webview.tachikoma.k;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.components.l;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.widget.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.mvp.a {
    public String BE;
    public long BK;
    public com.kwad.components.core.webview.tachikoma.f.c akg;
    public StyleTemplate aki;
    public e arS;
    public g atY;
    public l atZ;
    public k aua;
    public boolean aub;
    public e.a auc;
    public Activity mActivity;
    public AdResultData mAdResultData;

    public final void a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
    }

    @Override // com.kwad.sdk.mvp.a
    public void release() {
        this.arS = null;
        this.mActivity = null;
        this.atY = null;
    }
}
