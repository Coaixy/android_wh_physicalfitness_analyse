package com.huawei.openalliance.ad.utils;

import android.content.Context;
import com.huawei.hms.ads.dd;
import com.huawei.hms.ads.kw;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class av {
    public static void Code(final Context context, final kw kwVar, final String str) {
        if (kwVar == null) {
            return;
        }
        i.Code(new Runnable() { // from class: com.huawei.openalliance.ad.utils.av.1
            @Override // java.lang.Runnable
            public void run() {
                dd.Code(context, kwVar, str);
            }
        });
    }
}
