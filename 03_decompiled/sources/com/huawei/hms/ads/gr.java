package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.beans.metadata.Om;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class gr {
    private static final String Code = "AdSessionAgentFactory";

    public static hm Code(Context context, AdContentData adContentData, gl glVar, boolean z) {
        hg Code2;
        if (adContentData == null || context == null) {
            return new gu();
        }
        if (z && (glVar == null || glVar.getOpenMeasureView() == null)) {
            fh.V(Code, "MeasureView is null");
            return new gu();
        }
        if (!gq.Code()) {
            return new gu();
        }
        fh.Code(Code, "AdSessionAgent is avalible");
        gq gqVar = new gq();
        List<Om> aj = adContentData.aj();
        if (aj == null) {
            fh.V(Code, "Oms is null");
            return gqVar;
        }
        if (adContentData.t() != null || (adContentData.u() != null && "video/mp4".equals(adContentData.u().Code()))) {
            fh.V(Code, "Video adsession");
            hj hjVar = hj.VIDEO;
            ho hoVar = ho.VIEWABLE;
            hp hpVar = hp.NATIVE;
            Code2 = hg.Code(hjVar, hoVar, hpVar, hpVar, false);
        } else {
            Code2 = hg.Code(hj.NATIVE_DISPLAY, ho.VIEWABLE, hp.NATIVE, hp.NONE, false);
        }
        if (Code2 == null) {
            return gqVar;
        }
        fh.V(Code, "init adSessionAgent");
        gqVar.Code(context, aj, Code2);
        if (z) {
            gqVar.Code(glVar.getOpenMeasureView());
        }
        return gqVar;
    }
}
