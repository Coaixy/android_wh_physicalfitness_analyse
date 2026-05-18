package com.kwad.components.core.t;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class i implements View.OnClickListener {
    private j akT;

    public i() {
        this(false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.akT.a(view, this);
    }

    private i(boolean z) {
        this.akT = new j(false);
    }
}
