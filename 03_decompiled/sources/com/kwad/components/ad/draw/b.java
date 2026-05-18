package com.kwad.components.ad.draw;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.utils.cb;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.core.widget.a.c {
    private View mRootView;

    public b(@NonNull View view) {
        super(view, aG());
        this.mRootView = view;
    }

    private static int aG() {
        int JZ;
        try {
            JZ = ((int) e.JZ()) * 100;
        } catch (Throwable unused) {
        }
        if (JZ < 0 || JZ > 100) {
            return 70;
        }
        return JZ;
    }

    @Override // com.kwad.components.core.widget.a.c, com.kwad.components.core.widget.a.a
    public final boolean af() {
        return cb.a(this.mRootView, aG(), true);
    }
}
