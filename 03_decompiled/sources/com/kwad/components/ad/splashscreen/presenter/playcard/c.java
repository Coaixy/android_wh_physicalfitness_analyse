package com.kwad.components.ad.splashscreen.presenter.playcard;

import android.content.Context;
import com.kwad.sdk.utils.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private am JJ;
    private am JK;
    private am JL;
    private am JM;
    private am JN;
    private am JO;
    private float Jz = 1.0f;
    private int JP = 34;
    private int JQ = 19;
    private int JR = 8;
    private int JS = 12;

    public static c c(float f) {
        c cVar = new c();
        cVar.JJ = am.a(174, 0, 0, 0, 0, 0);
        cVar.JK = am.a(33, 33, 0, 0, 0, 0);
        cVar.JL = am.a(0, 26, 0, 11, 0, 0);
        cVar.JM = am.a(174, 171, 0, 6, 0, 0);
        cVar.JN = am.a(0, 0, 0, 6, 0, 0);
        cVar.JO = am.a(0, 0, 0, 7, 0, 0);
        cVar.JP = 21;
        cVar.JQ = 12;
        cVar.JR = 6;
        cVar.Jz = f;
        cVar.JS = 8;
        return cVar;
    }

    public static c nt() {
        c cVar = new c();
        cVar.JJ = am.a(278, 0, 0, 0, 0, 0);
        cVar.JK = am.a(53, 53, 0, 0, 0, 0);
        cVar.JL = am.a(0, 43, 0, 11, 0, 0);
        cVar.JM = am.a(278, 274, 0, 8, 0, 0);
        cVar.JN = am.a(0, 0, 0, 8, 0, 0);
        cVar.JO = am.a(0, 0, 0, 10, 0, 0);
        return cVar;
    }

    public final am W(Context context) {
        return this.JJ.c(context, this.Jz);
    }

    public final am X(Context context) {
        return this.JK.c(context, this.Jz);
    }

    public final am Y(Context context) {
        return this.JL.c(context, this.Jz);
    }

    public final am Z(Context context) {
        return this.JM.c(context, this.Jz);
    }

    public final am aa(Context context) {
        return this.JN.c(context, this.Jz);
    }

    public final am ab(Context context) {
        return this.JO.c(context, this.Jz);
    }

    public final int ac(Context context) {
        return (int) (com.kwad.sdk.c.a.a.b(context, this.JP) * this.Jz);
    }

    public final int ad(Context context) {
        return (int) (com.kwad.sdk.c.a.a.b(context, this.JQ) * this.Jz);
    }

    public final int ae(Context context) {
        return (int) (com.kwad.sdk.c.a.a.b(context, this.JR) * this.Jz);
    }

    public final int nu() {
        return this.JS;
    }
}
