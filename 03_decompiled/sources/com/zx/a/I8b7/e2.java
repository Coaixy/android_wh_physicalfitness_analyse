package com.zx.a.I8b7;

import android.util.Base64;
import com.zx.a.I8b7.y1;
import com.zx.module.annotation.Java2C;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class e2 {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12631a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    @Java2C.Method2C
    public static native synchronized String a();

    @Java2C.Method2C
    private static native String a(JSONObject jSONObject, String str, String str2, String str3) throws Exception;

    public static String b(JSONObject jSONObject, String str, String str2, String str3) throws Throwable {
        y1.a aVar = new y1.a();
        HashMap<String, String> b2 = p0.b(a());
        aVar.c.clear();
        aVar.c.putAll(b2);
        y1.a a2 = aVar.a("https://zxid-m.mobileservice.cn/sdk/uaid/get");
        a2.b = "POST";
        a2.d = a2.a(e1.b("application/json; charset=utf-8"), a(jSONObject, str, str2, str3));
        a2.e = "said get api";
        z2 z2Var = p0.f12688a;
        y1 y1Var = new y1(aVar);
        z2Var.getClass();
        b2 a3 = new q1(z2Var, y1Var).a();
        if (a3.b == 200) {
            return new JSONObject(w.a(Base64.decode(new JSONObject(a3.e.b()).getString("data"), 2), f12631a, "UDID_ENC_AUTHTAG")).getString("uaid");
        }
        throw new RuntimeException(a.a("response errCode: ", a3.a("Udid-Error-Code"), ", errMsg: ", a3.a("Udid-Error-Message")));
    }
}
