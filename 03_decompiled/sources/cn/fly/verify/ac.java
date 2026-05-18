package cn.fly.verify;

import android.content.Context;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ac {
    public void a(Context context, String str, String str2, String str3, int i, String str4) {
        JSONObject jSONObject = new JSONObject();
        boolean z = (str2 == null || str3 == null) ? false : true;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Constants.PARAM_PLATFORM, 1);
            jSONObject2.put("model", cn.fly.verify.util.a.j());
            jSONObject2.put("device_id", ae.a(context));
            jSONObject2.put("pkcr", af.a("pkresult", (String) null));
            jSONObject2.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, z ? "0" : "-1");
            jSONObject2.put("init_count", ab.a());
            if (z) {
                jSONObject2.put("token", str3);
                jSONObject2.put("operator_type", "CM");
                jSONObject2.put("mobile", str2);
            } else {
                jSONObject2.put("operator_type", "CM");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(ErrorCode.RESULT_CODE, i);
                jSONObject3.put("msg", str4);
                jSONObject2.put("msg", jSONObject3.toString());
            }
            e.a().a("JsCmcc logbody: " + jSONObject2.toString());
            jSONObject.put("info", ae.a(jSONObject2.toString(), ae.b(context), ae.b().getBytes(), true));
        } catch (Throwable th) {
            e.a().a(th);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sdkVersion", "1.0.4");
        hashMap.put("key", str);
        hashMap.put("type", "1");
        hashMap.put("encrypt", "2");
        e.a().a("JsCmcc logJson: " + jSONObject.toString());
        try {
            String a2 = new ad().a(null, "https://api.ccidcall.cn/log/sdk/login/report", hashMap, jSONObject.toString());
            e.a().a("JsCmcc logresponse: " + a2);
        } catch (Throwable th2) {
            e.a().a(th2);
        }
    }
}
