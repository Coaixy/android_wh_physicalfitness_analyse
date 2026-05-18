package com.huawei.hms.ads;

import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class gw {
    public static gx Code(AdContentData adContentData) {
        if (adContentData == null) {
            return new gv();
        }
        if (adContentData.t() != null || (adContentData.u() != null && "video/mp4".equals(adContentData.u().Code()))) {
            if (ha.C()) {
                return new ha();
            }
        } else if (gs.Code()) {
            return new gs();
        }
        return new gv();
    }
}
