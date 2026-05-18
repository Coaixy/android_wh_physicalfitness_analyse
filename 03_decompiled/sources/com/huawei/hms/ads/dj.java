package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.beans.inner.SourceParam;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.ImageInfo;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import com.huawei.openalliance.ad.utils.ac;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dj extends ga<com.huawei.openalliance.ad.augreality.views.a> implements dk<com.huawei.openalliance.ad.augreality.views.a> {
    private static final String V = "com.huawei.hms.ads.dj";
    private Context I;

    public dj(Context context, com.huawei.openalliance.ad.augreality.views.a aVar) {
        this.I = context;
        Code((dj) aVar);
    }

    private void V(ImageInfo imageInfo, com.huawei.openalliance.ad.utils.aq aqVar) {
        String str;
        String str2;
        if (imageInfo == null) {
            fh.I(V, "loadImage imageInfo is null");
            aqVar.Code();
            return;
        }
        SourceParam sourceParam = new SourceParam();
        sourceParam.I(imageInfo.Z());
        sourceParam.Code(com.hihonor.adsdk.common.video.g.a.hnadsb);
        sourceParam.V(imageInfo.I());
        sourceParam.V(imageInfo.S());
        sourceParam.I(true);
        AdContentData adContentData = this.Code;
        if (adContentData != null) {
            str = adContentData.a();
            str2 = this.Code.L();
        } else {
            str = null;
            str2 = null;
        }
        ac.Code(this.I, sourceParam, str, str2, aqVar);
    }

    @Override // com.huawei.hms.ads.dk
    public void Code(AdContentData adContentData) {
        if (adContentData == null) {
            return;
        }
        this.Code = adContentData;
    }

    private void V(String str) {
        if (this.Code == null) {
            return;
        }
        MaterialClickInfo materialClickInfo = new MaterialClickInfo();
        materialClickInfo.B((Integer) 1);
        jk.Code(this.I, this.Code, (String) null, 0, 0, str, 1, com.huawei.openalliance.ad.utils.b.Code(I()), materialClickInfo);
    }

    @Override // com.huawei.hms.ads.dk
    public void Code(ImageInfo imageInfo, com.huawei.openalliance.ad.utils.aq aqVar) {
        String str = V;
        fh.V(str, "checkArImageHashAndLoad " + imageInfo);
        if (imageInfo == null) {
            fh.I(str, "checkArImageHashAndLoad imageInfo is null");
        } else {
            V(imageInfo, aqVar);
        }
    }

    @Override // com.huawei.hms.ads.dk
    public boolean Code() {
        kr Code = ks.Code(this.I, this.Code, new HashMap(0));
        if (!Code.Code()) {
            return true;
        }
        V(Code.Z());
        return true;
    }

    @Override // com.huawei.hms.ads.dk
    public boolean V() {
        return false;
    }
}
