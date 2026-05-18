package com.zx.a.I8b7;

import com.zx.a.I8b7.w2;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class g0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12641a;
    public final /* synthetic */ String b;
    public final /* synthetic */ f0 c;

    public g0(f0 f0Var, int i, String str) {
        this.c = f0Var;
        this.f12641a = i;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.c.b.length() >= 10) {
                c3.a("error list length > MAX_COUNT " + this.c.b.length());
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", this.f12641a);
            jSONObject.put("msg", this.b);
            this.c.b.put(jSONObject);
            c3.a("error add:" + jSONObject);
            if (x3.I) {
                c3.a("error save:" + this.c.b.toString());
                w2 w2Var = w2.a.f12724a;
                h4 h4Var = w2Var.f12723a;
                String jSONArray = this.c.b.toString();
                h4Var.getClass();
                w2Var.f12723a.a(321, jSONArray, true);
            }
        } catch (Throwable th) {
            c3.a(th);
        }
    }
}
