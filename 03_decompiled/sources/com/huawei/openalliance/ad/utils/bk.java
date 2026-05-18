package com.huawei.openalliance.ad.utils;

import android.content.Context;
import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class bk {
    private static final String Code = "HUAApi";
    private static final String V = "handleUriAction";

    public static <T> T Code(final Context context, final AdContentData adContentData, final int i, final Class<T> cls) {
        if (adContentData != null) {
            return (T) be.Code(new Callable<T>() { // from class: com.huawei.openalliance.ad.utils.bk.1
                @Override // java.util.concurrent.Callable
                public T call() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("content_id", AdContentData.this.a());
                        jSONObject.put("templateId", AdContentData.this.aE());
                        jSONObject.put("slotid", AdContentData.this.L());
                        jSONObject.put("apiVer", AdContentData.this.aF());
                        jSONObject.put(com.huawei.openalliance.ad.constant.bf.U, i);
                        jSONObject.put(com.huawei.openalliance.ad.constant.bf.aa, bk.V(AdContentData.this));
                        fh.V(bk.Code, "call:handleUriAction, uniqueId: %s", AdContentData.this.aa());
                        jSONObject.put("unique_id", AdContentData.this.aa());
                        return com.huawei.openalliance.ad.ipc.b.Code(context).Code(bk.V, jSONObject.toString(), cls).getData();
                    } catch (Throwable unused) {
                        fh.I(bk.Code, "handle harmony service enter action fail");
                        return null;
                    }
                }
            }, null);
        }
        fh.V(Code, "contentRecord is null");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject V(AdContentData adContentData) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(com.huawei.openalliance.ad.constant.bf.ab, adContentData.D());
            jSONObject.put(com.huawei.openalliance.ad.constant.bf.Q, adContentData.au());
            jSONObject.put(com.huawei.openalliance.ad.constant.bf.P, adContentData.at());
        } catch (Throwable th) {
            fh.I(Code, "getParamContent ex:%s", th.getClass().getSimpleName());
        }
        return jSONObject;
    }
}
