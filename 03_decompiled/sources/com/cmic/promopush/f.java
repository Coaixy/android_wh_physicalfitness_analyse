package com.cmic.promopush;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.promopush.c;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.i;
import com.cmic.tyrz_android_common.utils.k;
import com.cmic.tyrz_android_common.utils.l;
import com.cmic.tyrz_android_common.utils.m;
import com.cmic.tyrz_android_common.utils.n;
import com.cmic.tyrz_android_common.utils.o;
import com.cmic.tyrz_android_common.utils.p;
import com.cmic.tyrz_android_common.utils.q;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.igexin.sdk.PushConsts;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static String f4024a = "1.0";
    private static String b = "2.0";
    private static String c = m.a("event_configsp").a("event_remote_url", com.cmic.promopush.utils.a.a() + "/udata_v5/appsdk/posteventlog");
    private static String d = "com.cmic.promopush.f";

    public class a extends o.a {
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b c;
        final /* synthetic */ Context d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        public a(com.cmic.tyrz_android_common.utils.b bVar, Context context, String str, String str2) {
            this.c = bVar;
            this.d = context;
            this.e = str;
            this.f = str2;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            ConcurrentHashMap<String, Object> c = this.c.c();
            String str = (String) c.get("eventName");
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            c.remove("eventName");
            String str2 = (String) c.get("rzzzid");
            f.b(this.d, this.e, this.f, str, com.cmic.tyrz_android_common.utils.d.a(c), str2, p.a(), true);
        }
    }

    public class b extends o.a {
        final /* synthetic */ Context c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;

        public b(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
            this.c = context;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = str5;
            this.i = str6;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            f.b(this.c, this.d, this.e, this.f, this.g, this.h, this.i, false);
        }
    }

    public class d extends o.a {
        final /* synthetic */ Context c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;

        public d(Context context, String str, String str2, String str3) {
            this.c = context;
            this.d = str;
            this.e = str2;
            this.f = str3;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            HashMap hashMap = new HashMap();
            hashMap.put("brand", l.e());
            hashMap.put("deviceDetail", l.f());
            hashMap.put("system", l.c());
            hashMap.put("screenWidth", Integer.valueOf(i.b(this.c)));
            hashMap.put("screenHeight", Integer.valueOf(i.a(this.c)));
            hashMap.put(CommonConstant.KEY_COUNTRY_CODE, l.d());
            hashMap.put("languageCode", l.g());
            hashMap.put("operatorType", l.d(this.c));
            hashMap.put("networkType", Integer.valueOf(l.b(this.c)));
            hashMap.put("networkClass", l.c(this.c));
            f.b(this.c, this.d, this.e, "$appStart", com.cmic.tyrz_android_common.utils.d.a(hashMap).toString(), this.f, p.a(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("TID", str2);
            hashMap.put(PushConsts.KEY_SERVICE_PIT, "1");
            hashMap.put("sdkVersion", "nm_promo_push_android_1.0.0");
            hashMap.put("appName", k.a(context));
            hashMap.put(AttributionReporter.APP_VERSION, k.d(context));
            hashMap.put("appId", str);
            hashMap.put(RemoteMessageConst.SEND_TIME, str6);
            hashMap.put("protocolVersion", f4024a);
            hashMap.put("aid", l.b());
            hashMap.put("eventName", str3);
            hashMap.put("data", str4);
            hashMap.put("appsign", com.cmic.tyrz_android_common.utils.f.b(n.a(context, context.getPackageName())).toLowerCase());
            hashMap.put("sign", com.cmic.tyrz_android_common.utils.e.a(str + f4024a + "nm_promo_push_android_1.0.0" + str6 + l.b() + str3));
            HashMap<String, Object> a2 = a(str, str6);
            if (!TextUtils.isEmpty(str5)) {
                a2.put("rzzzid", str5);
            }
            new com.cmic.tyrz_android_common.http.c().a(c, a2, hashMap, new c(z, str, str2, str3, str4, str5, str6));
        } catch (Exception unused) {
        }
    }

    public static void a(Context context, String str, String str2, com.cmic.tyrz_android_common.utils.b bVar) {
        o.a(new a(bVar, context, str, str2));
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        o.a(new b(context, str, str2, str3, str4, str5, str6));
    }

    public static void a(Context context, String str, String str2, String str3) {
        o.a(new d(context, str, str2, str3));
    }

    private static HashMap<String, Object> a(String str, String str2) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("protocolVersion", f4024a);
        hashMap.put("interfaceVersion", b);
        hashMap.put("appId", str);
        hashMap.put("traceId", q.b());
        hashMap.put("timestamp", str2);
        return hashMap;
    }

    public class c implements com.cmic.tyrz_android_common.http.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4025a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        public c(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
            this.f4025a = z;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.g = str6;
        }

        @Override // com.cmic.tyrz_android_common.http.g
        public void a(com.cmic.tyrz_android_common.http.f fVar) {
            RzLogUtils.d(f.d, "event sentsucess");
            try {
                JSONObject jSONObject = new JSONObject(fVar.a());
                if (!"1".equals(jSONObject.getString("resultcode"))) {
                    if (this.f4025a) {
                        com.cmic.promopush.c.c().a(new c.b(this.b, this.c, this.d, this.e, this.f, this.g));
                    }
                } else {
                    String optString = TextUtils.isEmpty(jSONObject.optString("configlist")) ? "" : jSONObject.getJSONObject("configlist").optString("posteventlogURL");
                    if (TextUtils.isEmpty(optString)) {
                        return;
                    }
                    String unused = f.c = optString;
                    m.a("event_configsp").b("event_remote_url", optString);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.cmic.tyrz_android_common.http.g
        public void a(com.cmic.tyrz_android_common.http.d dVar) {
            RzLogUtils.d(f.d, "event fail");
            if (this.f4025a) {
                com.cmic.promopush.c.c().a(new c.b(this.b, this.c, this.d, this.e, this.f, this.g));
            }
        }
    }
}
