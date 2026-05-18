package com.zx.a.I8b7;

import android.util.Base64;
import com.umeng.analytics.pro.bm;
import com.zx.a.I8b7.y1;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12610a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    public static void a(b2 b2Var) throws Exception {
        if (b2Var.b != 200) {
            throw new RuntimeException(a.a("response errCode: ", b2Var.a("Udid-Error-Code"), ", errMsg: ", b2Var.a("Udid-Error-Message")));
        }
        String b2 = b2Var.e.b();
        new JSONObject(b2);
        c3.a(b2);
    }

    public static void b(JSONObject jSONObject) {
        try {
            y1.a aVar = new y1.a();
            HashMap<String, String> b2 = p0.b(a());
            aVar.c.clear();
            aVar.c.putAll(b2);
            y1.a a2 = aVar.a("https://zxid-m.mobileservice.cn/sdk/ext/aconfig");
            a2.b = "POST";
            a2.d = a2.a(e1.b("application/json; charset=utf-8"), a(jSONObject));
            a2.e = "aconfigRequest get api";
            z2 z2Var = p0.f12688a;
            y1 y1Var = new y1(aVar);
            z2Var.getClass();
            a(new q1(z2Var, y1Var).a());
        } catch (Throwable th) {
            c3.a(th);
        }
    }

    public static synchronized String a() {
        String str;
        synchronized (b.class) {
            byte[] bArr = new byte[16];
            b = bArr;
            c.nextBytes(bArr);
            f12610a = w.b(b, x3.a(x3.h));
            str = new String(Base64.encode(b, 2), StandardCharsets.UTF_8);
        }
        return str;
    }

    public static String a(JSONObject jSONObject) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("lid", x3.a(x3.h));
        jSONObject3.put(bm.al, x3.i);
        jSONObject2.put("ctx", jSONObject3);
        jSONObject2.put("deviceInfo", p0.b());
        jSONObject2.put("report", jSONObject);
        return new String(Base64.encode(w.a(jSONObject2.toString(), f12610a, "UDID_ENC_AUTHTAG"), 2), StandardCharsets.UTF_8);
    }
}
