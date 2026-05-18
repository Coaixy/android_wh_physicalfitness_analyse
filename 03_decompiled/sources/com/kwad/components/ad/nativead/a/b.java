package com.kwad.components.ad.nativead.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.nativead.d;
import com.kwad.components.core.e.d.d;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.mvp.a {

    @Nullable
    public d mApkDownloadHelper;

    @NonNull
    public KsNativeAd.VideoPlayListener oW;
    public boolean pE = false;
    public boolean pF = false;

    @NonNull
    public d.a pf;

    @NonNull
    public AdBasePvFrameLayout pt;

    @NonNull
    public com.kwad.components.ad.nativead.d.a pz;

    @Override // com.kwad.sdk.mvp.a
    public final void release() {
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.clear();
        }
        this.pz.release();
    }
}
