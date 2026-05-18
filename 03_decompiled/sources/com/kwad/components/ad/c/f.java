package com.kwad.components.ad.c;

import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.components.core.widget.a.c {
    public f(@NonNull View view, int i) {
        super(view, i);
    }

    @Override // com.kwad.components.core.widget.a.c, com.kwad.components.core.widget.a.a
    public final boolean af() {
        com.kwad.sdk.core.c.b.LQ();
        if (!com.kwad.sdk.core.c.b.isEnable()) {
            return super.af();
        }
        com.kwad.sdk.core.c.b.LQ();
        return com.kwad.sdk.core.c.b.isAppOnForeground() && super.af();
    }
}
