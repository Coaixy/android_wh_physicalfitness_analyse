package com.kwad.components.core.widget.a;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.sdk.api.core.fragment.KsFragment;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends a {
    private final AtomicBoolean avV;
    private KsFragment awa;
    private String awb;

    public b(@NonNull KsFragment ksFragment, @NonNull View view, int i) {
        super(view, 70);
        this.avV = new AtomicBoolean(false);
        this.awa = ksFragment;
    }

    private static boolean a(@NonNull KsFragment ksFragment) {
        return (ksFragment.isResumed() && !ksFragment.isAllFragmentIsHidden() && ksFragment.isVisible()) ? false : true;
    }

    @Override // com.kwad.components.core.widget.a.a
    public final boolean af() {
        KsFragment ksFragment = this.awa;
        if (ksFragment == null) {
            return false;
        }
        if (a(ksFragment)) {
            this.awb = "message fragment";
            return false;
        }
        this.awb = "message view";
        return Ab();
    }

    @Override // com.kwad.components.core.widget.a.a, com.kwad.sdk.core.j.a
    public final void release() {
        super.release();
        this.awa = null;
    }
}
