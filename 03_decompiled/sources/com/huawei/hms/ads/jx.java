package com.huawei.hms.ads;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.beans.inner.AnalysisEventReport;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jx extends jv {
    public static final String Code = "4";
    private static final String[] F = {"com.huawei.openalliance.ad.views.ScanningRelativeLayout", "com.huawei.openalliance.ad.views.ParticleRelativeLayout"};
    private static final String S = "ShadeDetector";
    private View D;
    private double L;

    /* renamed from: a, reason: collision with root package name */
    private double f5399a;
    private int b;
    private int c;
    private int d;
    private int e;
    private double f;
    private String g;

    public jx(Context context, AdContentData adContentData, View view) {
        super(context, adContentData);
        this.L = 0.0d;
        this.f5399a = 0.0d;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0.0d;
        this.D = view;
    }

    private int Code(Rect rect, int i) {
        int i2 = rect.right;
        int i3 = this.c;
        if (i2 <= i3) {
            return (this.c - this.b) - (Math.max(rect.left - this.b, 0) + Math.min(this.c - rect.right, i));
        }
        int i4 = rect.left;
        int i5 = this.b;
        if (i4 >= i5) {
            int min = Math.min(i4 - i5, i);
            int i6 = rect.right;
            int i7 = this.c;
            return (i7 - this.b) - (min + (i6 - i7 <= 0 ? i7 - i6 : 0));
        }
        if (i4 >= i5 || i2 <= i3) {
            return 0;
        }
        return i3 - i5;
    }

    private boolean I(View view) {
        if (view == null) {
            return false;
        }
        for (String str : F) {
            if (str.equals(view.getClass().getName())) {
                fh.Code(S, "shaded by animator view.");
                this.f = 0.0d;
                return true;
            }
        }
        return false;
    }

    private double V(View view) {
        if (view == null) {
            return this.f;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup)) {
            return this.f;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int indexOfChild = viewGroup.indexOfChild(view);
        while (true) {
            indexOfChild++;
            if (indexOfChild >= viewGroup.getChildCount()) {
                double d = this.f;
                return d < 0.5d ? V(viewGroup) : d;
            }
            View childAt = viewGroup.getChildAt(indexOfChild);
            if (childAt.getVisibility() == 0) {
                Rect rect = new Rect();
                childAt.getGlobalVisibleRect(rect);
                Code(rect);
                if (this.f >= 0.5d && !I(childAt)) {
                    this.g = childAt.getClass().getName();
                    return this.f;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (r4 > r1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Code(android.graphics.Rect r9) {
        /*
            r8 = this;
            int r0 = r8.c
            int r1 = r8.b
            int r0 = r0 - r1
            int r1 = r8.e
            int r2 = r8.d
            int r3 = r1 - r2
            int r4 = r9.bottom
            r5 = 0
            int r6 = r9.top
            if (r4 > r1) goto L25
            int r7 = r2 - r6
            if (r7 <= 0) goto L17
            goto L19
        L17:
            int r5 = r6 - r2
        L19:
            int r1 = r1 - r4
            int r1 = java.lang.Math.min(r1, r3)
            int r5 = r5 + r1
            int r3 = r3 - r5
        L20:
            int r0 = r8.Code(r9, r0)
            goto L3f
        L25:
            if (r6 < r2) goto L3a
            int r6 = r6 - r2
            int r1 = java.lang.Math.min(r6, r3)
            int r2 = r9.bottom
            int r4 = r8.e
            int r6 = r2 - r4
            if (r6 <= 0) goto L35
            goto L37
        L35:
            int r5 = r4 - r2
        L37:
            int r1 = r1 + r5
            int r3 = r3 - r1
            goto L20
        L3a:
            if (r6 >= r2) goto L3f
            if (r4 <= r1) goto L3f
            goto L20
        L3f:
            int r0 = r0 * r3
            double r0 = (double) r0
            double r2 = r8.L
            double r0 = r0 / r2
            r8.f = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.jx.Code(android.graphics.Rect):void");
    }

    private void Code(Rect rect, String str) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.D);
        analysisEventReport.Z(this.D.getClass().getSimpleName() + BundleUtil.UNDERLINE_TAG + str);
        analysisEventReport.B(String.valueOf(this.D.getAlpha()));
        analysisEventReport.C(String.valueOf(rect.width()));
        analysisEventReport.S(String.valueOf(rect.height()));
        analysisEventReport.F(this.g);
        this.B.Code(this.I, analysisEventReport, this.Z);
    }

    @Override // com.huawei.hms.ads.jv
    public boolean Code() {
        View view = this.D;
        if (view == null || !jv.Code(view)) {
            return false;
        }
        this.L = this.D.getWidth() * this.D.getHeight();
        Rect rect = new Rect();
        this.D.getGlobalVisibleRect(rect);
        this.b = rect.left;
        this.c = rect.right;
        this.d = rect.top;
        this.e = rect.bottom;
        if (V(this.D) >= 0.5d) {
            Code(rect, "4");
            return true;
        }
        jv jvVar = this.C;
        if (jvVar != null) {
            return jvVar.Code();
        }
        return false;
    }
}
