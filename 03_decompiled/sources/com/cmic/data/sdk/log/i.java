package com.cmic.data.sdk.log;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class i extends n {

    /* renamed from: a, reason: collision with root package name */
    private b f3990a;
    private a b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private JSONObject f3991a;

        public JSONObject a() {
            return this.f3991a;
        }

        public void a(JSONObject jSONObject) {
            this.f3991a = jSONObject;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f3992a;
        private String b;
        private String c;
        private String d;
        private String e;

        public void a(String str) {
            this.d = str;
        }

        public String b() {
            return this.d;
        }

        public void c(String str) {
            this.f3992a = str;
        }

        public String d() {
            return this.f3992a;
        }

        public void e(String str) {
            this.e = str;
        }

        public String f() {
            return this.e;
        }

        public String a() {
            return j.a(this.e + this.d + this.c + this.b + "@Fdiwmxy7CBDDQNUI");
        }

        public void b(String str) {
            this.b = str;
        }

        public String c() {
            return this.b;
        }

        public void d(String str) {
            this.c = str;
        }

        public String e() {
            return this.c;
        }
    }

    public void a(b bVar) {
        this.f3990a = bVar;
    }

    public void a(a aVar) {
        this.b = aVar;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("msgid", this.f3990a.c());
            jSONObject2.put("version", this.f3990a.f());
            jSONObject2.put("appid", this.f3990a.b());
            jSONObject2.put("systemtime", this.f3990a.e());
            jSONObject2.put("sign", this.f3990a.d());
            jSONObject.put("header", jSONObject2);
            jSONObject3.put("log", this.b.a());
            jSONObject.put(TtmlNode.TAG_BODY, jSONObject3);
        } catch (Throwable th) {
            th.printStackTrace();
            k.f3994a.add(th);
        }
        return jSONObject;
    }
}
