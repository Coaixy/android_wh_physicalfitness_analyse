package com.hihonor.adsdk.base.g.j.d.k1;

import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.bean.VideoReportBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f extends h {
    public f(BaseAd baseAd, VideoReportBean videoReportBean, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str, aVar);
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsm, baseAd.getSequence() + "");
        this.hnadsd.put("msg", com.hihonor.adsdk.base.j.g.hnadsa(videoReportBean));
        this.hnadsd.put("type", String.valueOf(6));
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.D, String.valueOf(videoReportBean.getPlayerSource()));
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.F, String.valueOf(videoReportBean.getPrepareTime()));
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.G, String.valueOf(videoReportBean.getTotalStartTime()));
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.t;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsb() {
        return 0;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsc() {
        return 1;
    }
}
