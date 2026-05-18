package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class h5 {

    /* renamed from: a, reason: collision with root package name */
    public int f6730a;
    public int b;
    public String c;

    public h5(String str) {
        this.f6730a = -1;
        this.b = 0;
        JSONObject jSONObject = new JSONObject(str);
        this.f6730a = jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{16, Ascii.ETB, 85, 65, Ascii.ETB, 68}, "cc45b7"), -1);
        this.c = jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{90, 7, Ascii.DC2, Ascii.SYN, 89, 80, 4}, "7bae87"), "");
        this.b = jSONObject.optInt(ijiami_1011.s.s.s.d(new byte[]{0, 92, 7, 92}, "c3c97b"), 0);
        a(jSONObject);
    }

    public abstract void a(JSONObject jSONObject);

    public abstract boolean a();
}
