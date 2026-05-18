package com.geetest.core;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.district.DistrictSearchQuery;
import com.geetest.core.i6;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class o6 extends m6<i6> {
    public h6 d;
    public j6 e;

    public o6(Context context, String str) {
        super(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r1 != 2) goto L11;
     */
    @Override // com.geetest.core.m6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> a() {
        /*
            r4 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.geetest.core.h6 r1 = r4.d
            int r1 = r1.ordinal()
            java.lang.String r2 = "Content-Type"
            if (r1 == 0) goto L1c
            r3 = 1
            if (r1 == r3) goto L16
            r3 = 2
            if (r1 == r3) goto L1c
            goto L21
        L16:
            java.lang.String r1 = "application/x-www-form-urlencoded;charset=UTF-8"
            r0.put(r2, r1)
            goto L21
        L1c:
            java.lang.String r1 = "application/json"
            r0.put(r2, r1)
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.core.o6.a():java.util.Map");
    }

    @Override // com.geetest.core.m6
    public boolean b() {
        return this.d.ordinal() != 2;
    }

    @Override // com.geetest.core.m6
    public JSONObject c() throws Exception {
        JSONObject jSONObject = new JSONObject();
        int ordinal = this.d.ordinal();
        if (ordinal == 0) {
            jSONObject.put("version", this.e.i);
            jSONObject.put("timestamp", this.e.b);
            jSONObject.put("businessType", this.e.j);
            jSONObject.put("traceId", this.e.g);
            jSONObject.put(RemoteMessageConst.MSGID, this.e.h);
            jSONObject.put("sign", this.e.c);
            jSONObject.put("appId", this.e.f4341a);
        } else if (ordinal == 1 || ordinal == 2) {
            return null;
        }
        return jSONObject;
    }

    @Override // com.geetest.core.m6
    public String d() {
        if (this.d.ordinal() != 1) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("version", this.e.i);
        hashMap.put("clientType", "30100");
        hashMap.put(IjkMediaMeta.IJKM_KEY_FORMAT, this.e.d);
        hashMap.put("paramKey", this.e.e);
        hashMap.put("paramStr", this.e.f);
        hashMap.put("sign", this.e.c);
        hashMap.put("appId", this.e.f4341a);
        return c.a((Map<String, String>) hashMap).toString();
    }

    @Override // com.geetest.core.m6
    public void a(String str, s6<i6> s6Var) {
        if (TextUtils.isEmpty(str)) {
            s6Var.a("-1", "The response result is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            i6 i6Var = new i6();
            int ordinal = this.d.ordinal();
            if (ordinal == 0) {
                JSONObject optJSONObject = jSONObject.optJSONObject("header");
                JSONObject optJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
                if (optJSONObject != null && optJSONObject2 != null) {
                    String optString = optJSONObject2.optString("token");
                    if (TextUtils.isEmpty(optString)) {
                        s6Var.a("-40101", str);
                        return;
                    }
                    i6.a aVar = new i6.a();
                    aVar.f = optString;
                    aVar.c = optJSONObject.optString("appId");
                    aVar.d = optJSONObject.optString(RemoteMessageConst.MSGID);
                    aVar.e = optJSONObject.optString("timestamp");
                    aVar.f4323a = optJSONObject2.optString(ErrorCode.RESULT_CODE);
                    aVar.b = optJSONObject2.optString("resultDesc");
                    i6Var.f4322a = aVar;
                    s6Var.a(aVar.f4323a, (String) i6Var);
                    return;
                }
                s6Var.a("-40101", str);
                return;
            }
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return;
                }
                i6.c cVar = new i6.c();
                String optString2 = jSONObject.optString("code");
                cVar.b = optString2;
                if (TextUtils.isEmpty(optString2)) {
                    s6Var.a("-40201", str);
                }
                cVar.f4325a = jSONObject.optString(DistrictSearchQuery.KEYWORDS_PROVINCE);
                i6Var.c = cVar;
                s6Var.a("1", (String) i6Var);
                return;
            }
            String optString3 = jSONObject.optString("data");
            if (TextUtils.isEmpty(optString3)) {
                s6Var.a("-40301", str);
                return;
            }
            i6.b bVar = new i6.b();
            bVar.f4324a = jSONObject.optInt("result");
            bVar.c = jSONObject.optString("msg");
            bVar.b = optString3;
            if (TextUtils.isEmpty(optString3)) {
                s6Var.a("-40301", str);
            }
            i6Var.b = bVar;
            s6Var.a(String.valueOf(bVar.f4324a), (String) i6Var);
        } catch (JSONException unused) {
            s6Var.a("-1", str);
        }
    }
}
