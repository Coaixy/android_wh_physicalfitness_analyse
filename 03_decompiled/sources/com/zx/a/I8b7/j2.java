package com.zx.a.I8b7;

import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.bm;
import com.zx.a.I8b7.w2;
import com.zx.a.I8b7.y1;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class j2 {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12669a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();
    public static String d = "";

    public static void a(b2 b2Var) throws Exception {
        if (b2Var.b != 200) {
            throw new RuntimeException(a.a("response errCode: ", b2Var.a("Udid-Error-Code"), ", errMsg: ", b2Var.a("Udid-Error-Message")));
        }
        String b2 = b2Var.e.b();
        new JSONObject(b2);
        c3.a(b2);
        if (TextUtils.isEmpty(d)) {
            return;
        }
        w2.a.f12724a.f12723a.b(d);
        c3.a("tb2 rp suc!, lastmd5:" + d);
        d = "";
    }

    public static void b(String str) {
        try {
            String b2 = w.b(str, "MD5");
            String a2 = w2.a.f12724a.f12723a.a(64);
            x3.o = a2;
            if (TextUtils.equals(a2, b2)) {
                return;
            }
            d = b2;
            y1.a aVar = new y1.a();
            HashMap<String, String> b3 = p0.b(a());
            aVar.c.clear();
            aVar.c.putAll(b3);
            y1.a a3 = aVar.a("https://zxid-m.mobileservice.cn/sdk/ext/tconfig");
            a3.b = "POST";
            a3.d = a2.a(e1.b("application/json; charset=utf-8"), a(str));
            a3.e = "ext tb2 request get api";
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
        synchronized (j2.class) {
            byte[] bArr = new byte[16];
            b = bArr;
            c.nextBytes(bArr);
            f12669a = w.b(b, x3.a(x3.h));
            str = new String(Base64.encode(b, 2), StandardCharsets.UTF_8);
        }
        return str;
    }

    public static String a(String str) throws Exception {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("lid", x3.a(x3.h));
        jSONObject2.put(bm.al, x3.i);
        jSONObject.put("ctx", jSONObject2);
        jSONObject.put(com.alipay.sdk.widget.d.u, p0.d());
        jSONObject.put("deviceInfo", p0.b());
        JSONObject jSONObject3 = new JSONObject();
        byte[] encode = Base64.encode(w.a(str, f12669a, "UDID_ENC_AUTHTAG"), 2);
        Charset charset = StandardCharsets.UTF_8;
        jSONObject3.put("tb2", new String(encode, charset));
        jSONObject3.put("ood", j4.a("62"));
        jSONObject.put("extensionInfo", jSONObject3);
        return new String(Base64.encode(w.a(jSONObject.toString(), f12669a, "UDID_ENC_AUTHTAG"), 2), charset);
    }
}
