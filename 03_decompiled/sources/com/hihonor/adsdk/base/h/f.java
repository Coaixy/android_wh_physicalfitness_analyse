package com.hihonor.adsdk.base.h;

import android.content.Context;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.callback.i;
import com.hihonor.adsdk.base.net.m;
import com.hihonor.adsdk.base.net.request.BaseRequest;
import com.hihonor.adsdk.base.net.resp.InitResp;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class f implements e {
    private static final String hnadsa = "InitRepository";

    public static final class a {
        public static final f hnadsa = new f();

        private a() {
        }
    }

    public static f hnadsa() {
        return a.hnadsa;
    }

    @Override // com.hihonor.adsdk.base.h.e
    public void hnadsa(Context context, com.hihonor.adsdk.base.callback.e<InitResp> eVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "initAd#call initialize ad", new Object[0]);
        BaseRequest baseRequest = new BaseRequest();
        m.hnadsb().hnadsc().hnadsa(com.hihonor.adsdk.base.net.request.a.hnadsa(context, c.h2.hnadsa, baseRequest.getJsonCache()).hnadsb(), com.hihonor.adsdk.base.net.request.a.hnadsa(context, baseRequest)).hnadsa(new i(eVar));
    }
}
