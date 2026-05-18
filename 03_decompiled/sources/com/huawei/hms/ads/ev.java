package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.hms.ads.jsb.inner.data.H5Ad;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ev extends ag {

    public static class a implements com.huawei.openalliance.ad.inter.listeners.q {
        private String Code;
        private String I;
        private Context V;
        private RemoteCallResultCallback<String> Z;

        public a(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback, String str2) {
            this.Code = str;
            this.V = context;
            this.Z = remoteCallResultCallback;
            this.I = str2;
        }

        private List<H5Ad> Code(List<com.huawei.openalliance.ad.inter.data.i> list) {
            ArrayList arrayList = new ArrayList(4);
            if (list != null && list.size() > 0) {
                for (com.huawei.openalliance.ad.inter.data.i iVar : list) {
                    if (iVar != null) {
                        arrayList.add(new H5Ad(iVar.q()));
                    }
                }
            }
            return arrayList;
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.q
        public void Code(int i) {
            ah.Code(this.Z, this.I, by.Code(i), null, true);
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.q
        public void Code(Map<String, List<com.huawei.openalliance.ad.inter.data.i>> map) {
            if (map != null && map.size() > 0) {
                List<H5Ad> Code = Code(map.get(this.Code));
                if (Code.size() > 0) {
                    ah.Code(this.Z, this.I, 1000, com.huawei.openalliance.ad.utils.ad.V(Code), true);
                    return;
                }
            }
            fh.V("JsbReqRewardAd", " ads map is empty.");
            ah.Code(this.Z, this.I, 1005, null, true);
        }
    }

    public ev() {
        super(ak.I);
    }

    @Override // com.huawei.hms.ads.ag
    public void Code(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback) {
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("slotId");
        String optString2 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.W);
        int optInt = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.e, 4);
        RequestOptions V = V(context, str);
        com.huawei.openalliance.ad.inter.r rVar = new com.huawei.openalliance.ad.inter.r(context, new String[]{optString});
        rVar.Code(V);
        rVar.Code((Integer) 3);
        rVar.Code(Z(optString2));
        rVar.Code(I(str));
        rVar.Code(new a(context, optString, remoteCallResultCallback, this.Code));
        rVar.Code(optInt, false);
    }
}
