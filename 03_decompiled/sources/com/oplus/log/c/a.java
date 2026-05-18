package com.oplus.log.c;

import android.os.Process;
import com.igexin.sdk.PushConsts;
import com.oplus.log.d.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public final String a(String str, String str2, byte b) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("m", str2);
            jSONObject.put("t", str);
            jSONObject.put("l", (int) b);
            jSONObject.put("p", b.e(b.a()));
            jSONObject.put(PushConsts.KEY_SERVICE_PIT, Process.myPid());
            return jSONObject.toString();
        } catch (JSONException e) {
            if (com.oplus.log.b.c()) {
                e.printStackTrace();
            }
            return "format exception:" + e.toString();
        }
    }
}
