package com.byazt.hg;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.ExitInstallListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1483, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final ExitInstallListener st;

    public st(ExitInstallListener exitInstallListener) {
        this.st = exitInstallListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st != null && com.byazt.n.l.st(sparseArray).ix().intValue(-99999987) == 223101) {
            this.st.onExitInstall();
        }
        return null;
    }
}
