package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.download.app.AppDownloadTask;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kn extends kr {
    private static final String Code = "OpenMiniPageAction";
    private int V;

    public kn(Context context, AdContentData adContentData) {
        super(context, adContentData);
        this.V = 2;
    }

    private AppDownloadTask Code(com.huawei.openalliance.ad.inter.data.AppInfo appInfo) {
        AppDownloadTask Code2 = com.huawei.openalliance.ad.download.app.g.I().Code(appInfo);
        if (Code2 != null) {
            AdContentData adContentData = this.Z;
            if (adContentData != null) {
                Code2.Z(adContentData.L());
                Code2.B(this.Z.w());
                Code2.C(this.Z.a());
                Code2.I(this.Z.D());
                Code2.b(this.Z.aE());
                Code2.C(this.Z.aF());
            }
        } else {
            Code2 = new AppDownloadTask.a().Code(appInfo).Code();
            if (Code2 != null) {
                Code2.Code(Integer.valueOf(this.V));
                Code2.Code(this.Z);
                AdContentData adContentData2 = this.Z;
                if (adContentData2 != null) {
                    Code2.B(adContentData2.w());
                    Code2.Z(this.Z.L());
                    Code2.C(this.Z.a());
                    Code2.I(this.Z.D());
                    Code2.b(this.Z.aE());
                    Code2.C(this.Z.aF());
                }
            }
        }
        return Code2;
    }

    @Override // com.huawei.hms.ads.kr
    public void V() {
        Code(com.huawei.openalliance.ad.constant.v.F);
    }

    public void Code(int i) {
        this.V = i;
    }

    @Override // com.huawei.hms.ads.kr
    public boolean Code() {
        String str;
        fh.V(Code, "handle OpenMiniPageAction");
        AdContentData adContentData = this.Z;
        if (adContentData == null || adContentData.y() == null) {
            str = "getAppInfo is null";
        } else {
            com.huawei.openalliance.ad.inter.data.AppInfo y = this.Z.y();
            if (y == null || !com.huawei.openalliance.ad.utils.h.Code(this.I, y.Code())) {
                AppDownloadTask Code2 = Code(y);
                if (Code2 != null) {
                    Code2.S(this.Z.at());
                    Code2.F(this.Z.au());
                    Code2.Code(Integer.valueOf(this.V));
                    Code2.D(this.Z.M());
                    Code2.I((Integer) 1);
                    Code(com.huawei.openalliance.ad.constant.v.F);
                    com.huawei.openalliance.ad.download.app.g.I().Code(Code2);
                    return true;
                }
                str = "downloadTask is null";
            } else {
                str = "app installed";
            }
        }
        fh.V(Code, str);
        return I();
    }
}
