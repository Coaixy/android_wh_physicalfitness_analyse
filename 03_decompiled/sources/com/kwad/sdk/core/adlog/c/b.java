package com.kwad.sdk.core.adlog.c;

import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.utils.al;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final a aMh = new a();

    public final a Jd() {
        return this.aMh;
    }

    public final b az(long j) {
        this.aMh.zw = j;
        return this;
    }

    public final b b(a.C0779a c0779a) {
        this.aMh.Ql = c0779a;
        return this;
    }

    public final b dS(int i) {
        this.aMh.mO = i;
        return this;
    }

    public final b dT(int i) {
        this.aMh.aLu = i;
        return this;
    }

    public final b dU(int i) {
        this.aMh.aLv = i;
        return this;
    }

    public final b dV(int i) {
        this.aMh.downloadSource = i;
        return this;
    }

    public final b dW(int i) {
        this.aMh.aLN = i;
        return this;
    }

    public final b dX(int i) {
        this.aMh.aLQ = i;
        return this;
    }

    public final b dY(int i) {
        this.aMh.aLR = i;
        return this;
    }

    public final b dZ(int i) {
        this.aMh.aLF = i;
        return this;
    }

    public final b ea(String str) {
        this.aMh.Qk = str;
        return this;
    }

    public final b eb(String str) {
        this.aMh.aLO = str;
        return this;
    }

    public final b ec(String str) {
        this.aMh.aLP = str;
        return this;
    }

    public final b ed(String str) {
        this.aMh.aLZ = str;
        return this;
    }

    public final b ee(int i) {
        this.aMh.Qn = i;
        return this;
    }

    public final b ef(int i) {
        this.aMh.aMf = i;
        return this;
    }

    public final b eg(int i) {
        this.aMh.Qm = i;
        return this;
    }

    public final b eh(int i) {
        this.aMh.aLI = i;
        return this;
    }

    public final b f(al.a aVar) {
        this.aMh.mQ = aVar;
        return this;
    }

    public final b j(double d) {
        this.aMh.mR = d;
        return this;
    }

    public final b z(int i, int i2) {
        this.aMh.aLw = i + "," + i2;
        return this;
    }

    public final b b(AdTemplate adTemplate, String str, String str2, com.kwad.sdk.g.a<AdTrackLog> aVar) {
        a aVar2 = this.aMh;
        if (aVar2.Ql == null) {
            aVar2.Ql = new a.C0779a();
        }
        this.aMh.Ql.a(adTemplate, str, str2, aVar);
        return this;
    }

    public final b ea(int i) {
        this.aMh.aLX = i;
        return this;
    }

    public final b eb(int i) {
        this.aMh.aMb = i;
        return this;
    }

    public final b ec(int i) {
        this.aMh.dL(i);
        return this;
    }

    public final b ed(int i) {
        this.aMh.aMd = i;
        return this;
    }
}
