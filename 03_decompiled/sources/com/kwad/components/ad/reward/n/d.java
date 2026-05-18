package com.kwad.components.ad.reward.n;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d {
    public void a(r rVar) {
    }

    public void ad(boolean z) {
    }

    public final void b(@NonNull r rVar) {
        a(rVar);
        hW().getContext();
        ad(as.VD());
    }

    public abstract ViewGroup hW();

    public void onUnbind() {
    }
}
