package com.byazt.sp;

import com.byazt.hv.dm;

@com.byazt.od.st(st = {0, 1, 1330, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.kg.st {
    private com.byazt.kg.k eb() {
        String mi = com.byazt.pv.st.mi();
        mi.hashCode();
        switch (mi) {
            case "2g":
                return com.byazt.kg.k.TYPE_2G;
            case "3g":
                return com.byazt.kg.k.TYPE_3G;
            case "4g":
                return com.byazt.kg.k.TYPE_4G;
            case "5g":
                return com.byazt.kg.k.TYPE_5G;
            case "wifi":
                return com.byazt.kg.k.TYPE_WIFI;
            default:
                return com.byazt.kg.k.TYPE_UNKNOWN;
        }
    }

    @Override // com.byazt.kg.st
    public boolean ix() {
        return dm.iy().eb();
    }

    @Override // com.byazt.kg.st
    public com.byazt.kg.k k() {
        return eb();
    }

    @Override // com.byazt.kg.st
    public boolean l() {
        return super.l();
    }
}
