package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.download.app.AppDownloadTask;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kq extends kr {
    private static final String Code = "SpecifiedAgdDownloadAction";
    private int S;
    private int V;

    public kq(Context context, AdContentData adContentData) {
        super(context, adContentData);
        this.V = 2;
        this.S = 1;
    }

    private AppDownloadTask Code(com.huawei.openalliance.ad.inter.data.AppInfo appInfo) {
        AdContentData adContentData;
        AppDownloadTask Code2 = com.huawei.openalliance.ad.download.app.g.I().Code(appInfo);
        if (Code2 == null && (Code2 = new AppDownloadTask.a().Code(appInfo).Code()) != null) {
            Code2.Code(Integer.valueOf(this.V));
            Code2.I(Integer.valueOf(this.S));
            Code2.Code(this.Z);
        }
        if (Code2 != null && (adContentData = this.Z) != null) {
            Code2.B(adContentData.w());
            Code2.Z(this.Z.L());
            Code2.C(this.Z.a());
            Code2.I(this.Z.D());
            Code2.b(this.Z.aE());
            Code2.C(this.Z.aF());
        }
        return Code2;
    }

    @Override // com.huawei.hms.ads.kr
    public void V() {
        Code(com.huawei.openalliance.ad.constant.v.Code);
    }

    public void Code(int i) {
        this.V = i;
    }

    public void V(int i) {
        this.S = i;
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        fh.V(Code, "handle SpecifiedAgdDownloadAction");
        AdContentData adContentData = this.Z;
        if (adContentData == null || adContentData.y() == null) {
            fh.V(Code, "getAppInfo is null");
            return I();
        }
        com.huawei.openalliance.ad.inter.data.AppInfo y = this.Z.y();
        if (y != null && com.huawei.openalliance.ad.utils.h.Code(this.I, y.Code())) {
            fh.V(Code, "app installed");
            return I();
        }
        AppDownloadTask Code2 = Code(y);
        if (Code2 == null) {
            fh.V(Code, "downloadTask is null");
            return I();
        }
        Code2.Code(Integer.valueOf(this.V));
        Code(com.huawei.openalliance.ad.constant.v.Code);
        com.huawei.openalliance.ad.download.app.g.I().Code(Code2);
        return true;
    }
}
