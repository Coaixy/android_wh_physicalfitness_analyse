package com.huawei.openalliance.ad.jsb;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.ah;
import com.huawei.hms.ads.aj;
import com.huawei.hms.ads.annotation.AllApi;
import com.huawei.hms.ads.er;
import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import com.huawei.openalliance.ad.utils.i;

@AllApi
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class JsbPlacementProxy extends ah {
    @AllApi
    public JsbPlacementProxy() {
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    @AllApi
    public void execute(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback) {
        String V = aj.V(str);
        if (context != null && !TextUtils.isEmpty(str)) {
            i.Code(new aj.a(context, er.Code().Code(V), V, str, remoteCallResultCallback));
        } else {
            fh.Z("JsbPlacementProxy", "param is invalid, please check it!");
            ah.Code(remoteCallResultCallback, V, -1, null, true);
        }
    }
}
