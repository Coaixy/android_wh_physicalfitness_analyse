package com.acse.ottn;

import android.webkit.JavascriptInterface;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a1 {

    /* renamed from: a, reason: collision with root package name */
    public a f1796a;

    public interface a {
        void a(JSONObject jSONObject, m0 m0Var);
    }

    public void a(a aVar) {
        this.f1796a = aVar;
    }

    @JavascriptInterface
    public void copy(Object obj, m0 m0Var) {
        this.f1796a.a((JSONObject) obj, m0Var);
    }
}
