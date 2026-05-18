package com.zx.a.I8b7;

import android.text.TextUtils;
import android.util.Base64;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.umeng.analytics.pro.bm;
import com.zx.a.I8b7.y1;
import com.zx.module.annotation.Java2C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12675a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    @Java2C.Method2C
    public static native synchronized String a();

    public static void b() throws Exception {
        String a2 = j4.a(BaseWrapper.ENTER_ID_TOOLKIT);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        y1.a aVar = new y1.a();
        HashMap<String, String> b2 = p0.b(a());
        aVar.c.clear();
        aVar.c.putAll(b2);
        y1.a a3 = aVar.a("https://zxid-m.mobileservice.cn/sdk/app/itfs");
        a3.b = "POST";
        e1 b3 = e1.b("application/json; charset=utf-8");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("lid", x3.a(x3.h));
        jSONObject2.put(bm.al, x3.i);
        jSONObject.put("ctx", jSONObject2);
        jSONObject.put(com.alipay.sdk.widget.d.u, p0.d());
        jSONObject.put("deviceInfo", p0.b());
        byte[] encode = Base64.encode(w.a(a2, f12675a, "UDID_ENC_AUTHTAG"), 2);
        Charset charset = StandardCharsets.UTF_8;
        jSONObject.put("itfs", new String(encode, charset));
        a3.d = a2.a(b3, new String(Base64.encode(w.a(jSONObject.toString(), f12675a, "UDID_ENC_AUTHTAG"), 2), charset));
        a3.e = "request postITFS api";
        z2 z2Var = p0.f12688a;
        y1 y1Var = new y1(aVar);
        z2Var.getClass();
        b2 a4 = new q1(z2Var, y1Var).a();
        if (a4.b != 200) {
            throw new RuntimeException(a.a("response errCode: ", a4.a("Udid-Error-Code"), ", errMsg: ", a4.a("Udid-Error-Message")));
        }
        c3.a("PostITFSRequest SUC");
    }
}
