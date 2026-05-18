package com.zx.a.I8b7;

import android.util.Base64;
import com.zx.a.I8b7.x2;
import com.zx.a.I8b7.y1;
import com.zx.module.annotation.Java2C;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12712a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    @Java2C.Method2C
    public static native synchronized String a();

    @Java2C.Method2C
    private static native String b() throws Exception;

    public static void c() throws Throwable {
        y1.a aVar = new y1.a();
        HashMap<String, String> b2 = p0.b(a());
        aVar.c.clear();
        aVar.c.putAll(b2);
        y1.a a2 = aVar.a("https://zxid-m.mobileservice.cn/sdk/config/v2/init");
        a2.b = "POST";
        a2.d = a2.a(e1.b("application/json; charset=utf-8"), b());
        a2.e = "ConfigV2Request get api";
        z2 z2Var = p0.f12688a;
        y1 y1Var = new y1(aVar);
        z2Var.getClass();
        b2 a3 = new q1(z2Var, y1Var).a();
        if (a3.b != 200) {
            throw new RuntimeException(a.a("response errCode: ", a3.a("Udid-Error-Code"), ", errMsg: ", a3.a("Udid-Error-Message")));
        }
        x2.c.f12731a.a(new t(w.a(Base64.decode(new JSONObject(a3.e.b()).getString("data"), 2), f12712a, "UDID_ENC_AUTHTAG")));
    }
}
