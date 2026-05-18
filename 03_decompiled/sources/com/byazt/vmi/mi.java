package com.byazt.vmi;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import com.hihonor.adsdk.base.g.j.e.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    public static final SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public mi(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    private static JSONObject ix(Context context, k kVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("event", kVar.st);
            jSONObject2.putOpt("params", jSONObject);
            jSONObject2.putOpt("nt", Integer.valueOf(x.eb()));
            jSONObject2.putOpt("datetime", k.format(new Date()));
        } catch (Exception e) {
            try {
                JSONObject optJSONObject = jSONObject2.optJSONObject("params");
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("event_extra");
                    if (!TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject3 = new JSONObject(optString);
                        jSONObject3.putOpt("v3_err_msg", e.toString());
                        optJSONObject.putOpt("event_extra", jSONObject3.toString());
                    }
                }
                if (kVar != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.putOpt("v3_eventId", kVar.i.get(a.v));
                    jSONObject4.putOpt("v3_err_msg", e.toString());
                    qj.st(jSONObject4);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    public static mi st(Context context, k kVar, JSONObject jSONObject) {
        return new mi(UUID.randomUUID().toString(), ix(context, kVar, jSONObject));
    }

    @Override // com.byazt.vmi.st
    public String toString() {
        return "AdEventV3{localId='" + this.st + "', event=" + this.ix + '}';
    }
}
