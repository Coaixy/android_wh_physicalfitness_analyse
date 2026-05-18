package com.zx.a.I8b7;

import com.huawei.hms.api.FailedBinderCallBack;
import com.zx.a.I8b7.i4;
import com.zx.a.I8b7.w2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public JSONArray f12635a = new JSONArray();
    public JSONArray b = new JSONArray();

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12636a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(String str, String str2, String str3) {
            this.f12636a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (f0.this.f12635a.length() >= 100) {
                    c3.a("events length > MAX_COUNT " + f0.this.f12635a.length());
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", currentTimeMillis);
                jSONObject.put(FailedBinderCallBack.CALLER_ID, this.f12636a);
                jSONObject.put("action", this.b);
                jSONObject.put("params", this.c);
                f0.this.f12635a.put(jSONObject);
                c3.a("events add:" + jSONObject.toString());
                if (x3.I) {
                    c3.a("events save:" + f0.this.f12635a.toString());
                    w2 w2Var = w2.a.f12724a;
                    h4 h4Var = w2Var.f12723a;
                    String jSONArray = f0.this.f12635a.toString();
                    h4Var.getClass();
                    w2Var.f12723a.a(23, jSONArray, true);
                }
            } catch (Throwable th) {
                c3.a(th);
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final f0 f12637a = new f0();
    }

    public final void a(Runnable runnable) {
        try {
            i4.f.f12665a.b.execute(runnable);
        } catch (Throwable th) {
            c3.a(th);
        }
    }

    public final JSONArray a(JSONArray jSONArray, JSONArray jSONArray2, int i) throws JSONException {
        JSONArray jSONArray3 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (jSONArray3.length() >= i) {
                return jSONArray3;
            }
            jSONArray3.put(jSONArray.get(i2));
        }
        for (int i3 = 0; i3 < jSONArray2.length() && jSONArray3.length() < i; i3++) {
            jSONArray3.put(jSONArray2.get(i3));
        }
        return jSONArray3;
    }

    public void a(String str, String str2, String str3) {
        try {
            a(new a(str, str2, str3));
        } catch (Throwable th) {
            c3.a(th);
        }
    }
}
