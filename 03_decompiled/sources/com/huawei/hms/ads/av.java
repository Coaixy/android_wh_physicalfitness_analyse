package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.inter.listeners.IAppDownloadManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class av extends ah {
    private static final String Z = "CmdBaseDownload";

    public av(String str) {
        super(str);
    }

    public IAppDownloadManager V(Context context, String str) {
        IAppDownloadManager Code = com.huawei.hms.ads.jsb.a.Code(context).Code();
        Code.Code(B(str));
        if (com.huawei.openalliance.ad.utils.z.B(context)) {
            Code.Code(true);
        }
        return Code;
    }
}
