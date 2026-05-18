package com.zx.a.I8b7;

import android.text.TextUtils;
import android.util.Base64;
import com.zx.a.I8b7.w2;
import com.zx.a.I8b7.y1;
import com.zx.module.annotation.Java2C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12699a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    @Java2C.Method2C
    public static native synchronized String a();

    @Java2C.Method2C
    private static native String b() throws Exception;

    public static void c() throws Exception {
        y1.a aVar = new y1.a();
        HashMap<String, String> b2 = p0.b(a());
        aVar.c.clear();
        aVar.c.putAll(b2);
        y1.a a2 = aVar.a("https://zxid-m.mobileservice.cn/sdk/config/init");
        a2.b = "POST";
        a2.d = a2.a(e1.b("application/json; charset=utf-8"), b());
        a2.e = "request config api";
        z2 z2Var = p0.f12688a;
        y1 y1Var = new y1(aVar);
        z2Var.getClass();
        b2 a3 = new q1(z2Var, y1Var).a();
        if (a3.b != 200) {
            throw new RuntimeException(a.a("response errCode: ", a3.a("Udid-Error-Code"), ", errMsg: ", a3.a("Udid-Error-Message")));
        }
        JSONObject jSONObject = new JSONObject(w.a(Base64.decode(new JSONObject(a3.e.b()).getString("data"), 2), f12699a, "UDID_ENC_AUTHTAG"));
        String string = jSONObject.getString("configVersion");
        w2 w2Var = w2.a.f12724a;
        w2Var.f12723a.getClass();
        if (!TextUtils.equals(string, x3.q)) {
            x3.q = string;
            w2Var.f12723a.a(4, string, false);
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("fieldConfig");
        h4 h4Var = w2Var.f12723a;
        String jSONObject3 = jSONObject2.toString();
        h4Var.getClass();
        if (!TextUtils.equals(jSONObject3, x3.z)) {
            x3.z = jSONObject3;
            w2Var.f12723a.a(11, jSONObject3, true);
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("reportConfig");
        h4 h4Var2 = w2Var.f12723a;
        String jSONObject5 = jSONObject4.toString();
        h4Var2.getClass();
        if (!TextUtils.equals(jSONObject5, x3.A)) {
            x3.A = jSONObject5;
            w2Var.f12723a.a(12, jSONObject5, true);
        }
        JSONObject jSONObject6 = jSONObject.getJSONObject("cryptoConfig");
        h4 h4Var3 = w2Var.f12723a;
        String jSONObject7 = jSONObject6.toString();
        h4Var3.getClass();
        if (!TextUtils.equals(jSONObject7, x3.B)) {
            x3.B = jSONObject7;
            w2Var.f12723a.a(15, jSONObject7, true);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("appConfig");
        if (optJSONObject != null) {
            c3.a("处理 appConfig ");
            try {
                JSONArray jSONArray = optJSONObject.getJSONArray("list");
                if (jSONArray == null || jSONArray.length() <= 0) {
                    c3.b("appConfig list is empty");
                } else {
                    int length = jSONArray.length();
                    int i = optJSONObject.getInt("type");
                    if (i == 1) {
                        for (int i2 = 0; i2 < length; i2++) {
                            jSONArray.put(i2, w.a(Base64.decode(jSONArray.getString(i2), 2), f12699a, "UDID_ENC_AUTHTAG"));
                        }
                    } else if (i == 3) {
                        SecretKey a4 = w.a(b, x3.a(x3.h));
                        for (int i3 = 0; i3 < length; i3++) {
                            byte[] decode = Base64.decode(jSONArray.getString(i3), 2);
                            Charset charset = StandardCharsets.UTF_8;
                            jSONArray.put(i3, new String(w.a("AES/CBC/PKCS7Padding", a4, new IvParameterSpec("UDID_ENC_AUTHTAG".getBytes(charset)), decode), charset));
                        }
                    }
                    w2 w2Var2 = w2.a.f12724a;
                    h4 h4Var4 = w2Var2.f12723a;
                    String jSONObject8 = optJSONObject.toString();
                    h4Var4.getClass();
                    if (!TextUtils.equals(jSONObject8, x3.C)) {
                        x3.C = jSONObject8;
                        w2Var2.f12723a.a(21, jSONObject8, true);
                    }
                }
            } catch (Exception e) {
                c3.a(e);
            }
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("commonConfig");
        if (optJSONObject2 != null) {
            w2 w2Var3 = w2.a.f12724a;
            h4 h4Var5 = w2Var3.f12723a;
            String jSONObject9 = optJSONObject2.toString();
            h4Var5.getClass();
            if (!TextUtils.equals(jSONObject9, x3.D)) {
                x3.D = jSONObject9;
                w2Var3.f12723a.a(22, jSONObject9, true);
            }
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("invokeConfig");
        if (optJSONObject3 != null) {
            w2 w2Var4 = w2.a.f12724a;
            h4 h4Var6 = w2Var4.f12723a;
            String jSONObject10 = optJSONObject3.toString();
            synchronized (h4Var6) {
                if (!TextUtils.equals(jSONObject10, x3.E)) {
                    x3.E = jSONObject10;
                    x3.c();
                    w2Var4.f12723a.a(19, x3.E, true);
                }
            }
        }
        JSONObject jSONObject11 = new JSONObject();
        JSONObject optJSONObject4 = jSONObject.optJSONObject("extConfig");
        if (optJSONObject4 != null && optJSONObject4.has("zxc4")) {
            jSONObject11.put("zxc4", true);
        }
        w2 w2Var5 = w2.a.f12724a;
        w2Var5.f12723a.a(jSONObject11);
        if (x3.r) {
            return;
        }
        w2Var5.f12723a.getClass();
        if (true != x3.r) {
            x3.r = true;
            w2Var5.f12723a.a(6, x3.r + "", false);
        }
    }
}
