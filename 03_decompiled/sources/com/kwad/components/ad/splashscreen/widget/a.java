package com.kwad.components.ad.splashscreen.widget;

import android.content.Context;
import com.kwad.sdk.utils.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private float Jz;
    private int KM;
    private int KN;
    private int KO;
    private int KP;
    private int KQ;
    private int KR;
    private Context mContext;

    private a(Context context) {
        this.KM = 24;
        this.KN = 12;
        this.KO = 16;
        this.KP = 12;
        this.KQ = 6;
        this.KR = 4;
        this.Jz = 1.0f;
        this.mContext = context;
    }

    public static a ai(Context context) {
        return new a(context);
    }

    public static a aj(Context context) {
        return new a(context, 17, 10, 12, 8, 4, 3);
    }

    public final void d(float f) {
        this.Jz = f;
    }

    public final int nF() {
        return (int) (((this.KM - this.KO) / 2) * this.Jz);
    }

    public final int nG() {
        return (int) (this.KP * this.Jz);
    }

    public final am nH() {
        int a2 = (int) (com.kwad.sdk.c.a.a.a(this.mContext, this.KQ) * this.Jz);
        int a3 = (int) (com.kwad.sdk.c.a.a.a(this.mContext, this.KR) * this.Jz);
        am amVar = new am(0, 0);
        amVar.fQ(a2);
        amVar.fR(a3);
        return amVar;
    }

    public final int nI() {
        return (int) (com.kwad.sdk.c.a.a.b(this.mContext, this.KN) * this.Jz);
    }

    public final float nJ() {
        return (com.kwad.sdk.c.a.a.a(this.mContext, this.KM) * this.Jz) / 2.0f;
    }

    public final am nK() {
        int a2 = (int) (com.kwad.sdk.c.a.a.a(this.mContext, this.KO) * this.Jz);
        return new am(a2, a2);
    }

    public final am ni() {
        return new am(0, (int) (com.kwad.sdk.c.a.a.a(this.mContext, this.KM) * this.Jz));
    }

    private a(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        this.Jz = 1.0f;
        this.mContext = context;
        this.KM = 17;
        this.KN = 10;
        this.KO = 12;
        this.KP = 8;
        this.KQ = 4;
        this.KR = 3;
    }
}
