package com.zx.a.I8b7;

import com.zx.a.I8b7.y1;
import com.zx.module.annotation.Java2C;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class d2 {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12625a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    @Java2C.Method2C
    public static native synchronized String a();

    @Java2C.Method2C
    private static native String a(String str, String str2) throws Exception;

    public static void b(String str, String str2) throws Exception {
        y1.a aVar = new y1.a();
        HashMap<String, String> b2 = p0.b(a());
        aVar.c.clear();
        aVar.c.putAll(b2);
        y1.a a2 = aVar.a("https://zxid-m.mobileservice.cn/sdk/uaid/reportAuthToken");
        a2.b = "POST";
        a2.d = a2.a(e1.b("application/json; charset=utf-8"), a(str, str2));
        a2.e = "SAIDCodeRequest get api";
        z2 z2Var = p0.f12688a;
        y1 y1Var = new y1(aVar);
        z2Var.getClass();
        new q1(z2Var, y1Var).a();
    }
}
