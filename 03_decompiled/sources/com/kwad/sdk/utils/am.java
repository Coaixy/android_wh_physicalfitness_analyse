package com.kwad.sdk.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class am extends bo {
    private int boB;
    private int boC;
    private int boD;
    private int boE;

    public am(int i, int i2) {
        super(i, i2);
    }

    private int VA() {
        return this.boC;
    }

    private int VB() {
        return this.boD;
    }

    private int VC() {
        return this.boE;
    }

    private int Vz() {
        return this.boB;
    }

    public static am a(int i, int i2, int i3, int i4, int i5, int i6) {
        am amVar = new am(i, i2);
        amVar.fQ(0);
        amVar.fR(0);
        amVar.fO(i4);
        amVar.fP(0);
        return amVar;
    }

    private void fP(int i) {
        this.boC = i;
    }

    public final am c(Context context, float f) {
        am amVar = new am(com.kwad.sdk.c.a.a.a(context, this.mWidth * f), com.kwad.sdk.c.a.a.a(context, this.mHeight * f));
        amVar.boD = com.kwad.sdk.c.a.a.a(context, this.boD * f);
        amVar.boC = com.kwad.sdk.c.a.a.a(context, this.boC * f);
        amVar.boE = com.kwad.sdk.c.a.a.a(context, this.boE * f);
        amVar.boB = com.kwad.sdk.c.a.a.a(context, this.boB * f);
        return amVar;
    }

    public final void fO(int i) {
        this.boB = i;
    }

    public final void fQ(int i) {
        this.boD = i;
    }

    public final void fR(int i) {
        this.boE = i;
    }

    public static void a(View view, am amVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (amVar.getHeight() > 0) {
            layoutParams.height = amVar.getHeight();
        }
        if (amVar.getWidth() > 0) {
            layoutParams.width = amVar.getWidth();
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (amVar.VB() > 0) {
                marginLayoutParams.leftMargin = amVar.VB();
            }
            if (amVar.VA() > 0) {
                marginLayoutParams.bottomMargin = amVar.VA();
            }
            if (amVar.VC() > 0) {
                marginLayoutParams.rightMargin = amVar.VC();
            }
            if (amVar.Vz() > 0) {
                marginLayoutParams.topMargin = amVar.Vz();
            }
        }
        view.setLayoutParams(layoutParams);
    }
}
