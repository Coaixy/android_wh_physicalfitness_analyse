package com.cmic.data.sdk.log;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.cmic.data.sdk.log.TYRZDataAgent;
import com.cmic.data.sdk.log.c;
import com.cmic.data.sdk.log.v;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.igexin.sdk.PushConsts;
import com.tencent.open.SocialConstants;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {

    public class a extends v.a {
        final /* synthetic */ String b;
        final /* synthetic */ Bundle c;
        final /* synthetic */ HashMap d;
        final /* synthetic */ Context e;
        final /* synthetic */ TYRZDataAgent.OnCallback f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Bundle bundle, String str, Bundle bundle2, HashMap hashMap, Context context2, TYRZDataAgent.OnCallback onCallback) {
            super(context, bundle);
            this.b = str;
            this.c = bundle2;
            this.d = hashMap;
            this.e = context2;
            this.f = onCallback;
        }

        @Override // com.cmic.data.sdk.log.v.a
        public void a() {
            synchronized (this) {
                try {
                    if (!TextUtils.isEmpty(this.b)) {
                        this.c.putString("startTime", l.c());
                        this.c.putString("requestType", "AndroidCollectCustomEvents");
                        this.c.putString("event_name", this.b);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("TID", TYRZDataAgent.c.a("mm_tid", ""));
                            jSONObject.put(PushConsts.KEY_SERVICE_PIT, l.g());
                            jSONObject.put("sdkVersion", "nm_cmcc_tracking_android_1.0.1");
                            jSONObject.put("appId", k.a());
                            String c = l.c();
                            jSONObject.put(RemoteMessageConst.SEND_TIME, c);
                            jSONObject.put("protocolVersion", "1.0");
                            String str = (String) TYRZDataAgent.c.a("mm_aid", "");
                            jSONObject.put("aid", str);
                            jSONObject.put("eventName", this.b);
                            HashMap hashMap = this.d;
                            if (hashMap != null && hashMap.size() > 0) {
                                String a2 = g.a(this.d);
                                jSONObject.put("data", a2);
                                this.c.putString("label", a2);
                            }
                            jSONObject.put("appsign", j.b(l.a(this.e, this.e.getPackageName())));
                            jSONObject.put("sign", j.a(k.a() + "1.0nm_cmcc_tracking_android_1.0.1" + c + str + this.b));
                            String str2 = (String) TYRZDataAgent.c.a("posteventlogURL", "");
                            if (TextUtils.isEmpty(str2)) {
                                str2 = e.a() + "appsdk/posteventlog";
                            }
                            String i = l.i();
                            JSONObject jSONObject2 = new JSONObject(f.a(str2, i, jSONObject.toString()));
                            String optString = jSONObject2.optString(ErrorCode.RESULT_CODE);
                            String optString2 = jSONObject2.optString(SocialConstants.PARAM_APP_DESC);
                            if (!"1".equals(optString)) {
                                c.c().a(new c.b(str2, i, jSONObject.toString()));
                            }
                            this.c.putString("traceId", i);
                            TYRZDataAgent.OnCallback onCallback = this.f;
                            if (onCallback != null) {
                                onCallback.onEventComplete(g.a(optString, optString2, i));
                            }
                            v.a(r.b(this.e, String.valueOf(optString), this.c, null));
                        } catch (Exception e) {
                            v.a(r.b(this.e, "200025", this.c, e));
                            TYRZDataAgent.OnCallback onCallback2 = this.f;
                            if (onCallback2 != null) {
                                onCallback2.onEventComplete(g.a("200025", e.getMessage()));
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static synchronized v.a a(Context context, String str, HashMap<String, String> hashMap, TYRZDataAgent.OnCallback onCallback) {
        a aVar;
        synchronized (d.class) {
            Bundle bundle = new Bundle();
            aVar = new a(context, bundle, str, bundle, hashMap, context, onCallback);
        }
        return aVar;
    }
}
