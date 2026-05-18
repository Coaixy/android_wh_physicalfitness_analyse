package com.opos.cmn.i;

import android.content.Context;
import android.graphics.RectF;
import android.os.PowerManager;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k {
    private static final RectF a(View view) {
        RectF rectF;
        try {
            int[] iArr = {-1, -1};
            view.getLocationOnScreen(iArr);
            rectF = new RectF(iArr[0], iArr[1], r3 + view.getWidth(), iArr[1] + view.getHeight());
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("ScreenUtils", "", (Throwable) e);
            rectF = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getViewScreenLocation=");
        sb.append(rectF != null ? rectF.toString() : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("ScreenUtils", sb.toString());
        return rectF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
    
        r0 = r0.getDisplayCutout();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r0 = r0.getBoundingRects();
     */
    @android.annotation.TargetApi(28)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final boolean b(android.view.View r4) {
        /*
            android.view.WindowInsets r0 = r4.getRootWindowInsets()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.view.DisplayCutout r0 = defpackage.m71.OooO00o(r0)
            if (r0 != 0) goto Lf
            return r1
        Lf:
            java.util.List r0 = defpackage.zj1.OooO00o(r0)
            if (r0 == 0) goto L39
            int r2 = r0.size()
            if (r2 > 0) goto L1c
            goto L39
        L1c:
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r0.next()
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>(r2)
            boolean r2 = a(r3, r4)
            if (r2 == 0) goto L20
            r4 = 1
            return r4
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.i.k.b(android.view.View):boolean");
    }

    public static final boolean a(Context context) {
        boolean z = true;
        if (context != null) {
            try {
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null) {
                    z = powerManager.isInteractive();
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("ScreenUtils", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("ScreenUtils", "is screenOn = " + z);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(android.content.Context r5, android.view.View r6) {
        /*
            r0 = 0
            if (r5 == 0) goto L8f
            if (r6 == 0) goto L8f
            boolean r1 = r6.isInTouchMode()
            if (r1 != 0) goto Ld
            goto L8f
        Ld:
            boolean r1 = r6.isShown()
            if (r1 != 0) goto L1b
            java.lang.String r5 = "ScreenUtils"
            java.lang.String r6 = "view not shown"
            com.opos.cmn.an.f.a.b(r5, r6)
            return r0
        L1b:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L26
            boolean r5 = b(r6)
            return r5
        L26:
            boolean r1 = com.opos.cmn.an.h.d.a.a(r5, r6)
            if (r1 != 0) goto L2d
            return r0
        L2d:
            int r1 = com.opos.cmn.an.h.f.a.j(r5)
            r2 = 1117650944(0x429e0000, float:79.0)
            r3 = 0
            if (r1 == 0) goto L7c
            r4 = 90
            if (r1 == r4) goto L71
            r4 = 180(0xb4, float:2.52E-43)
            if (r1 == r4) goto L5b
            r4 = 270(0x10e, float:3.78E-43)
            if (r1 == r4) goto L44
            r5 = 0
            goto L87
        L44:
            android.graphics.RectF r1 = new android.graphics.RectF
            int r4 = com.opos.cmn.an.h.f.a.c(r5)
            float r4 = (float) r4
            float r4 = r4 - r2
            int r2 = com.opos.cmn.an.h.f.a.c(r5)
            float r2 = (float) r2
            int r5 = com.opos.cmn.an.h.f.a.b(r5)
            float r5 = (float) r5
            r1.<init>(r4, r3, r2, r5)
        L59:
            r5 = r1
            goto L87
        L5b:
            android.graphics.RectF r1 = new android.graphics.RectF
            int r4 = com.opos.cmn.an.h.f.a.c(r5)
            float r4 = (float) r4
            float r4 = r4 - r2
            int r2 = com.opos.cmn.an.h.f.a.b(r5)
            float r2 = (float) r2
            int r5 = com.opos.cmn.an.h.f.a.c(r5)
            float r5 = (float) r5
            r1.<init>(r3, r4, r2, r5)
            goto L59
        L71:
            android.graphics.RectF r1 = new android.graphics.RectF
            int r5 = com.opos.cmn.an.h.f.a.b(r5)
            float r5 = (float) r5
            r1.<init>(r3, r3, r2, r5)
            goto L59
        L7c:
            android.graphics.RectF r1 = new android.graphics.RectF
            int r5 = com.opos.cmn.an.h.f.a.b(r5)
            float r5 = (float) r5
            r1.<init>(r3, r3, r5, r2)
            goto L59
        L87:
            boolean r5 = a(r5, r6)
            if (r5 == 0) goto L8f
            r5 = 1
            return r5
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.i.k.a(android.content.Context, android.view.View):boolean");
    }

    public static final boolean a(RectF rectF, View view) {
        boolean z = false;
        if (view != null && rectF != null) {
            try {
                RectF a2 = a(view);
                if (a2 != null) {
                    if (RectF.intersects(rectF, a2)) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("ScreenUtils", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("ScreenUtils", "isCoodinateInRect rect=" + rectF + ",view =" + view);
        return z;
    }
}
