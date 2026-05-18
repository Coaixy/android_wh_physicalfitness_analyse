package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.igexin.push.g.s;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class kv extends jf<String, String> {
    private String g;

    public kv(Context context, String str) {
        super(context, str);
        this.g = str;
    }

    private static String b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String a2 = jw.a(jSONObject, "code");
            String a3 = jw.a(jSONObject, "message");
            if ("1".equals(a2)) {
                return jw.a(jSONObject, "transfer_url");
            }
            if ("0".equals(a2)) {
                throw new AMapException(AMapException.AMAP_SERVICE_UNKNOWN_ERROR, 0, a3);
            }
            if ("2".equals(a2)) {
                throw new AMapException(AMapException.AMAP_SHARE_FAILURE, 0, a3);
            }
            if ("3".equals(a2)) {
                throw new AMapException(AMapException.AMAP_SERVICE_INVALID_PARAMS, 0, a3);
            }
            if ("4".equals(a2)) {
                throw new AMapException("用户签名未通过", 0, a3);
            }
            if ("5".equals(a2)) {
                throw new AMapException(AMapException.AMAP_SHARE_LICENSE_IS_EXPIRED, 0, a3);
            }
            return null;
        } catch (JSONException e) {
            jo.a(e, "ShareUrlSearchHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.jf
    public final /* synthetic */ String a(String str) throws AMapException {
        return b(str);
    }

    @Override // com.amap.api.col.p0003nsl.jf
    public final String c() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.jf, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        byte[] bArr;
        StringBuilder sb = new StringBuilder();
        sb.append("channel=open_api&flag=1");
        sb.append("&address=" + URLEncoder.encode(this.g));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("open_api1");
        stringBuffer.append(this.g);
        stringBuffer.append("@8UbJH6N2szojnTHONAWzB6K7N1kaj7Y0iUMarxac");
        String b = mn.b(stringBuffer.toString());
        sb.append("&sign=");
        sb.append(b.toUpperCase(Locale.US));
        sb.append("&output=json");
        try {
            bArr = lf.a(sb.toString().getBytes(s.b), "Yaynpa84IKOfasFx".getBytes(s.b));
        } catch (UnsupportedEncodingException e) {
            jo.a(e, "ShareUrlSearchHandler", "getParams");
            bArr = null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("ent", "2");
        hashMap.put("in", mk.b(bArr));
        hashMap.put("keyt", "openapi");
        return hashMap;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return jn.g();
    }
}
