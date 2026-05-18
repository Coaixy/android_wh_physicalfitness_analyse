package com.byazt.mxa;

import android.content.Context;
import android.net.Uri;
import com.byakv.z.TTEncryptUtils;
import com.byazt.oeb.t;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import java.util.UUID;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, DetailedCreativeType.VIDEO, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static JSONObject st(Context context, JSONObject jSONObject, boolean z) {
        byte[] bArr;
        JSONObject jSONObject2;
        byte[] bArr2 = new byte[0];
        try {
            bArr2 = jSONObject.toString().getBytes("UTF-8");
            String clientPackedBase64 = TTEncryptUtils.clientPackedBase64(bArr2, bArr2.length);
            if (com.byazt.ae.st.ix()) {
                com.byazt.ae.st.st("__kite", "请求体整体进行sword加密：加密内容：".concat(String.valueOf(jSONObject)));
                com.byazt.ae.st.l("__kite", "请求体整体进行sword加密：加密结果：".concat(String.valueOf(clientPackedBase64)));
            }
            bArr = clientPackedBase64.getBytes("UTF-8");
        } catch (Exception e) {
            com.byazt.ae.st.k("__kite", "error: " + e.getMessage());
            bArr = bArr2;
        }
        if (bArr == null) {
            com.byazt.ae.st.l("__kite", "data is null ");
            return new JSONObject();
        }
        try {
            jSONObject2 = st(context, Uri.parse("https://toblog.ctobsnssdk.com/service/2/device_sdk/kite/").buildUpon().appendQueryParameter("req_id", UUID.randomUUID().toString()).build().toString(), bArr, z);
        } catch (Exception e2) {
            com.byazt.ae.st.ix("__kiteerror " + e2.getMessage());
            jSONObject2 = null;
        }
        return jSONObject2 == null ? new JSONObject() : jSONObject2;
    }

    public static JSONObject st(Context context, String str, byte[] bArr, boolean z) {
        String str2;
        try {
        } catch (Exception e) {
            com.byazt.ae.st.k("__kite", "network error " + e.getMessage());
        }
        try {
            if (t.eb()) {
                try {
                    str2 = com.byazt.co.st.st(context, str, bArr, null, false, false);
                } catch (RuntimeException e2) {
                    com.byazt.ae.st.k("__kite", "error " + e2.getMessage());
                    str2 = com.byazt.co.st.st(context, str, bArr, "application/json; charset=utf-8", true, true);
                }
                return new JSONObject(str2);
            }
            try {
                str2 = com.byazt.co.st.st(context, str, bArr, "application/json; charset=utf-8", false, true);
            } catch (Exception e3) {
                com.byazt.ae.st.k("__kite", "error " + e3.getMessage());
            }
            return new JSONObject(str2);
            return new JSONObject(str2);
        } catch (Exception e4) {
            com.byazt.ae.st.k("__kite", "error: " + e4.getMessage());
            return new JSONObject();
        }
        com.byazt.ae.st.k("__kite", "network error " + e.getMessage());
        str2 = "";
    }
}
