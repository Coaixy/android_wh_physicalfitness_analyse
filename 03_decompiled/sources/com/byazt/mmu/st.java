package com.byazt.mmu;

import android.view.View;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 1694, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends com.byazt.ap.st {
    @Nullable
    public abstract View ix();

    public final View st() {
        try {
            return ix();
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }
}
