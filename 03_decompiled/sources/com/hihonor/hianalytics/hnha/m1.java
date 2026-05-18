package com.hihonor.hianalytics.hnha;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m1 implements r0 {
    private static m1 b;

    /* renamed from: a, reason: collision with root package name */
    private Context f5102a;

    public m1(Context context) {
        this.f5102a = context;
    }

    public static m1 a(Context context) {
        m1 m1Var;
        synchronized (q0.class) {
            try {
                if (b == null) {
                    b = new m1(context);
                }
                m1Var = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m1Var;
    }

    public void b() {
        q0.b().c();
    }

    public void a() {
        q0.b().a(this.f5102a, this);
    }

    @Override // com.hihonor.hianalytics.hnha.r0
    public void a(JSONObject jSONObject) {
        n1.a().a(jSONObject);
    }
}
