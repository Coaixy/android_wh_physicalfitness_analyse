package com.cmic.data.sdk.log;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.cmic.data.sdk.log.c;
import com.cmic.data.sdk.log.v;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.igexin.sdk.PushConsts;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {

    public class a extends v.a {
        final /* synthetic */ Context b;
        final /* synthetic */ Bundle c;
        final /* synthetic */ Context d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Bundle bundle, Context context2, Bundle bundle2, Context context3) {
            super(context, bundle);
            this.b = context2;
            this.c = bundle2;
            this.d = context3;
        }

        @Override // com.cmic.data.sdk.log.v.a
        public void a() {
            Boolean bool = Boolean.FALSE;
            if (m.a(this.b, "android.permission.READ_PHONE_STATE")) {
                bool = Boolean.TRUE;
            }
            o.b("TYRZDataAgent_SysLog", "有READ_PHONE_STATE权限？" + bool);
            JSONObject jSONObject = new JSONObject();
            this.c.putString("startTime", l.c());
            try {
                jSONObject.put(PushConsts.KEY_SERVICE_PIT, l.g());
                jSONObject.put("protocolVersion", "1.0");
                String c = l.c();
                String str = (String) TYRZDataAgent.c.a("mm_aid", "");
                jSONObject.put("sign", j.a(k.a() + "1.0nm_cmcc_tracking_android_1.0.1" + c + str));
                jSONObject.put("sdkVersion", "nm_cmcc_tracking_android_1.0.1");
                jSONObject.put("tid", TYRZDataAgent.c.a("mm_tid", ""));
                jSONObject.put("aid", str);
                jSONObject.put("appId", k.a());
                jSONObject.put("appName", l.a(this.b));
                jSONObject.put(AttributionReporter.APP_VERSION, l.f(this.b));
                jSONObject.put(RemoteMessageConst.SEND_TIME, c);
                jSONObject.put("deviceDetail", l.d());
                jSONObject.put("brand", l.f());
                jSONObject.put("system", l.h());
                jSONObject.put("screenWidth", l.d(this.b));
                jSONObject.put("screenHeight", l.c(this.b));
                jSONObject.put("screenDensity", l.b(this.b));
                jSONObject.put(CommonConstant.KEY_COUNTRY_CODE, l.b());
                jSONObject.put("languageCode", l.e());
                jSONObject.put("operatorType", l.e(this.d));
                jSONObject.put("networkType", p.b(this.b));
                jSONObject.put("networkClass", p.c(this.b));
                jSONObject.put("appsign", j.b(l.a(this.b, this.b.getPackageName())));
                if (b.a(this.d)) {
                    t.a(this.d, jSONObject.toString(), this.c);
                }
            } catch (Exception e) {
                e.printStackTrace();
                v.a(r.b(this.d, "200025", this.c, e));
            }
        }
    }

    public static synchronized v.a a(Context context) {
        a aVar;
        synchronized (t.class) {
            Context applicationContext = context.getApplicationContext();
            Bundle bundle = new Bundle();
            aVar = new a(context, bundle, applicationContext, bundle, context);
        }
        return aVar;
    }

    public static void a(Context context, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = "";
        String str3 = (String) TYRZDataAgent.c.a("postsyslogURL", "");
        if (TextUtils.isEmpty(str3)) {
            str3 = e.a() + "appsdk/postsyslog";
        }
        String i = l.i();
        try {
            str2 = new JSONObject(f.a(str3, i, str)).optString(ErrorCode.RESULT_CODE);
        } catch (JSONException e) {
            o.a("TYRZDataAgent_SysLog", e);
        }
        if (!"1".equals(str2)) {
            c.c().a(new c.b(str3, i, str));
        }
        bundle.putString("traceId", i);
        bundle.putString("requestType", "AndroidDataReturnInitialization");
        v.a(r.b(context, str2, bundle, null));
    }
}
