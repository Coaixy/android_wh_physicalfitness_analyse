package com.hihonor.adsdk.common.f;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class c0 implements ViewTreeObserver.OnPreDrawListener {
    public static final int hnadsj = 74;
    public static final int hnadsk = 0;
    private static final String hnadsl = "ViewMonitor";
    private static final Map<View, c0> hnadsm = new ConcurrentHashMap();
    private final View hnadsd;
    private boolean hnadse;
    private long hnadsf;
    private int hnadsg;
    private final Rect hnadsh;
    private int hnadsi;

    public c0(View view) {
        this.hnadsh = new Rect();
        this.hnadsi = 0;
        this.hnadsd = view;
    }

    private void hnadsi() {
        if (this.hnadse) {
            return;
        }
        this.hnadse = true;
        this.hnadsf = System.currentTimeMillis();
        hnadsj();
        this.hnadsg = 0;
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsl, "Ad view shown", new Object[0]);
    }

    private void hnadsk() {
        View view = this.hnadsd;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            Map<View, c0> map = hnadsm;
            c0 c0Var = map.get(this.hnadsd);
            if (c0Var != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(c0Var);
            }
            map.put(this.hnadsd, this);
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnPreDrawListener(this);
            }
        }
    }

    public void hnadsa(long j, int i) {
    }

    public int hnadsb() {
        return this.hnadsg;
    }

    public boolean hnadsc() {
        return this.hnadse && this.hnadsd.isShown();
    }

    public boolean hnadsd() {
        boolean z = false;
        boolean z2 = this.hnadsd.isShown() && this.hnadsd.getLocalVisibleRect(this.hnadsh) && this.hnadsd.hasWindowFocus();
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsl, (Object) ("isValidVisibleArea,start isShowing: " + z2));
        int width = this.hnadsd.getWidth() * this.hnadsd.getHeight();
        if (z2 && width > 0) {
            int width2 = this.hnadsh.width() * this.hnadsh.height();
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsl, (Object) ("isValidVisibleArea,area: " + width + ",showArea: " + width2));
            int i = (width2 * 100) / width;
            hnadsa(i);
            if (i <= this.hnadsi) {
                com.hihonor.adsdk.common.b.b.hnadsa(hnadsl, (Object) "isValidVisibleArea,set isShowing false");
                com.hihonor.adsdk.common.b.b.hnadsa(hnadsl, (Object) ("isValidVisibleArea,return isShowing: " + z));
                return z;
            }
        }
        z = z2;
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsl, (Object) ("isValidVisibleArea,return isShowing: " + z));
        return z;
    }

    public boolean hnadse() {
        return this.hnadsg <= 0;
    }

    public void hnadsf() {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsl, "Ad view detach from window", new Object[0]);
        hnadsl();
        hnadsh();
    }

    public void hnadsg() {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsl, "Ad view attached to window", new Object[0]);
        hnadsk();
        hnadsa();
    }

    public void hnadsh() {
        if (this.hnadse) {
            this.hnadse = false;
            hnadsa(System.currentTimeMillis() - this.hnadsf, this.hnadsg);
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsl, "Ad view hide", new Object[0]);
        }
    }

    public void hnadsj() {
    }

    public void hnadsl() {
        View view = this.hnadsd;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            hnadsm.remove(this.hnadsd);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        hnadsa();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (r3 <= r5.hnadsi) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void hnadsa() {
        /*
            r5 = this;
            android.view.View r0 = r5.hnadsd
            boolean r0 = r0.isShown()
            r1 = 0
            if (r0 == 0) goto L15
            android.view.View r0 = r5.hnadsd
            android.graphics.Rect r2 = r5.hnadsh
            boolean r0 = r0.getLocalVisibleRect(r2)
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = r1
        L16:
            android.view.View r2 = r5.hnadsd
            int r2 = r2.getWidth()
            android.view.View r3 = r5.hnadsd
            int r3 = r3.getHeight()
            int r2 = r2 * r3
            if (r0 == 0) goto L3f
            if (r2 <= 0) goto L3f
            android.graphics.Rect r3 = r5.hnadsh
            int r3 = r3.width()
            android.graphics.Rect r4 = r5.hnadsh
            int r4 = r4.height()
            int r3 = r3 * r4
            int r3 = r3 * 100
            int r3 = r3 / r2
            r5.hnadsa(r3)
            int r2 = r5.hnadsi
            if (r3 > r2) goto L3f
            goto L40
        L3f:
            r1 = r0
        L40:
            if (r1 == 0) goto L46
            r5.hnadsi()
            goto L49
        L46:
            r5.hnadsh()
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.common.f.c0.hnadsa():void");
    }

    public c0(View view, int i) {
        this.hnadsh = new Rect();
        this.hnadsd = view;
        this.hnadsi = i;
    }

    public void hnadsa(int i) {
        this.hnadsg = i;
    }
}
