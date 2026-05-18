package com.cmic.data.sdk.log;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.cmic.data.sdk.log.i;
import com.cmic.data.sdk.log.v;
import com.cmic.mixsdk.MixSdkVersion;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static String f3998a = "";

    public class a extends v.a {
        final /* synthetic */ Context b;
        final /* synthetic */ String c;
        final /* synthetic */ Bundle d;
        final /* synthetic */ Throwable e;
        final /* synthetic */ Context f;

        public a(Context context, String str, Bundle bundle, Throwable th, Context context2) {
            this.b = context;
            this.c = str;
            this.d = bundle;
            this.e = th;
            this.f = context2;
        }

        @Override // com.cmic.data.sdk.log.v.a
        public void a() {
            try {
                h c = r.c(this.b, this.c, this.d, this.e);
                if (b.a(this.f)) {
                    r.a(c.a());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static {
        try {
            String str = MixSdkVersion.parentSDKVersion;
            String str2 = (String) MixSdkVersion.class.getField("parentSDKVersion").get(null);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            f3998a = str2;
        } catch (Exception unused) {
            o.b("TYRZDataAgent_SendLog", "not find MixSdkVersion");
        }
    }

    public static synchronized v.a b(Context context, String str, Bundle bundle, Throwable th) {
        a aVar;
        synchronized (r.class) {
            aVar = new a(context.getApplicationContext(), str, bundle, th, context);
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h c(Context context, String str, Bundle bundle, Throwable th) {
        h hVar = new h();
        try {
            hVar.d(k.a());
            hVar.s(bundle.getString("traceId", ""));
            hVar.r("nm_cmcc_tracking_android_1.0.1");
            hVar.k(f3998a);
            hVar.f("android");
            hVar.i(String.valueOf(p.b(context)));
            hVar.j(l.e(context));
            hVar.n(bundle.getString("startTime", ""));
            hVar.p(l.c());
            hVar.o(bundle.getString("requestType", ""));
            hVar.q(str);
            hVar.a(a(th));
            hVar.b(l.a(context));
            hVar.c(l.f(context));
            hVar.e(com.cmic.data.sdk.log.a.a());
            hVar.l(u.b());
            hVar.m(u.a());
            hVar.a((String) TYRZDataAgent.c.a("mm_aid", ""));
            hVar.g(bundle.getString("event_name", ""));
            hVar.h(bundle.getString("label", ""));
        } catch (Exception e) {
            e.printStackTrace();
        }
        o.b("TYRZDataAgent_SendLog", "登录日志" + hVar.a());
        return hVar;
    }

    public static void a(JSONObject jSONObject) {
        i iVar = new i();
        i.a aVar = new i.a();
        i.b bVar = new i.b();
        bVar.b(l.a());
        bVar.d(l.c());
        bVar.a(k.a());
        bVar.e("2.0");
        bVar.c(bVar.a());
        aVar.a(jSONObject);
        iVar.a(aVar);
        iVar.a(bVar);
        String str = e.c() + "/log/logReport";
        try {
            String i = l.i();
            o.a("TYRZDataAgent_SendLog", "log data: " + iVar.a().toString());
            f.a(str, i, iVar.a().toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JSONArray a(Throwable th) {
        JSONArray jSONArray = new JSONArray();
        if (th != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                StringBuffer stringBuffer = new StringBuffer();
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    stringBuffer.append("\n");
                    stringBuffer.append(stackTraceElement.toString());
                }
                jSONObject.put("message", th.toString());
                jSONObject.put("stack", stringBuffer.toString());
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (k.f3994a.size() > 0) {
            Iterator<Throwable> it = k.f3994a.iterator();
            while (it.hasNext()) {
                Throwable next = it.next();
                StringBuffer stringBuffer2 = new StringBuffer();
                JSONObject jSONObject2 = new JSONObject();
                for (StackTraceElement stackTraceElement2 : next.getStackTrace()) {
                    stringBuffer2.append("\n");
                    stringBuffer2.append(stackTraceElement2.toString());
                }
                jSONObject2.put("message", next.toString());
                jSONObject2.put("stack", stringBuffer2.toString());
                jSONArray.put(jSONObject2);
            }
            k.f3994a.clear();
        }
        return jSONArray;
    }
}
