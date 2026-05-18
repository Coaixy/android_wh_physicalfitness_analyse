package com.opos.mobad.template.e.b;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends a {
    public final int k;

    public f(com.opos.mobad.template.d.b bVar) {
        super(bVar);
        int i = 3;
        try {
            String a2 = a(bVar, "EXT_PARAM_KEY_SLIDE_LAYER_DISTANCE");
            if (!TextUtils.isEmpty(a2)) {
                i = Integer.parseInt(a2);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("SlideLayerInteractiveInfo", "SlideLayerInteractiveInfo", e);
        }
        this.k = Math.max(i, a.d);
        com.opos.cmn.an.f.a.b("SlideLayerInteractiveInfo", "slideLayerDistance: " + i);
    }
}
