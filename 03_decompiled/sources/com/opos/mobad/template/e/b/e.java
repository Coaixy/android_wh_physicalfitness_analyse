package com.opos.mobad.template.e.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends a {
    public final int k;
    public final int l;

    public e(com.opos.mobad.template.d.b bVar) {
        super(bVar);
        if (bVar == null) {
            this.k = -1;
            this.l = -1;
            return;
        }
        int max = Math.max(bVar.D, a.e);
        this.k = max;
        int max2 = Math.max(bVar.E, a.f);
        this.l = max2;
        com.opos.cmn.an.f.a.b("ShakeInteractiveInfo", "shakeTime: " + max + ",shakeDiff: " + max2);
    }
}
