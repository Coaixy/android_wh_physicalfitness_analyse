package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.efs.sdk.base.Constants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.g.s;
import com.tianmu.http.constant.HttpConstant;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class oc extends mm {

    /* renamed from: a, reason: collision with root package name */
    public JSONObject f3046a = null;
    public Context b = null;

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.f3046a;
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    stringBuffer.append(next + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(this.f3046a.get(next).toString(), s.b) + "&");
                }
            }
            stringBuffer.append("output=json");
            String f = mf.f(this.b);
            stringBuffer.append("&key=".concat(String.valueOf(f)));
            String a2 = mi.a();
            stringBuffer.append("&ts=".concat(String.valueOf(a2)));
            stringBuffer.append("&scode=" + mi.a(this.b, a2, "key=".concat(String.valueOf(f))));
            return stringBuffer.toString().getBytes(s.b);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
        hashMap.put("Accept-Encoding", Constants.CP_GZIP);
        hashMap.put("User-Agent", "AMAP SDK Android core 4.3.13");
        hashMap.put("X-INFO", mi.b(this.b));
        hashMap.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.13", "core"));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getSDKName() {
        return "core";
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return ml.a().b() ? "https://restsdk.amap.com/sdk/compliance/params" : "http://restsdk.amap.com/sdk/compliance/params";
    }
}
