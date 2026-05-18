package com.zx.a.I8b7;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f12616a;

    public c(JSONObject jSONObject) {
        this.f12616a = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            c3.a("zxc10 ac start!");
            b.b(j4.a(this.f12616a));
        } catch (Throwable th) {
            c3.a(th);
        }
    }
}
