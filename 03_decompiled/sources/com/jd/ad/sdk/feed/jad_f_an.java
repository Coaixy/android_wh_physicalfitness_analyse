package com.jd.ad.sdk.feed;

import com.jd.ad.sdk.bl.adinteraction.deeplink.OnUserCancelJdJumpCallback;
import com.jd.ad.sdk.feed.jad_f_bo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_f_an implements OnUserCancelJdJumpCallback {
    public final /* synthetic */ jad_f_bo jad_f_an;

    public jad_f_an(jad_f_bo jad_f_boVar) {
        this.jad_f_an = jad_f_boVar;
    }

    @Override // com.jd.ad.sdk.bl.adinteraction.deeplink.OnUserCancelJdJumpCallback
    public void callback(int i) {
        jad_f_bo.jad_f_an jad_f_anVar = this.jad_f_an.jad_f_kx;
        if (jad_f_anVar != null) {
            JADFeed.this.reportClickEvent(i);
        }
    }
}
