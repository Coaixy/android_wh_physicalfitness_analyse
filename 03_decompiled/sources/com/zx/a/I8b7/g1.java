package com.zx.a.I8b7;

import android.text.TextUtils;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zx.sdk.api.ZXID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class g1 {
    public ZXID a(String str, String str2) {
        String str3 = null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        ZXID zxid = new ZXID();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND));
            JSONObject optJSONObject = jSONObject2.optJSONObject("aids").optJSONObject(str);
            zxid.setAids(optJSONObject == null ? "" : optJSONObject.toString());
            JSONArray optJSONArray = jSONObject2.optJSONArray("tags");
            if (optJSONArray != null) {
                str3 = optJSONArray.toString();
            }
            zxid.setTags(str3);
            String optString = jSONObject.optString(bm.al);
            zxid.setValue(optString);
            String[] split = optString.split("-");
            zxid.setVersion(split[0]);
            zxid.setExpiredTime(Long.parseLong(split[1]) * 1000);
            String optString2 = jSONObject2.optString("openid");
            if (!TextUtils.isEmpty(optString2) && !"OPENID_CLOSED".equals(optString2)) {
                zxid.setOpenid(optString2);
            }
            zxid.setOT(jSONObject2.optInt("ot"));
            JSONObject optJSONObject2 = jSONObject2.optJSONObject("taids");
            if (optJSONObject2 != null) {
                zxid.setTaid(optJSONObject2.optString(str, ""));
            }
        } catch (Exception e) {
            c3.a(e);
        }
        return zxid;
    }

    public abstract void a(String str);
}
