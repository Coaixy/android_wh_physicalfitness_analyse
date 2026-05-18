package com.umeng.analytics.pro;

import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aq implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public static final String f11205a = "https://ucc.umeng.com/v2/inn/fetch";
    private String b;
    private String c;
    private String d;

    public aq(String str, JSONObject jSONObject, String str2) {
        this.b = str;
        this.c = jSONObject.toString();
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = null;
        try {
            byte[] a2 = ao.a(this.b, this.c);
            if (a2 != null) {
                JSONObject jSONObject2 = new JSONObject(new String(a2));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("sourceIucc", this.d);
                    jSONObject3.put(com.igexin.push.core.b.X, jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 102, com.umeng.ccg.d.a(), jSONObject);
    }
}
