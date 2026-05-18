package com.kwad.sdk.widget.swipe;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {
    private boolean bsH;

    public abstract boolean XF();

    public abstract boolean XG();

    public final boolean b(View view, MotionEvent motionEvent) {
        return !this.bsH && XF();
    }

    public final boolean c(View view, MotionEvent motionEvent) {
        return !this.bsH && XG();
    }
}
