package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.beans.metadata.MetaData;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.d;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dr implements ds {
    private static long V;

    private Map<String, String> Code(AdContentData adContentData) {
        HashMap hashMap = new HashMap();
        if (adContentData != null && adContentData.S() != null) {
            MetaData S = adContentData.S();
            String b = S.b();
            String a2 = S.a();
            if (b != null && a2 != null) {
                hashMap.put("appId", b);
                hashMap.put(kk.V, a2);
            }
        }
        return hashMap;
    }

    private void Code(final Context context, final d dVar) {
        long Code = com.huawei.openalliance.ad.utils.z.Code();
        fh.V("DownloadChecker", "trigger action list lastTime:%s curTime:%s", Long.valueOf(V), Long.valueOf(Code));
        if (Code - V < 500) {
            fh.V("DownloadChecker", "trigger action list too frequently");
        } else {
            V = Code;
            com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dr.1
                @Override // java.lang.Runnable
                public void run() {
                    dr.this.Code(dVar, context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(d dVar, Context context) {
        if (dVar == null || context == null) {
            return;
        }
        if (dVar instanceof com.huawei.openalliance.ad.inter.data.l) {
            fh.V("DownloadChecker", "native trigger action list result:%s", Boolean.valueOf(((com.huawei.openalliance.ad.inter.data.l) dVar).B(context, null)));
        } else if (!(dVar instanceof com.huawei.openalliance.ad.inter.data.c)) {
            fh.V("DownloadChecker", "not baseAd no need trigger action list");
        } else {
            AdContentData q = dVar.q();
            fh.V("DownloadChecker", "trigger action list result:%s", Boolean.valueOf(ks.Code(context, q, Code(q)).Code()));
        }
    }

    @Override // com.huawei.hms.ads.ds
    public boolean Code(Context context, d dVar, boolean z) {
        if (context == null || dVar == null) {
            return false;
        }
        if (dVar instanceof com.huawei.openalliance.ad.inter.data.s) {
            return true;
        }
        int J = dVar.J();
        fh.Code("DownloadChecker", "api control flag:%s", Integer.valueOf(J));
        if (J == 0) {
            return true;
        }
        if (J != 1) {
            if (J != 2) {
                fh.I("DownloadChecker", "invalid apiDownloadFlag value!");
            }
            return false;
        }
        if (z) {
            Code(context, dVar);
        }
        return false;
    }
}
