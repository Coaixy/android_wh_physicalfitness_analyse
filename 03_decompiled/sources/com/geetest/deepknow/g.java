package com.geetest.deepknow;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class g {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4411a;
        final /* synthetic */ com.geetest.deepknow.b b;

        public a(Context context, com.geetest.deepknow.b bVar) {
            this.f4411a = context;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.c(k.a(String.format("https://dkapi.geetest.com/deepknow/v2/judge?app_id=%s&pt=3&session_id=%s&sdk_version=%s", this.b.a(), this.b.f(), "1.3.0"), f.a(this.f4411a, this.b), 5000), this.b);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4412a;
        final /* synthetic */ com.geetest.deepknow.b b;
        final /* synthetic */ DPListener c;

        public b(Context context, com.geetest.deepknow.b bVar, DPListener dPListener) {
            this.f4412a = context;
            this.b = bVar;
            this.c = dPListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.c(k.a(String.format("https://dkapi.geetest.com/deepknow/v2/judge?app_id=%s&pt=3&session_id=%s&sdk_version=%s", this.b.a(), this.b.f(), "1.3.0"), f.a(this.f4412a, this.b), 5000), this.b)) {
                this.c.onSessionResult(this.b.g());
            } else {
                this.c.onSessionResult(this.b.e());
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f4413a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ com.geetest.deepknow.b c;
        final /* synthetic */ String d;
        final /* synthetic */ DPListener e;

        public c(Context context, JSONObject jSONObject, com.geetest.deepknow.b bVar, String str, DPListener dPListener) {
            this.f4413a = context;
            this.b = jSONObject;
            this.c = bVar;
            this.d = str;
            this.e = dPListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.e.onSessionResult(g.d(k.a(String.format("https://dkapi.geetest.com/deepknow/v2/collector/app?app_id=%s&pt=3&session_id=%s&sdk_version=%s&scene=%s", this.c.a(), this.c.c(), "1.3.0", this.d), f.a(this.f4413a, this.b, this.c), 5000), this.c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(String str, com.geetest.deepknow.b bVar) {
        int i;
        JSONObject jSONObject;
        String string;
        String str2 = "";
        try {
            o.b(str);
            jSONObject = new JSONObject(str);
            i = jSONObject.getInt("status");
            string = jSONObject.getString("message");
        } catch (Exception unused) {
            i = h.f4414a;
        }
        if (i != 1) {
            str = string;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("status", i);
                jSONObject2.put("message", str);
                jSONObject2.put("session_id", str2);
            } catch (Exception e) {
                e.printStackTrace();
            }
            bVar.a(jSONObject2);
            return false;
        }
        str2 = jSONObject.getString("session_id");
        int i2 = jSONObject.getInt(RemoteMessageConst.TTL);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = jSONObject.getInt("gen_time");
        bVar.a(i2);
        bVar.a(elapsedRealtime);
        bVar.b(j);
        bVar.a(str2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("status", i);
        jSONObject3.put("message", string);
        jSONObject3.put("session_id", str2);
        bVar.b(jSONObject3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject d(String str, com.geetest.deepknow.b bVar) {
        try {
            o.b(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("status");
            jSONObject.getString("message");
            if (i == 1) {
                jSONObject.put("session_id", bVar.c());
            }
            return jSONObject;
        } catch (Exception unused) {
            int i2 = h.d;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("status", i2);
                jSONObject2.put("message", str);
                jSONObject2.put("session_id", "");
                return jSONObject2;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static void a(Context context, com.geetest.deepknow.b bVar) {
        j.a().a(new a(context, bVar));
    }

    public static void a(Context context, com.geetest.deepknow.b bVar, DPListener dPListener) {
        j.a().a(new b(context, bVar, dPListener));
    }

    public static void a(Context context, String str, JSONObject jSONObject, com.geetest.deepknow.b bVar, DPListener dPListener) {
        j.a().a(new c(context, jSONObject, bVar, str, dPListener));
    }
}
