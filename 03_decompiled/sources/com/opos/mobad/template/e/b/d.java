package com.opos.mobad.template.e.b;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends a {
    public final int k;
    public final int l;
    public final int m;

    public d(com.opos.mobad.template.d.b bVar) {
        super(bVar);
        int i = com.xiaomi.onetrack.g.b.b;
        int i2 = 116;
        try {
            String a2 = a(bVar, "EXT_PARAM_KEY_SHAKE_UP_SLIDE_SENSOR_TIME");
            r1 = TextUtils.isEmpty(a2) ? 3000 : Integer.parseInt(a2);
            String a3 = a(bVar, "EXT_PARAM_KEY_SHAKE_UP_SLIDE_SENSOR_DIFF");
            i = TextUtils.isEmpty(a3) ? i : Integer.parseInt(a3);
            String a4 = a(bVar, "EXT_PARAM_KEY_SHAKE_UP_SLIDE_DISTANCE");
            if (!TextUtils.isEmpty(a4)) {
                i2 = Integer.parseInt(a4);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ShakeAndUpSlideInteractiveInfo", "ShakeAndUpSlideInteractiveInfo", e);
        }
        this.k = Math.max(r1, a.e);
        this.l = Math.max(i, a.f);
        this.m = Math.max(i2, a.c);
        com.opos.cmn.an.f.a.b("ShakeAndUpSlideInteractiveInfo", "shakeAndUpSlideSensorTime: " + r1 + ",shakeAndUpSlideSensorDiff: " + i + ",shakeAndUpSlideDistance: " + i2);
    }
}
