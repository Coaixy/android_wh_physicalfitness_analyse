package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.hms.ads.common.inter.LoaderCommonInter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class eh implements LoaderCommonInter {
    private static final String Code = "LoaderCommonHandler";
    private static eh V;
    private static final byte[] Z = new byte[0];
    private Context I;

    private eh(Context context) {
        this.I = context;
    }

    public static eh Code(Context context) {
        return V(context);
    }

    private static eh V(Context context) {
        eh ehVar;
        synchronized (Z) {
            try {
                if (V == null) {
                    V = new eh(context);
                }
                ehVar = V;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ehVar;
    }

    @Override // com.huawei.hms.ads.common.inter.LoaderCommonInter
    public boolean isTrustApp(String str, String str2) {
        return com.huawei.openalliance.ad.constant.dh.Code(this.I, str, str2);
    }

    @Override // com.huawei.hms.ads.common.inter.LoaderCommonInter
    public void saveReportPoint(int i, Integer num, Integer num2) {
        if (fh.Code()) {
            fh.Code(Code, "saveReportPoint");
        }
        dd.Code(this.I, i, num, num2);
    }
}
