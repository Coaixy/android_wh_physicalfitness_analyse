package com.kwad.sdk.utils;

import android.content.Context;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class m<T> {
    protected boolean bnH = false;
    protected boolean enable;

    public m(boolean z) {
        this.enable = z;
    }

    @Nullable
    public final T cW(Context context) {
        if (!this.enable || this.bnH) {
            return null;
        }
        try {
            return cX(context);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return null;
        }
    }

    @Nullable
    public abstract T cX(Context context);

    public final void cr(boolean z) {
        this.enable = z;
    }
}
