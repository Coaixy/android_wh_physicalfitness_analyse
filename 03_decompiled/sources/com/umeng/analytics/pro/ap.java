package com.umeng.analytics.pro;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ap implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public static final String f11204a = "https://aspect-upush.umeng.com/occa/v1/event/report";
    private String b;
    private String c;

    public ap(String str, JSONObject jSONObject) {
        this.b = str;
        this.c = jSONObject.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (TextUtils.isEmpty(this.c)) {
                return;
            }
            ao.b(this.b, this.c.getBytes());
        } catch (Throwable unused) {
        }
    }
}
