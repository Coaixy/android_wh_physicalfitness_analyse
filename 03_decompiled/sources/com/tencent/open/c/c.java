package com.tencent.open.c;

import android.content.Context;
import android.view.WindowInsets;
import android.widget.FrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends FrameLayout {
    public c(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        r0 = r5.getBoundingRects();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000a, code lost:
    
        r5 = r5.getDisplayCutout();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.view.WindowInsets r5) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L7
            return
        L7:
            if (r5 != 0) goto La
            return
        La:
            android.view.DisplayCutout r5 = defpackage.m71.OooO00o(r5)
            if (r5 != 0) goto L11
            return
        L11:
            java.util.List r0 = defpackage.zj1.OooO00o(r5)
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            goto L42
        L1e:
            int r0 = defpackage.bh.OooO00o(r5)
            r1 = 0
            int r0 = java.lang.Math.max(r0, r1)
            int r2 = defpackage.ah.OooO00o(r5)
            int r2 = java.lang.Math.max(r2, r1)
            int r3 = defpackage.dh.OooO00o(r5)
            int r3 = java.lang.Math.max(r3, r1)
            int r5 = defpackage.ch.OooO00o(r5)
            int r5 = java.lang.Math.max(r5, r1)
            r4.setPadding(r0, r2, r3, r5)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.c.c.a(android.view.WindowInsets):void");
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        a(windowInsets);
        return super.onApplyWindowInsets(windowInsets);
    }
}
