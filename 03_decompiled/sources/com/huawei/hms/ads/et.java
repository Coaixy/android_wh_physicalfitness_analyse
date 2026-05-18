package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.jsb.inner.data.H5Ad;
import com.huawei.hms.ads.jsb.inner.data.JsbCallBackData;
import com.huawei.openalliance.ad.beans.metadata.ImpEX;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.FeedbackInfo;
import com.huawei.openalliance.ad.inter.listeners.e;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class et extends ag {

    public static class a implements com.huawei.openalliance.ad.inter.listeners.n {
        private int B;
        private String Code;
        private String I;
        private Context V;
        private RemoteCallResultCallback<String> Z;

        public a(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback, String str2, int i) {
            this.Code = str;
            this.V = context;
            this.Z = remoteCallResultCallback;
            this.I = str2;
            this.B = i;
        }

        private ArrayList<FeedbackInfo> Code(com.huawei.openalliance.ad.inter.data.g gVar) {
            if (!com.huawei.openalliance.ad.utils.ag.Code(gVar.t()) || com.huawei.openalliance.ad.utils.ag.Code(gVar.L()) || com.huawei.openalliance.ad.utils.ag.Code(gVar.a()) || gVar.L().size() != gVar.a().size()) {
                return null;
            }
            ArrayList<FeedbackInfo> arrayList = new ArrayList<>();
            for (int i = 0; i < gVar.L().size(); i++) {
                FeedbackInfo feedbackInfo = new FeedbackInfo();
                feedbackInfo.Code(gVar.L().get(i));
                feedbackInfo.Code(com.huawei.openalliance.ad.utils.bc.Code(gVar.a().get(i), -1L));
                feedbackInfo.Code(1);
                arrayList.add(feedbackInfo);
            }
            return arrayList;
        }

        private <T> void I(List<T> list) {
            if (!com.huawei.openalliance.ad.utils.ag.Code(list)) {
                ah.Code(this.Z, this.I, 1000, list, true);
            } else {
                fh.V("JsbReqNativeAd", " ads list is empty.");
                ah.Code(this.Z, this.I, 1005, null, true);
            }
        }

        private void V(List<com.huawei.openalliance.ad.inter.data.g> list) {
            ArrayList arrayList = new ArrayList();
            Code(list, arrayList);
            I(arrayList);
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.n
        public void Code(int i) {
            ah.Code(this.Z, this.I, by.Code(i), null, true);
        }

        private void Code(List<com.huawei.openalliance.ad.inter.data.g> list) {
            ArrayList arrayList = new ArrayList();
            Code(list, arrayList);
            I(arrayList);
        }

        private <T> void Code(List<com.huawei.openalliance.ad.inter.data.g> list, List<T> list2) {
            if (com.huawei.openalliance.ad.utils.ag.Code(list)) {
                return;
            }
            for (com.huawei.openalliance.ad.inter.data.g gVar : list) {
                if (gVar != null && gVar.q() != null) {
                    int i = this.B;
                    if (i == 3) {
                        AdContentData q = gVar.q();
                        q.L(q.aC());
                        if (!com.huawei.openalliance.ad.utils.ag.Code(Code(gVar))) {
                            q.L(Code(gVar));
                        }
                        q.a(q.aQ());
                        list2.add(gVar.q());
                    } else if (i == 2) {
                        list2.add(new H5Ad(gVar.q()));
                    }
                }
            }
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.n
        public void Code(Map<String, List<com.huawei.openalliance.ad.inter.data.g>> map) {
            if (com.huawei.openalliance.ad.utils.al.Code(map)) {
                fh.Code("JsbReqNativeAd", " ads map is empty.");
                ah.Code(this.Z, this.I, 1005, null, true);
                return;
            }
            List<com.huawei.openalliance.ad.inter.data.g> list = map.get(this.Code);
            int i = this.B;
            if (i == 2) {
                Code(list);
            } else {
                if (i != 3) {
                    return;
                }
                V(list);
            }
        }
    }

    public static class b implements e {
        private String Code;
        private RemoteCallResultCallback<String> V;

        public b(RemoteCallResultCallback<String> remoteCallResultCallback, String str) {
            this.V = remoteCallResultCallback;
            this.Code = str;
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.e
        public void Code(List<String> list) {
            ah.Code(this.V, this.Code, 1000, new JsbCallBackData(com.huawei.openalliance.ad.utils.ad.V(list), false, ai.Code));
        }
    }

    public et() {
        super(ak.V);
    }

    private List<Integer> Code(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                int optInt = jSONArray.optInt(i, -111111);
                if (optInt != -111111) {
                    arrayList.add(Integer.valueOf(optInt));
                }
            }
        }
        return arrayList;
    }

    private String D(String str) {
        HashMap hashMap = new HashMap();
        Map map = (Map) com.huawei.openalliance.ad.utils.ad.V(str, Map.class, new Class[0]);
        if (map != null && map.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null) {
                    arrayList.add(new ImpEX((String) entry.getKey(), com.huawei.openalliance.ad.utils.bc.S((String) entry.getValue())));
                }
            }
            if (arrayList.size() > 0) {
                hashMap.put("contentBundle", arrayList);
            }
        }
        if (hashMap.size() > 0) {
            return com.huawei.openalliance.ad.utils.ad.V(hashMap);
        }
        return null;
    }

    private List<String> V(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.ads.ag
    public void Code(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback) {
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("slotId");
        String optString2 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.W);
        JSONArray optJSONArray = jSONObject.optJSONArray(com.huawei.openalliance.ad.constant.ba.X);
        String optString3 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.aS);
        int optInt = jSONObject.optInt("sdkVer", 2);
        int optInt2 = jSONObject.optInt("adType", 3);
        int optInt3 = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.b, -111111);
        int optInt4 = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.c, -111111);
        int optInt5 = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.d, -111111);
        int optInt6 = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.e, 4);
        int optInt7 = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.g, -111111);
        int optInt8 = jSONObject.optInt("maxCount", 0);
        List<String> V = V(jSONObject.optJSONArray(com.huawei.openalliance.ad.constant.ba.f));
        boolean optBoolean = jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.aJ, true);
        boolean optBoolean2 = jSONObject.optBoolean("directCacheVideo", false);
        boolean optBoolean3 = jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.aK, false);
        RequestOptions Code = com.huawei.hms.ads.utils.c.Code(V(context, str));
        com.huawei.openalliance.ad.inter.n nVar = new com.huawei.openalliance.ad.inter.n(context, new String[]{optString}, optInt2, V);
        if (optInt7 != -111111) {
            nVar.Z(Integer.valueOf(optInt7));
        }
        if (optInt3 != -111111) {
            nVar.Code(Integer.valueOf(optInt3));
        }
        if (optInt4 != -111111) {
            nVar.V(Integer.valueOf(optInt4));
        }
        if (optInt5 != -111111) {
            nVar.I(Integer.valueOf(optInt5));
        }
        if (optInt8 > 0) {
            nVar.V(optInt8);
        }
        nVar.Code(Code);
        nVar.Code(D(optString2));
        nVar.Z(Z(optString2));
        nVar.Code(Code(optJSONArray));
        nVar.Code(optBoolean);
        nVar.V(optBoolean2);
        nVar.Code(new b(remoteCallResultCallback, this.Code));
        nVar.Code(new a(context, optString, remoteCallResultCallback, this.Code, optInt));
        nVar.B((Integer) 3);
        nVar.Code(I(str));
        nVar.Z(optBoolean3);
        nVar.C(optString3);
        nVar.Code(optInt6, false);
    }
}
