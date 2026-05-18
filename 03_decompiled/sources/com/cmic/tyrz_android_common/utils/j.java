package com.cmic.tyrz_android_common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.mixsdk.MixSdkVersion;
import com.cmic.tyrz_android_common.utils.o;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.push.AttributionReporter;
import com.tianmu.http.constant.HttpConstant;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static String f4039a = "";

    public class a extends o.a {
        final /* synthetic */ String c;
        final /* synthetic */ b d;
        final /* synthetic */ Context e;

        /* renamed from: com.cmic.tyrz_android_common.utils.j$a$a, reason: collision with other inner class name */
        public class C0365a implements com.cmic.tyrz_android_common.http.g {
            public C0365a() {
            }

            @Override // com.cmic.tyrz_android_common.http.g
            public void a(com.cmic.tyrz_android_common.http.d dVar) {
                RzLogUtils.d("RzLogSender", "send log error");
            }

            @Override // com.cmic.tyrz_android_common.http.g
            public void a(com.cmic.tyrz_android_common.http.f fVar) {
                RzLogUtils.d("RzLogSender", "send log ");
            }
        }

        public a(String str, b bVar, Context context) {
            this.c = str;
            this.d = bVar;
            this.e = context;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            HashMap hashMap = new HashMap();
            String a2 = p.a();
            String a3 = q.a();
            hashMap.put("version", "2.0");
            hashMap.put("systemtime", a2);
            hashMap.put("appid", this.c);
            hashMap.put("msgid", a3);
            hashMap.put("sign", e.a("2.0" + this.c + a2 + a3 + com.cmic.tyrz_android_common.base.b.f4029a));
            this.d.a("appid", this.c);
            this.d.a("parentSDKVersion", j.f4039a);
            this.d.a("appName", k.a(this.e));
            this.d.a(AttributionReporter.APP_VERSION, k.d(this.e));
            this.d.a("clientType", "android");
            this.d.a("operatorType", l.d(this.e));
            this.d.a("networkType", String.valueOf(l.b(this.e)));
            this.d.a("brand", l.e());
            this.d.a("AID", l.b());
            this.d.a("reqDevice", l.f());
            this.d.a("reqSystem", l.c());
            JSONObject b = d.b(this.d.c());
            JSONObject b2 = d.b(hashMap);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("log", b);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("header", b2);
            hashMap2.put(TtmlNode.TAG_BODY, jSONObject);
            new com.cmic.tyrz_android_common.http.c().b(j.a() + j.b() + "/log/logReport", null, hashMap2, new C0365a());
        }
    }

    static {
        try {
            String str = MixSdkVersion.parentSDKVersion;
            String str2 = (String) MixSdkVersion.class.getField("parentSDKVersion").get(null);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            f4039a = str2;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String a() {
        return HttpConstant.HTTPS;
    }

    public static String b() {
        return "log1.cmpassport.com:9443";
    }

    public static void a(Context context, String str, b bVar) {
        o.a(new a(str, bVar, context));
    }
}
