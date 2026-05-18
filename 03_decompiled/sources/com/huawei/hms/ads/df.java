package com.huawei.hms.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class df {
    private static final String Code = "EngineAnalysisUtil";
    private Context V;

    public df(Context context) {
        this.V = context;
    }

    public void Code(Bundle bundle, AdContentData adContentData) {
        String str;
        if (bundle == null || adContentData == null) {
            str = "param or ad is null";
        } else {
            el elVar = new el(bundle);
            String w = elVar.w(br.f.K);
            if (TextUtils.isEmpty(w)) {
                str = "analysisType is null";
            } else {
                String w2 = elVar.w(br.f.T);
                boolean Code2 = elVar.Code(br.f.W, false);
                boolean Code3 = elVar.Code(br.f.Y, false);
                if (!TextUtils.isEmpty(w2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(w2);
                        jSONObject.put(br.f.K, w);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(br.f.T, jSONObject.toString());
                        jSONObject2.put(br.f.X, Code2);
                        jSONObject2.put(br.f.aa, Code3);
                        jSONObject2.put("content_id", adContentData.a());
                        jSONObject2.put("slotid", adContentData.L());
                        if (adContentData.aF() == 3) {
                            jSONObject2.put("templateId", adContentData.aE());
                        } else {
                            jSONObject2.put("templateId", adContentData.E());
                        }
                        jSONObject2.put("apiVer", adContentData.aF());
                        jSONObject2.put("unique_id", adContentData.aa());
                        fh.V(Code, "start report analysis, analysisType: %s, uniqueId: %s", w, adContentData.aa());
                        dd.Code(this.V, jSONObject2.toString());
                        return;
                    } catch (JSONException unused) {
                        fh.V(Code, "onAnalysis json error, type: %s", w);
                        return;
                    }
                }
                str = "analysisInfo is empty";
            }
        }
        fh.V(Code, str);
    }
}
