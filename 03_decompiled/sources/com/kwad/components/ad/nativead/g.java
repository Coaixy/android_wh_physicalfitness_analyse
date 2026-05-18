package com.kwad.components.ad.nativead;

import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.sdk.utils.cb;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends com.kwad.components.core.widget.a.c {
    private final View mRootView;

    public g(@NonNull View view) {
        this(view, fy());
    }

    private static int fy() {
        int JY;
        try {
            JY = ((int) com.kwad.sdk.core.config.e.JY()) * 100;
        } catch (Throwable unused) {
        }
        if (JY < 0 || JY > 100) {
            return 30;
        }
        return JY;
    }

    @Override // com.kwad.components.core.widget.a.c, com.kwad.components.core.widget.a.a
    public final boolean af() {
        return cb.a(this.mRootView, fy(), true);
    }

    private g(@NonNull View view, int i) {
        super(view, i);
        this.mRootView = view;
    }
}
