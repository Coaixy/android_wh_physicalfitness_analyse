package com.cmic.promopush.bean;

import com.amap.api.services.district.DistrictSearchQuery;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.h;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {
    String b;
    String c;
    String d;
    String e;
    String f;
    String g;
    String h;
    String i;
    String j;

    /* renamed from: a, reason: collision with root package name */
    private byte[] f4012a = com.cmic.tyrz_android_common.utils.a.a();
    String k = "";

    public void a(String str) {
        this.j = str;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.f = str;
    }

    public void d(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.k = str;
    }

    public void f(String str) {
        this.g = str;
    }

    public void g(String str) {
        this.h = str;
    }

    public void h(String str) {
        this.c = str;
    }

    public void i(String str) {
        this.i = str;
    }

    public void j(String str) {
        this.b = str;
    }

    private String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DistrictSearchQuery.KEYWORDS_PROVINCE, this.b);
            jSONObject.put("loginType", this.c);
            jSONObject.put("channelType", this.d);
            jSONObject.put("channel", this.e);
            jSONObject.put("channelName", this.f);
            jSONObject.put("ipv4List", this.g);
            jSONObject.put("ipv6List", this.h);
            jSONObject.put("networkType", this.i);
            jSONObject.put("appSign", this.j);
            jSONObject.put("expandParams", this.k);
            String jSONObject2 = jSONObject.toString();
            RzLogUtils.d("GetTokenBean", jSONObject2);
            return jSONObject2;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] b() {
        return this.f4012a;
    }

    public HashMap<String, Object> a(String str, String str2, String str3, String str4) {
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            String a2 = h.b().a("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDNFGdEpQ1d8cPqekvvEDQyBGnI\nKwvjX9o3OmnnqWMGbIiFYIpc21QeG7aqizuWdXlgS5M9rstDfHQfG/AaPElJ7Yix\nBCau4hdVwFpRmb9NIuqavDeHKP9BKPZ01Ra5/666NGKBqmkRRer3lBCe6EKNUc2U\n/DZg6U/Q3CTPiORt/wIDAQAB", this.f4012a);
            String b = com.cmic.tyrz_android_common.utils.a.b(this.f4012a, a());
            String str5 = str + "01.0" + b + a2 + "nm_promo_push_android_1.0.0" + str2 + str3;
            RzLogUtils.e("GetTokenBean", "signStr:" + str5);
            String a3 = com.cmic.tyrz_android_common.utils.c.a(str5, str4);
            hashMap.put("reqSecret", a2);
            hashMap.put("reqData", b);
            hashMap.put("sign", a3);
            hashMap.put("expandParams", "");
        } catch (Exception e) {
            RzLogUtils.e("GetTokenBean", e.getMessage());
        }
        return hashMap;
    }
}
