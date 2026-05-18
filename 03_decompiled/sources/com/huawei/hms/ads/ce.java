package com.huawei.hms.ads;

import com.huawei.hms.ads.nativead.NativeAd;
import com.huawei.hms.ads.nativead.NativeAdConfiguration;
import com.huawei.openalliance.ad.inter.data.VideoInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ce {
    private NativeAd Code;
    private VideoInfo I;
    private VideoConfiguration V;

    public ce(NativeAd nativeAd) {
        NativeAdConfiguration at;
        this.Code = nativeAd;
        if (nativeAd instanceof cd) {
            cd cdVar = (cd) nativeAd;
            this.I = cdVar.Code().C();
            com.huawei.openalliance.ad.inter.data.l Code = cdVar.Code();
            if (!(Code instanceof com.huawei.openalliance.ad.inter.data.l) || (at = Code.at()) == null) {
                return;
            }
            this.V = at.getVideoConfiguration();
        }
    }

    public boolean Code() {
        return this.I != null;
    }

    public float I() {
        Float g;
        VideoInfo videoInfo = this.I;
        if (videoInfo == null || (g = videoInfo.g()) == null) {
            return 0.0f;
        }
        return g.floatValue();
    }

    public boolean V() {
        VideoInfo videoInfo = this.I;
        return videoInfo != null && "n".equals(videoInfo.a());
    }

    public boolean Z() {
        VideoConfiguration videoConfiguration = this.V;
        return videoConfiguration != null && videoConfiguration.isCustomizeOperateRequested();
    }
}
