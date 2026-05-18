package com.cmic.promopush.bean;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    String f4015a;
    String b;
    String c;
    String d;
    String e;

    public void a(String str) {
        this.e = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.c = str;
    }

    public void e(String str) {
        this.f4015a = str;
    }

    public HashMap<String, Object> a(String str, String str2, String str3, String str4) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("token", this.f4015a);
        hashMap.put("contactId", this.b);
        hashMap.put("multipleFlag", this.c);
        hashMap.put("expandparams", this.d);
        hashMap.put("sign", com.cmic.tyrz_android_common.utils.c.a(str + this.e + "0" + this.b + "4.0" + this.c + "nm_promo_push_android_1.0.0" + str2 + this.f4015a + str3, str4));
        hashMap.put("appSign", this.e);
        return hashMap;
    }
}
