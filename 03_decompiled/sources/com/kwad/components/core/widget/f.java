package com.kwad.components.core.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends FrameLayout {
    private boolean avT;
    protected g kX;
    protected boolean lp;

    @NonNull
    protected Context mContext;

    public f(@NonNull Context context) {
        super(context);
        this.mContext = context;
        this.lp = as.VD();
    }

    private void zX() {
        boolean VD = as.VD();
        if (!this.avT || VD == this.lp) {
            return;
        }
        this.lp = VD;
        g gVar = this.kX;
        if (gVar != null) {
            gVar.k(!VD);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zX();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.avT = i == 0;
        zX();
    }

    public final void setOrientationChangeListener(g gVar) {
        this.kX = gVar;
    }
}
