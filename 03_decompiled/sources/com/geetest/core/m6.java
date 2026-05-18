package com.geetest.core;

import android.net.Network;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class m6<T> {

    /* renamed from: a, reason: collision with root package name */
    public final String f4346a;
    public Network b;
    public int c;

    public m6(String str) {
        this.f4346a = str;
    }

    public abstract Map<String, String> a();

    public abstract void a(String str, s6<T> s6Var);

    public abstract boolean b();

    public JSONObject c() throws Exception {
        throw new RuntimeException("Stub!");
    }

    public String d() {
        throw new RuntimeException("Stub!");
    }
}
