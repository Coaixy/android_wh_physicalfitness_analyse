package com.opos.mobad.template.e.b;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends a {
    public final int k;
    public final int l;
    public final boolean m;

    public g(com.opos.mobad.template.d.b bVar) {
        super(bVar);
        boolean z = true;
        try {
            String a2 = a(bVar, "EXT_PARAM_KEY_TILT_DEGREE");
            r1 = TextUtils.isEmpty(a2) ? 30 : Integer.parseInt(a2);
            String a3 = a(bVar, "EXT_PARAM_KEY_TILT_TIME");
            r2 = TextUtils.isEmpty(a3) ? 2000 : Integer.parseInt(a3);
            String a4 = a(bVar, "EXT_PARAM_KEY_TILT_TWOWAY");
            if (!TextUtils.isEmpty(a4)) {
                z = Boolean.parseBoolean(a4);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("TiltInteractiveInfo", "TiltInteractiveInfo", e);
        }
        this.l = Math.max(r1, a.g);
        this.k = Math.max(r2, a.h);
        this.m = z;
        com.opos.cmn.an.f.a.b("TiltInteractiveInfo", "tiltDegree: " + r1 + ",tiltTime: " + r2);
    }
}
