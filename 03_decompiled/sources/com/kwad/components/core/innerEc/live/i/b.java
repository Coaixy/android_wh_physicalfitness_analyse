package com.kwad.components.core.innerEc.live.i;

import android.view.View;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements View.OnClickListener {
    private final View.OnClickListener Xk;
    private long wb = 0;

    public b(View.OnClickListener onClickListener) {
        this.Xk = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (System.currentTimeMillis() - this.wb >= 500) {
                this.Xk.onClick(view);
                this.wb = System.currentTimeMillis();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
